package com.example.ResQ.service;

import com.example.ResQ.dtos.FcmTokenDto;
import com.example.ResQ.dtos.UserDetailDto;
import com.example.ResQ.model.Location;
import com.example.ResQ.model.User;
import com.example.ResQ.repository.LocationRepository;
import com.example.ResQ.repository.UserRepository;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class UserService {

    UserRepository userRepository;
    LocationRepository locationRepository;

    public UserService(UserRepository userRepository,
                       LocationRepository locationRepository) {
        this.userRepository = userRepository;
        this.locationRepository = locationRepository;
    }

    public void verifyUser(String userEmail,UserDetailDto userDetail,
                           double latitude,double longitude){
        System.out.println("Inside Verify method");
        User user = userRepository.findByEmail(userEmail);
        Location location = new Location();
        location.setLatitude(latitude);
        location.setLongitude(longitude);
        GeometryFactory gf = new GeometryFactory(new PrecisionModel(), 4326);
        Point point = gf.createPoint(new Coordinate(longitude, latitude));
        location.setGeoPoint(point);


        if(user != null){
            user.setName(userDetail.getName());
            user.setAge(userDetail.getAge());
            user.setGender(userDetail.getGender());
            user.setAadhaarNumber(userDetail.getAadhaarNumber());
            user.setCreatedAt(LocalDateTime.now());

            userRepository.save(user);
            location.setUser(user);
            locationRepository.save(location);
        }
    }

    public User getUserByEmail(String email){
        return userRepository.findByEmail(email);
    }

    public void saveFcmToken(String userEmail,FcmTokenDto fcmTokenDto) {
        User user = getUserByEmail(userEmail);
        if(user == null){
            throw new NullPointerException("User Not Found");
        }
        Location location = user.getLocation();
        location.setFcmToken(fcmTokenDto.getFcmToken());
        locationRepository.save(location);
        System.out.println(location.getFcmToken());
    }

    public List<String> getNearByUserFcmToken(String userEmail){
        User user = userRepository.findByEmail(userEmail);
        if(user == null){
            throw new NoSuchElementException("User not found");
        }

        Location location = user.getLocation();
        Point userCurrentGeoPoint = location.getGeoPoint();

        List<Location> locations = locationRepository.findAllUserWithInRadius(userCurrentGeoPoint,500);

        List<String> fcmTokens = locations.stream()
                .map(Location::getFcmToken)
                .toList();

        return fcmTokens;
    }
}

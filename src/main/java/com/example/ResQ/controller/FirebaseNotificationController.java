package com.example.ResQ.controller;

import com.example.ResQ.config.JwtUtil;
import com.example.ResQ.dtos.UserDetailDto;
import com.example.ResQ.model.User;
import com.example.ResQ.service.FcmService;
import com.example.ResQ.service.UserService;
import com.google.firebase.messaging.FirebaseMessagingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/notify")
public class FirebaseNotificationController {
    private final FcmService fcmService;
    private final JwtUtil jwtUtil;
    private final UserService userService;

    public FirebaseNotificationController(FcmService fcmService,
                                          JwtUtil jwtUtil,
                                          UserService userService){
        this.fcmService = fcmService;
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }

    @PostMapping("/broadcast")
    public String broadcastMessage() throws FirebaseMessagingException {
        UserDetailDto userDetailDto = new UserDetailDto();
        userDetailDto.setName("Ashwani");
        return fcmService.sendAlertToNearByUsers(new ArrayList<>(List.of(
                        "de4O8D1HTSyEu-iNJhLdHO:APA91bGGUMuHmBPoFt3F60zTNdlYhdgLm6ok7uez8CFcFil2Etb3kdW4SvcNWLsHSCpmy64PUWOXNVA_8vlZ5B1VRzGJcuHfXoXlGqacMpKDgp_XMuvpaDQ",
                        "cQjLK903RFmpsTo5EuukMn:APA91bFFPdVZ5OI2Pm_spst5aNqxNR-Xycdsn6LysHYnHNgowHsNZh7jVGSGiwhWae6MJiej3Ti3S-STOOmfElEYB5xsHto34U1ME4_vQJnxwA0TTnnsHyw")),
                userDetailDto);

//        return fcmService.sendToAll("EMERGERNCY!!","Click for more details --->");
    }

    @PostMapping("/broadcast/nearby")
    public ResponseEntity<String> broadcastNearByUsers(@RequestHeader("Authorization") String authHeader) throws FirebaseMessagingException {
        String accessToken = authHeader.substring(7);
        if(jwtUtil.validateToken(accessToken)){
            String userEmail = jwtUtil.extractEmail(accessToken);
            List<String> fcmTokens = userService.getNearByUserFcmToken(userEmail);
            User user = userService.getUserByEmail(userEmail);
            UserDetailDto detailDto = new UserDetailDto();
            detailDto.setName(user.getName());
            fcmService.sendAlertToNearByUsers(fcmTokens,detailDto);
            return ResponseEntity.ok("Broadcast to near users Successfully");
        }else {
            System.out.println("Access Token not verified");
            return new ResponseEntity<String>("Not AUTHORIZED", HttpStatus.UNAUTHORIZED);
        }
    }
}

package com.example.ResQ.service;

import com.example.ResQ.config.JwtUtil;
import com.example.ResQ.dtos.TokenDto;
import com.example.ResQ.model.User;
import com.example.ResQ.repository.UserRepository;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken.Payload;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.gson.GsonFactory;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.Optional;

@Service
public class GoogleAuthService {

    UserRepository userRepository;
    JwtUtil jwtUtil;

    public GoogleAuthService(UserRepository userRepository,
                             JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    public TokenDto handelGoogleAuthToken(String IdToken){
        final JsonFactory jsonFactory = GsonFactory.getDefaultInstance();
        GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(new NetHttpTransport(),jsonFactory)
                .setAudience(Collections.singletonList("517120345267-84ac0vruh41i2rjjcu8s1pu1vpgrb3a7.apps.googleusercontent.com"))
                .build();

        GoogleIdToken idToken;
        try{
            idToken = verifier.verify(IdToken);
        }catch (Exception e){
            throw new RuntimeException("Invalid ID Token",e);
        }

        if(idToken == null){
            throw new RuntimeException("Invalid ID Token");
        }

        Payload payload = idToken.getPayload();
        String email = payload.getEmail();
        String picture = (String) payload.get("picture");

        User user = userRepository.findByEmail(email);

        if(user != null){
            String accessToken = jwtUtil.generateAccessToken(user);
            String refreshToken = jwtUtil.generateRefreshToken(user);
            TokenDto tokenDto = new TokenDto();
            tokenDto.setAccessToken(accessToken);
            tokenDto.setRefreshToken(refreshToken);
            if(user.getName() == null){
                tokenDto.setUserExists(false);
            }else {
                tokenDto.setUserExists(true);
            }
            return tokenDto;
        }

        User newUser = new User();
        newUser.setEmail(email);
        newUser.setProfilePicture(picture);
        userRepository.save(newUser);

        String accessToken = jwtUtil.generateAccessToken(newUser);
        String refreshToken = jwtUtil.generateRefreshToken(newUser);

        return new TokenDto(accessToken,refreshToken,false);
    }
}

package com.example.ResQ.controller;

import com.example.ResQ.config.JwtUtil;
import com.example.ResQ.dtos.FcmTokenDto;
import com.example.ResQ.dtos.IdTokenDto;
import com.example.ResQ.dtos.TokenDto;
import com.example.ResQ.dtos.UserDetailDto;
import com.example.ResQ.model.User;
import com.example.ResQ.service.GoogleAuthService;
import com.example.ResQ.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
public class UserController {

    GoogleAuthService googleAuthService;
    JwtUtil jwtUtil;
    UserService userService;

    public UserController(GoogleAuthService googleAuthService,
                          JwtUtil jwtUtil,
                          UserService userService) {
        this.googleAuthService = googleAuthService;
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }
    @GetMapping("/validate")
    public ResponseEntity<String> validateToken(@RequestHeader("Authorization") String authHeader){
        String token = authHeader.substring(7);
        if(!jwtUtil.validateToken(token)){
            return new ResponseEntity<String>("Session Expired",HttpStatus.UNAUTHORIZED);
        }
        return ResponseEntity.ok("AUTHORIZED");
    }

    @PostMapping("/generate")
    public ResponseEntity<String> generateToken(@RequestHeader("Authorization") String authHeader){
        String refreshToken = authHeader.substring(7);
        User user = userService.getUserByEmail(jwtUtil.extractEmail(refreshToken));
        String accessToken = jwtUtil.generateAccessToken(user);
        if(user.getName() == null){
            return ResponseEntity.ok(accessToken);
        }
        return new ResponseEntity<String>(accessToken,HttpStatus.CREATED);
    }
    
    @PostMapping("/verify/user/{latitude}/{longitude}")
    public ResponseEntity<String> verifyUser(@RequestBody UserDetailDto userDetail,
                           @RequestHeader("Authorization") String authHeader,
                                     @PathVariable double latitude,
                                     @PathVariable double longitude){
        System.out.println(userDetail);
        System.out.println(authHeader);
        String accessToken = authHeader.substring(7);
        if(jwtUtil.validateToken(accessToken)){
                String userEmail = jwtUtil.extractEmail(accessToken);
                userService.verifyUser(userEmail, userDetail,latitude,longitude);
                return ResponseEntity.ok("User Created");
        }else {
            System.out.println("Access Token not verified");
            return new ResponseEntity<String>("Not AUTHORIZED",HttpStatus.UNAUTHORIZED);
        }
    }

    @PostMapping("/auth/google")
    public ResponseEntity<TokenDto> googleAuth(@RequestBody IdTokenDto IdToken){
        TokenDto tokenDto = googleAuthService.handelGoogleAuthToken(IdToken.getToken());
        if(tokenDto.isUserExists()) {
            return new ResponseEntity<>(tokenDto, HttpStatus.OK);
        }
        return new ResponseEntity<>(tokenDto, HttpStatus.CREATED);
    }

    @PostMapping("/save/user/fcm")
    public ResponseEntity<String> saveUserFcmToken(@RequestBody FcmTokenDto fcmTokenDto,
                                                    @RequestHeader("Authorization") String authHeader
                                                   ){
        String accessToken = authHeader.substring(7);
        if(jwtUtil.validateToken(accessToken)){
            String userEmail = jwtUtil.extractEmail(accessToken);
            userService.saveFcmToken(userEmail,fcmTokenDto);
            return ResponseEntity.ok("FCM registered");

        }else {
            System.out.println("Access Token not verified");
            return new ResponseEntity<String>("Not AUTHORIZED",HttpStatus.UNAUTHORIZED);
        }
    }

    @PostMapping("test/fcm/save")
    public String check(@RequestParam String userEmail){
        try {
            userService.saveFcmToken(userEmail,new FcmTokenDto("token"));
            return "Saved";
        }catch (Exception e){
            return "Exception";
        }
    }
}

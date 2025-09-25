package com.example.ResQ.service;

import com.example.ResQ.dtos.UserDetailDto;
import com.google.firebase.messaging.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FcmService {

    public String sendToAll(String title,String body){
        try{
            Message message = Message.builder()
                .setNotification(Notification.builder()
                        .setTitle(title)
                        .setBody(body)
                        .build())
//                    .setToken("de4O8D1HTSyEu-iNJhLdHO:APA91bGGUMuHmBPoFt3F60zTNdlYhdgLm6ok7uez8CFcFil2Etb3kdW4SvcNWLsHSCpmy64PUWOXNVA_8vlZ5B1VRzGJcuHfXoXlGqacMpKDgp_XMuvpaDQ")
                    .setTopic("all")
//                .setToken("eQPB05_LSBCJOxOsdTHgH1:APA91bE3jg018TPTThTCP1t4KIMng4biu9am9In0btFmc9xWqlE4PeH-vbPjZkYlxGOQpGjlalwagH7cI_5rbSyD5eOzFR-u0_Qs4UY8Ic6_PwG8f28su5E")
                .build();

            String response = FirebaseMessaging.getInstance().send(message);
            return "Message sent Successfully: " + response;
        }catch (FirebaseMessagingException e){
            return "Failed to send Message: " + e.getMessage();
        }
    }

    public String sendAlertToNearByUsers(List<String> fcmTokens,
                                    UserDetailDto userDetailDto) throws FirebaseMessagingException {
        try{
            MulticastMessage message = MulticastMessage.builder()
                    .addAllTokens(fcmTokens)
                    .setNotification(Notification.builder()
                            .setTitle(userDetailDto.getName().toUpperCase()+" needs your help!!!")
                            .setBody("Click to fetch more details ---->")
                            .build())
//                .setToken("cPDcuF-MQS217-VAU4Rh_L:APA91bEmnQJAP-2mPO9o_5CJdI3hX4I96XclvhSBALwNOD7XQigpCYrjDmV2HusK2jlyII9dZ1sDCK3MO9DuzNm4BhyJFlCoEX4X51-v7OYsnxpAeQUUVMY")
                    .build();

            BatchResponse response = FirebaseMessaging.getInstance().sendEachForMulticast(message);
                System.out.println(response.getSuccessCount());
                System.out.println(response.getFailureCount());
            return "Alert broadcast successfully";
        }catch (FirebaseMessagingException e){
            throw e;
        }
    }
}

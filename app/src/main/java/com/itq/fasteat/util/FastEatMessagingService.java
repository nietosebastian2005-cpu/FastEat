package com.itq.fasteat.util;

import androidx.annotation.NonNull;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

public class FastEatMessagingService extends FirebaseMessagingService {
    @Override
    public void onMessageReceived(@NonNull RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        String ordenId = remoteMessage.getData().get("orden_id");
        if (ordenId == null) {
            ordenId = "CAFE01";
        }
        NotificationHelper.mostrarNotificacionListo(getApplicationContext(), ordenId);
    }
}
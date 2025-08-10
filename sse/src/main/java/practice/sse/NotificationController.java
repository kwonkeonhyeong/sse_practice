package practice.sse;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @CrossOrigin(origins = "*")
    @PostMapping("/api/notifications")
    public ResponseEntity<Void> sendNotification(@RequestBody NotificationSendRequest request) {
        notificationService.send(request.message(), "notification");
        return  ResponseEntity.ok().build();
    }
}

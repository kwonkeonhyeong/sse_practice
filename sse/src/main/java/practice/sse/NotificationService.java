package practice.sse;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final Map<String, SseEmitter> emitters = new ConcurrentHashMap<>();

    public SseEmitter subscribe() {

        String emitterId = String.valueOf(System.currentTimeMillis());

        SseEmitter emitter = new SseEmitter();

        emitters.put(emitterId, emitter);

        emitter.onCompletion(() -> emitters.remove(emitterId));
        emitter.onTimeout(emitter::complete);

        emitter.onError((e) -> emitter.complete());

        sendToClient(emitter, emitterId, "subscribe","EventStream Created. [userId=]" + emitterId + "]");

        return emitter;
    }

    public void sendToClient(SseEmitter emitter, String emitterId, String eventName,Object data) {
        try {
            emitter.send(SseEmitter.event()
                    .id(emitterId)
                    .name(eventName)
                    .data(data));
        } catch (IOException e) {
            emitters.remove(emitterId);
        }
    }

    public void send(Object data, String eventName) {
        emitters.forEach((id, emitter) -> {
            sendToClient(emitter, id, eventName, data);
        });
    }
}

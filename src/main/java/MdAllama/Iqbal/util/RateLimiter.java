package MdAllama.Iqbal.util;

import MdAllama.Iqbal.exception.TooManyRequestsException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimiter {

    private static final int LIMIT = 3;
    private static final long WINDOW_SECONDS = 60;
    private final Map<String, Deque<Instant>> hits = new ConcurrentHashMap<>();

    public void check(HttpServletRequest request) {
        String ip = clientIp(request);
        Instant now = Instant.now();
        Deque<Instant> times = hits.computeIfAbsent(ip, k -> new ArrayDeque<>());
        synchronized (times) {
            while (!times.isEmpty() && times.peekFirst().isBefore(now.minusSeconds(WINDOW_SECONDS))) {
                times.pollFirst();
            }
            if (times.size() >= LIMIT) {
                throw new TooManyRequestsException("Bahut saare sawal. 1 minute baad try karein.");
            }
            times.addLast(now);
        }
    }

    // Render proxy ke peeche asli IP X-Forwarded-For mein aati hai
    private String clientIp(HttpServletRequest request) {
        String forwarded = request.getHeader("X-Forwarded-For");
        if (forwarded != null && !forwarded.isBlank()) {
            return forwarded.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
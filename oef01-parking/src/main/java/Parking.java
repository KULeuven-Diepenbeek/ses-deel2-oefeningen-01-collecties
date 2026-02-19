import java.time.Clock;
import java.time.Instant;
import java.util.*;

public class Parking {
    private final Clock clock;
    private final Map<String, Instant> parkedSince = new HashMap<>();
    private final Set<String> hasPaid = new HashSet<>();
    private final List<String> history = new ArrayList<>();

    public Parking(Clock clock) {
        this.clock = clock;
    }

    public void enterParking(String licensePlate) {
        parkedSince.put(licensePlate, clock.instant());
        history.add(licensePlate);
    }

    public double amountToPay(String licensePlate) {
        var duration = parkedSince.get(licensePlate).until(clock.instant());
        var hours = (duration.toMinutes() + 59)/60;
        return hours * 2;
    }

    public boolean tryLeaveParking(String licensePlate) {
        if (hasPaid.contains(licensePlate)) {
            parkedSince.remove(licensePlate);
            hasPaid.remove(licensePlate);
            return true;
        }
        return false;
    }

    public void pay(String licensePlate) {
        hasPaid.add(licensePlate);
    }

    public List<String> history() {
        return Collections.unmodifiableList(history);
    }
}

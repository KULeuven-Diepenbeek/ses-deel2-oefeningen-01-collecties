import java.time.Clock;
import java.util.List;

public class Parking {
    private final Clock clock;

    public Parking(Clock clock) {
        this.clock = clock;
    }

    public void enterParking(String licensePlate) {
    }

    public double amountToPay(String licensePlate) {
        return 0;
    }

    public boolean tryLeaveParking(String licensePlate) {
        return false;
    }

    public void pay(String licensePlate) {
    }

    public List<String> history() {
        return null;
    }
}

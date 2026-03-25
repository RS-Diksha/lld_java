import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RservationRepository {

    private final Map<Integer,Reservation> reservations;

    public RservationRepository()
    {
        this.reservations= new ConcurrentHashMap<>();
    }

    public void save(Reservation r)
    {
        reservations.put(getReservationID(r),r);
    }

}

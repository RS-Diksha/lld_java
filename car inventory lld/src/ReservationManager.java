import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class ReservationManager {

    private final VehicleInventoryManager inventory;
    private final RservationRepository reservationRepository;
    /*Atomic Integer is used  to handle concurrency ,it is thread safe without locks(update the value only if it same as last seen) */
    private final AtomicInteger reservationIdgenerator=new AtomicInteger(0);


    public ReservationManager(VehicleInventoryManager inv)
    {
        this.inventory=inv;
        this.reservationRepository=new RservationRepository();
        this.inventory.setReservationRespository(this.reservationRepository);
    }




}

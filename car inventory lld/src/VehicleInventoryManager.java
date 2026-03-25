import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

public class VehicleInventoryManager {
//     vehicle id to vehicle
    private final ConcurrentMap<Integer,Vehicle> vehicles =new ConcurrentHashMap<>();
    /*vehicle id to list of reservation id */
    private final ConcurrentMap<Integer,List<Integer>> vehicleBookingIds =new ConcurrentHashMap<>();
   //making locks on every vehicle
    private final ConcurrentMap<Integer, ReentrantLock> vehicleLocks =new ConcurrentHashMap<>();
     /*to know reservation object with id to know time */
    private ReservationRespository reservationRespository;

    public void AddVehicle(Vehicle v)
    {
        vehicles.put(v.getVehicleId(),v);
    }

   public Optional<Vehicle>vehicleGetBYId(int id)
   {
       return Optional.ofNullable(vehicles.get(id));
   }

   public void setReservationRespository(ReservationRespository reservationRespository)
   {
       this.reservationRespository = reservationRespository;
   }

   private ReentrantLock lockForVehicle(int vid)
   {
       vehicleLocks.putIfAbsent(vid,new ReentrantLock());
       return vehicleLocks.get(vid);
   }

   public boolean isAvailable(int vid, Date s,Date e)
   {
       List<Integer> rid= vehicleBookingIds.get(vid)   ;
       for(auto id:rid)
       {
           Reservation r=reservationRespository.getReservation(id);
           if((r.StartTime<=s&&r.endTime>=e)||(r.StartTime>=s&&r.endTime<=e)||(r.StartTime<=s&&r.endTime>=e)
               return false;
       }
       return true;
   }
/* atomic booking */
   public boolean bookVehicle(int vid, int rid, Date start, Date end)
   {
       ReentrantLock rl=lockForVehicle(vid);
       rl.lock();
       try
       {
         if(!isAvailable(vid,start,end))
             return false;
         vehicleBookingIds.putIfAbsent(vid,new ArrayList<>());
         vehicleBookingIds.get(vid).add(rid);
         vehicles.get(vid).setStatus(VehicleStatus.Booked);
         return true;

       }
       finally{
           rl.unlock();
       }
   }

 /*atomic booking release */
   public void release(int vid,int rid,Date start,Date end)
   {
       ReentrantLock r1=lockForVehicle(vid);
       r1.lock();
       try
       {
           List<Integer> lst=vehicleBookingIds.get(vid);
           lst.remove(Integer.valueOf(rid));
           if((vehicleBookingIds.get(vid))==NULL )
           {
             vehicles.get(vid).setStatus(VehicleId.AVAILABLE);
           }
       }
       finally
       {
        r1.unlock();
       }
   }

   /*Search*/
    public List<Vehicle> listAllAvailableVehicles(VehicleType type,Date s,Date end)
    {
        return vehicles.values().stream().
                filter(e->e.getVehicleType()==type).
                filter(e->isAvailable(e.getKey(),s,end)).
                collect(Collectors.toList());

    }




}

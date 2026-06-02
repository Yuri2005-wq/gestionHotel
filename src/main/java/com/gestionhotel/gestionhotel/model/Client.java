package com.gestionhotel.gestionhotel.model;
import java.util.*;


public class Client {
   private String idClient;
   private String nom;
   private String prenom;
   private int telephone;
   private String cniPasseport;

   public Client(){
       this.idClient = UUID.randomUUID().toString();
   }


   public Collection<Reservation> reservation;
   
   
   public Collection<Reservation> getReservation() {
      if (reservation == null)
         reservation = new HashSet<Reservation>();
      return reservation;
   }
   
   public Iterator getIteratorReservation() {
      if (reservation == null)
         reservation = new HashSet<Reservation>();
      return reservation.iterator();
   }
   public void setReservation(Collection<Reservation> newReservation) {
      removeAllReservation();
      for (Iterator iter = newReservation.iterator(); iter.hasNext();)
         addReservation((Reservation)iter.next());
   }
   public void addReservation(Reservation newReservation) {
      if (newReservation == null)
         return;
      if (this.reservation == null)
         this.reservation = new HashSet<Reservation>();
      if (!this.reservation.contains(newReservation))
         this.reservation.add(newReservation);
   }
   public void removeReservation(Reservation oldReservation) {
      if (oldReservation == null)
         return;
      if (this.reservation != null)
         if (this.reservation.contains(oldReservation))
            this.reservation.remove(oldReservation);
   }
   public void removeAllReservation() {
      if (reservation != null)
         reservation.clear();
   }

}
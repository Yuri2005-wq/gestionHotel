package com.gestionhotel.gestionhotel.model;
import java.util.*;

public class Reservation {
   private String idReservation;
   private Date dateDebut;
   private Date dateFin;
   private String statut;

   public Reservation(){
      this.idReservation = UUID.randomUUID().toString();
   }
   public void annulerReservation() {
      // TODO: implement
   }

}
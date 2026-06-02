package com.gestionhotel.gestionhotel.model;
import java.util.*;

public class Sejour {
   private String idSejour;
   private Date dateHeureCheckIn;
   private Date dateHeureCheckOut;
   private double montantTotal;
   private boolean estPayer;
   
   public Client client;
   public Chambre chambre;

   public Sejour(){
      this.idSejour = UUID.randomUUID().toString();
   }
   public double caculMontantTotal() {
      // TODO: implement
      return 0;
   }
   
   public void validerCheckOut() {
      // TODO: implement
   }
   
   
   public Client getClient() {
      return client;
   }

   public void setClient(Client newClient) {

      this.client = newClient;
   }

   public Chambre getChambre() {
      return chambre;
   }

   public void setChambre(Chambre newChambre) {

      this.chambre = newChambre;
   }

}
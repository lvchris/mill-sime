package fr.ippon.mill.cereal.domain;

import fr.ippon.mill.farmer.domain.Farmer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;


public class Depot {

  private UUID reference;
  private Farmer farmer;
  private Cereal cereal;
  private LocalDateTime deliveryDateTime;

  public Depot() {
  }

  public Depot(UUID reference, Farmer farmer, Cereal cereal, LocalDateTime deliveryDateTime) {
    this.reference = reference;
    this.farmer = farmer;
    this.cereal = cereal;
    this.deliveryDateTime = deliveryDateTime;
  }

  public UUID getReference() {
    return reference;
  }

  public Farmer getFarmer() {
    return farmer;
  }

  public Cereal getCereal() {
    return cereal;
  }

  public LocalDateTime getDeliveryDateTime() {
    return deliveryDateTime;
  }

}

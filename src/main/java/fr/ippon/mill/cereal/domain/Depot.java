package fr.ippon.mill.cereal.domain;

import fr.ippon.mill.error.domain.Assert;
import fr.ippon.mill.farmer.domain.Farmer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;


public class Depot {

  private UUID reference;
  private Farmer farmer;
  private Cereal cereal;
  private LocalDateTime deliveryDateTime;

  public static Depot create(Farmer farmer, Cereal cereal, LocalDateTime deliveryDateTime) {
    return new Depot(UUID.randomUUID(), farmer, cereal, deliveryDateTime);
  }

  public Depot(UUID reference, Farmer farmer, Cereal cereal, LocalDateTime deliveryDateTime) {
    Assert.assertNotNull("reference", reference);
    Assert.assertNotNull("farmer", farmer);
    Assert.assertNotNull("cereal", cereal);
    Assert.assertNotNull("deliveryDateTime", deliveryDateTime);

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

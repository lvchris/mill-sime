package fr.ippon.mill.cereal.domain;

import java.util.Date;
import java.util.UUID;

public class Cereal {
  private final UUID reference;
  private final CerealType cereal;
  private final UUID farmerId;
  private final Date deliveryDate;
  private final double quantity;

  public Cereal(UUID reference, CerealType cereal, UUID farmerId, Date deliveryDate, double quantity) {
    this.reference = reference;
    this.cereal = cereal;
    this.farmerId = farmerId;
    this.deliveryDate = deliveryDate;
    this.quantity = quantity;
  }

  public CerealType getCereal() {
    return cereal;
  }

  public UUID getFarmerId() {
    return farmerId;
  }

  public Date getDeliveryDate() {
    return deliveryDate;
  }

  public double getQuantity() {
    return quantity;
  }
}

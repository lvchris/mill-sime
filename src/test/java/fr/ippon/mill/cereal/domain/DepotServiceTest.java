package fr.ippon.mill.cereal.domain;

import fr.ippon.mill.error.domain.Assert;
import fr.ippon.mill.farmer.domain.Farmer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DepotServiceTest {

  @Test
  void depotValid_RegisterCereal_depotSaved() {
    // given
    Farmer farmer = Farmer.create("TestF", "TestL", "email", "000");
    Depot depot = Depot.create(farmer, Cereal.BLE, LocalDateTime.now().plusDays(8));
    LocalDepotRepository dr = new LocalDepotRepository();
    DepotService ds = new DepotService(dr);

    // When
    ds.register(depot);

    // Then
    Assertions.assertEquals(depot, dr.depotSaved);
  }

  @Test
  void depotWithDeliveryDateTimeToDay_RegisterCereal_thrownInvalidDeliveryDateTime() {

  }

  private static class LocalDepotRepository implements DepotRepository {
    Depot depotSaved;

    public void save(Depot depot) {
      depotSaved = depot;
    }
  }
}

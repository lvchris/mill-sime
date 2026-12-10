package fr.ippon.mill.cereal.domain;

import fr.ippon.mill.error.domain.Assert;
import fr.ippon.mill.farmer.domain.Farmer;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DepotServiceTest {



  @Test
  void depotValid_RegisterCereal_depotSaved() {
    // given
    Farmer farmer = new Farmer(UUID.randomUUID(), "TestF", "TestL", "email", "000");
    Depot depot = new Depot(UUID.randomUUID(), farmer,Cereal.BLE,  LocalDateTime.now().plusDays(8));
    DepotRepository dr = new LocalDepotRepository();
    DepotService ds = new DepotService(dr);

    // When
    ds.register(depot);

    // Then

  }

  private class LocalDepotRepository {

  }
}

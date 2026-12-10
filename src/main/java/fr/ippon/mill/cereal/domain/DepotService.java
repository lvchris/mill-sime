package fr.ippon.mill.cereal.domain;

public class DepotService {

  private final DepotRepository depotRepository;

  public DepotService(DepotRepository depotRepository) {
    this.depotRepository = depotRepository;
  }

  public void register(Depot depot) {
    depotRepository.save(depot);
  }
}

package ro.iuliu;

import java.util.List;

public class DeliveryThread extends Thread {

  private List<DeliveryPackage> packages;

  public DeliveryThread(List<DeliveryPackage> packages) {
    this.packages = packages;
  }

  @Override
  public void run() {
    DeliveryPackage first = packages.get(0);

    System.out.println(
        "Delivering for "
            + first.getLocation()
            + " and date "
            + first.getDeliveryDate()
            + " in "
            + first.getDistance()
            + " seconds");

    try {
      Thread.sleep(first.getDistance() * 1000L);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}

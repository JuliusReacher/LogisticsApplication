package ro.iuliu;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {

  public static void main(String[] args) throws IOException, InterruptedException {

    PackageReader reader = new PackageReader();
    List<DeliveryPackage> packages = reader.readPackages();

    DeliveryCalculator calculator = new DeliveryCalculator();
    Map<String, List<DeliveryPackage>> groups = calculator.groupPackages(packages);

    List<DeliveryThread> threads = new ArrayList<>();

    int totalValue = 0;
    int totalRevenue = 0;

    for (List<DeliveryPackage> group : groups.values()) {
      totalValue += calculator.calculateGroupValue(group);
      totalRevenue += calculator.calculateGroupRevenue(group);

      DeliveryThread thread = new DeliveryThread(group);
      threads.add(thread);
      thread.start();
    }

    for (DeliveryThread thread : threads) {
      thread.join();
    }

    System.out.println("Total value: " + totalValue + " LEI");
    System.out.println("Total revenue: " + totalRevenue + " LEI");
  }
}

package ro.iuliu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DeliveryCalculator {

  public Map<String, List<DeliveryPackage>> groupPackages(List<DeliveryPackage> packages) {

    Map<String, List<DeliveryPackage>> groups = new HashMap<>();

    for (DeliveryPackage deliveryPackage : packages) {
      String key = deliveryPackage.getLocation() + " " + deliveryPackage.getDeliveryDate();

      if (!groups.containsKey(key)) {
        groups.put(key, new ArrayList<>());
      }

      groups.get(key).add(deliveryPackage);
    }

    return groups;
  }

  public int calculateGroupValue(List<DeliveryPackage> packages) {
    int total = 0;

    for (DeliveryPackage deliveryPackage : packages) {
      total += deliveryPackage.getValue();
    }

    return total;
  }

  public int calculateGroupRevenue(List<DeliveryPackage> packages) {
    return packages.get(0).getDistance();
  }
}

package ro.iuliu;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class PackageReader {

  public List<DeliveryPackage> readPackages() throws IOException {
    List<DeliveryPackage> packages = new ArrayList<>();

    try (BufferedReader reader =
        new BufferedReader(
            new InputStreamReader(getClass().getResourceAsStream("/packages.csv")))) {

      String line;

      while ((line = reader.readLine()) != null) {

        if (line.isBlank()) {
          continue;
        }

        String[] data = line.split(",");

        DeliveryPackage deliveryPackage =
            new DeliveryPackage(
                data[0], Integer.parseInt(data[1]), Integer.parseInt(data[2]), data[3]);

        packages.add(deliveryPackage);
      }
    }

    return packages;
  }
}

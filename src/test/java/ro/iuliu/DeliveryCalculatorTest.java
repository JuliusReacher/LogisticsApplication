package ro.iuliu;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DeliveryCalculatorTest {

  @Test
  void testGroupPackages() {
    DeliveryCalculator calculator = new DeliveryCalculator();

    List<DeliveryPackage> packages =
        List.of(
            new DeliveryPackage("Apahida", 15, 100, "2017-09-01"),
            new DeliveryPackage("Apahida", 15, 150, "2017-09-01"),
            new DeliveryPackage("Turda", 29, 200, "2017-09-01"));

    assertEquals(2, calculator.groupPackages(packages).size());
  }

  @Test
  void testCalculateGroupValue() {
    DeliveryCalculator calculator = new DeliveryCalculator();

    List<DeliveryPackage> packages =
        List.of(
            new DeliveryPackage("Apahida", 15, 100, "2017-09-01"),
            new DeliveryPackage("Apahida", 15, 150, "2017-09-01"));

    assertEquals(250, calculator.calculateGroupValue(packages));
  }

  @Test
  void testCalculateGroupRevenue() {
    DeliveryCalculator calculator = new DeliveryCalculator();

    List<DeliveryPackage> packages =
        List.of(
            new DeliveryPackage("Apahida", 15, 100, "2017-09-01"),
            new DeliveryPackage("Apahida", 15, 150, "2017-09-01"));

    assertEquals(15, calculator.calculateGroupRevenue(packages));
  }
}

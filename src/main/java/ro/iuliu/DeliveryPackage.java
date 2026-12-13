package ro.iuliu;

public class DeliveryPackage {

  private String location;
  private int distance;
  private int value;
  private String deliveryDate;

  public DeliveryPackage(String location, int distance, int value, String deliveryDate) {
    this.location = location;
    this.distance = distance;
    this.value = value;
    this.deliveryDate = deliveryDate;
  }

  public String getLocation() {
    return location;
  }

  public int getDistance() {
    return distance;
  }

  public int getValue() {
    return value;
  }

  public String getDeliveryDate() {
    return deliveryDate;
  }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodbridge.volunteers;

/*
 * Author: Uche Uche
 * Purpose: Represents a delivery assignment
 * including pickup and delivery locations.
 */
public class Delivery {
    private String pickupLocation;
    private String deliveryLocation;

    public Delivery(String pickupLocation, String deliveryLocation) {
        this.pickupLocation = pickupLocation;
        this.deliveryLocation = deliveryLocation;
    }
    
    public String getPickupLocation() {
        return pickupLocation;
    }

    public String getDeliveryLocation() {
        return deliveryLocation;
    }
}

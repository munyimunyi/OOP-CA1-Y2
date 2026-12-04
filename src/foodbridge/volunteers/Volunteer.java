/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodbridge.volunteers;
import java.io.Serializable;
/*
 * Author: Uche Uche
 * Purpose: Represents a volunteer and stores
 * volunteer details and completed deliveries.
 */
public class Volunteer extends Person implements Serializable {

    private String address;
    private int deliveriesCompleted;

    public Volunteer(String name, String email, String address) {
        super(name, email);
        this.address = address;
        deliveriesCompleted = 0;
    }
/*
 * Increases the number of deliveries completed
 * by the volunteer.
 */
    public void completeDelivery() {
        deliveriesCompleted++;
    }

    public String getAddress() {
        return address;
    }
    
    public int getDeliveriesCompleted() {
        return deliveriesCompleted;
    }
    
}
    
    
    
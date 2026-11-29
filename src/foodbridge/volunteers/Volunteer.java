/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodbridge.volunteers;
import java.io.Serializable;
/**
 *
 * @author Uchej
 */
public class Volunteer extends Person implements Serializable {

    private String address;
    private int deliveriesCompleted;

    public Volunteer(String name, String email, String address) {
        super(name, email);
        this.address = address;
        deliveriesCompleted = 0;
    }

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
    
    
    
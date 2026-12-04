/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Ethan
 */

package foodbridge.foodrequest;

// This is the parent class for all food requests.
// IndividualRequest and OrganisationRequest inherit from this class.
// Serializable allows request objects to be saved to and loaded from files.
public class FoodRequest implements java.io.Serializable {
    
// Version number used when saving and loading request objects.
    private static final long serialVersionUID = 1L;
    
// ENCAPSULATION:
// These variables are private, so other classes cannot access them directly.
// Each request stores its ID, donation ID, requester name,
// food type, quantity and current status.
    // Data members
    private int requestId;
    private int donationId;
    private String requesterName;
    private String foodType;
    private int quantity;
    private String status;
    
// CONSTRUCTOR:
// Runs when a new FoodRequest object is created.
// Stores the information supplied by the user.
// Every new request starts with a "Pending" status.
    public FoodRequest(int requestId, int donationId,
            String requesterName, String foodType,
            int quantity) {

        this.requestId = requestId;
        this.donationId = donationId;
        this.requesterName = requesterName;
        this.foodType = foodType;
        this.quantity = quantity;
        this.status = "Pending";
    }

    // Getters
    public int getRequestId() {
        return requestId;
    }

    public int getDonationId() {
        return donationId;
    }

    public String getRequesterName() {
        return requesterName;
    }

    public String getFoodType() {
        return foodType;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getStatus() {
        return status;
    }

   
    // SETTER - ENCAPSULATION:
    // Allows the request status to be changed.
    // For example, from "Pending" to "Approved".
    // The status variable is private, so we use this method to update it.
    public void setStatus(String status) {
        this.status = status;
    }


    // POLYMORPHISM:
    // Returns the main details of a food request as a String.
    // IndividualRequest and OrganisationRequest can override this method
    // to include extra information specific to each request type.
    // This allows different request objects to use the same method name.

    public String getDetails() {
        return "Request ID: " + requestId
                + "\nDonation ID: " + donationId
                + "\nName: " + requesterName
                + "\nFood Type: " + foodType
                + "\nQuantity: " + quantity
                + "\nStatus: " + status;
    }
}

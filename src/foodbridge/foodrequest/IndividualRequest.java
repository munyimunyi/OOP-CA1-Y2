/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Ethan
 */

package foodbridge.foodrequest;

// INHERITANCE:
// IndividualRequest is a child class of FoodRequest.
// It inherits the common request information and methods.
// It also stores the household size for individual requests.

public class IndividualRequest extends FoodRequest {

// ENCAPSULATION:
// This private variable stores the number of people
// in the household making the food request.

    private int householdSize;

// CONSTRUCTOR:
// Creates a new IndividualRequest object.
// super() calls the FoodRequest parent constructor
// to initialise the common request information.
// The household size is then stored separately.
    // Constructor
    public IndividualRequest(int requestId, int donationId,
            String requesterName, String foodType,
            int quantity, int householdSize) {

        super(requestId, donationId, requesterName,
                foodType, quantity);

        this.householdSize = householdSize;
    }

// GETTER:
// Returns the household size.
// This allows other classes to read the private variable.
    // Getter
    public int getHouseholdSize() {
        return householdSize;
    }


// POLYMORPHISM - METHOD OVERRIDING:
// This replaces the parent's getDetails() implementation.
// super.getDetails() retrieves the common request information.
// We then add the household size to the displayed details.
    @Override
    public String getDetails() {
        return super.getDetails()
                + "\nHousehold Size: " + householdSize;
    }
}


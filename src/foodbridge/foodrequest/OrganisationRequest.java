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
// OrganisationRequest is a child class of FoodRequest.
// It inherits the common request information and methods.
// It also stores the type of organisation making the request.
public class OrganisationRequest extends FoodRequest {

// ENCAPSULATION:
// This private variable stores the organisation type,
// such as a charity or food bank.
// Other classes access it through a getter method.
    private String organisationType;


// CONSTRUCTOR:
// Creates a new OrganisationRequest object.
// super() calls the FoodRequest parent constructor
// to initialise the common request details.
// The organisation type is then stored separately.
    public OrganisationRequest(int requestId, int donationId,
            String requesterName, String foodType,
            int quantity, String organisationType) {

        super(requestId, donationId, requesterName,
                foodType, quantity);

        this.organisationType = organisationType;
    }


// GETTER:
// Returns the organisation type stored in this object.
// This is an example of encapsulation.
    public String getOrganisationType() {
        return organisationType;
    }


// POLYMORPHISM - METHOD OVERRIDING:
// Overrides getDetails() from the FoodRequest parent class.
// super.getDetails() returns the common request information.
// We then add the organisation type to the result.
    @Override
    public String getDetails() {
        return super.getDetails()
                + "\nOrganisation Type: " + organisationType;
    }
}

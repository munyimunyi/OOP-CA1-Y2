/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Ethan
 */

package foodbridge.foodrequest;

import java.util.ArrayList;

import java.io.*;

// INTERFACE IMPLEMENTATION:
// RequestManager manages all food requests in the application.
// It implements RequestFileStorage, which defines methods
// for saving and loading requests from files.
public class RequestManager implements RequestFileStorage {


// ARRAYLIST AND ENCAPSULATION:
// Stores FoodRequest objects in a dynamically sized list.
// The list can contain IndividualRequest and OrganisationRequest objects.
// It is private so other classes cannot directly replace it.
    private ArrayList<FoodRequest> requests;


// CONSTRUCTOR:
// Runs when a new RequestManager object is created.
// Initialises an empty ArrayList ready to store food requests.
    public RequestManager() {
        requests = new ArrayList<>();
    }

 
// ADD REQUEST:
// Receives a FoodRequest object and adds it to the ArrayList.
// Because both request types inherit from FoodRequest,
// this method can accept either type.
    public void addRequest(FoodRequest request) {
        requests.add(request);
    }


// DISPLAY REQUESTS:
// Uses an enhanced for loop to go through every request.
// Calls getDetails() on each object to retrieve its information.
// Polymorphism allows each request type to display its own details.
    public String displayRequests() {
        String result = "";

        for (FoodRequest request : requests) {
            result += request.getDetails() + "\n\n";
        }

        return result;
    }


    // SEARCH REQUEST:
    // Loops through the ArrayList looking for a matching request ID.
    // Returns the matching FoodRequest object if found.
    // Returns null if no request has that ID.
    public FoodRequest searchRequest(int id) {
        for (FoodRequest request : requests) {
            if (request.getRequestId() == id) {
                return request;
            }
        }

        return null;
    }

  
    // DELETE REQUEST:
    // Uses searchRequest() to find the request by its ID.
    // Removes the request from the ArrayList if it exists.
    // Returns true if deleted, or false if not found.
    public boolean deleteRequest(int id) {
        FoodRequest request = searchRequest(id);

        if (request != null) {
            requests.remove(request);
            return true;
        }

        return false;
    }

 
    // UPDATE STATUS:
    // Finds a request using its ID.
    // Calls setStatus() to change the request status.
    // Returns true if updated, or false if the ID does not exist.
    public boolean updateStatus(int id, String status) {
        FoodRequest request = searchRequest(id);

        if (request != null) {
            request.setStatus(status);
            return true;
        }

        return false;
    }

    // FILE HANDLING - SAVE:
    // Uses ObjectOutputStream and FileOutputStream to save
    // the entire ArrayList of food requests to a file.
    // try-with-resources automatically closes the file.
    // IOException is declared in case saving fails.
    @Override
    public void saveRequests(String filename) throws IOException {

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                        new FileOutputStream(filename))) {

            output.writeObject(requests);
        }
    }


    // FILE HANDLING - LOAD:
    // Uses ObjectInputStream and FileInputStream to read
    // previously saved food requests from a file.
    // The loaded objects replace the current ArrayList.
    // Exceptions are declared for file errors or unknown classes.
    @Override
    @SuppressWarnings("unchecked")
    public void loadRequests(String filename)
            throws IOException, ClassNotFoundException {

        try (ObjectInputStream input =
                new ObjectInputStream(
                        new FileInputStream(filename))) {

            requests = (ArrayList<FoodRequest>) input.readObject();
        }
    }

    // GENERATE REQUEST ID:
    // Searches the ArrayList for the highest existing request ID.
    // Adds 1 to that number to generate the next request ID.
    // If the list is empty, the first ID will be 1.    
public int getNextRequestId() {
    int maxId = 0;

    for (FoodRequest request : requests) {
        if (request.getRequestId() > maxId) {
            maxId = request.getRequestId();
        }
    }

    return maxId + 1;
}

 
    // GET REQUESTS - ENCAPSULATION:
    // Returns a new ArrayList containing the current requests.
    // This prevents other classes from directly modifying
    // the manager's original ArrayList through the returned list.   
public ArrayList<FoodRequest> getRequests() {
    return new ArrayList<>(requests);
}

}



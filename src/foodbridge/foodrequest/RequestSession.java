/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Ethan
 */


package foodbridge.foodrequest;

import java.io.File;
import java.io.IOException;

// REQUEST SESSION:
// This class manages the shared Food Request data.
// It ensures different GUI windows use the same RequestManager.
// It also handles loading and saving requests to a file.
public final class RequestSession {

// SHARED REQUEST MANAGER:
// Creates one RequestManager shared across the application.
// static means it belongs to the class, not an individual object.
// final prevents the manager reference from being reassigned.
    private static final RequestManager manager =
            new RequestManager();

// FILE STORAGE:
// Stores the filename used to save food requests.
// All requests are saved to foodrequests.dat.
// The file is located relative to the application's working directory.
    private static final String FILE_NAME =
            "foodrequests.dat";

// LOAD SAVED REQUESTS:
// This static block runs when RequestSession is first initialised.
// It checks whether the saved request file exists.
// If it exists, the saved requests are loaded into RequestManager.
// Exception handling deals with errors during loading.
    static {
        File file = new File(FILE_NAME);

        if (file.exists()) {
            try {
                manager.loadRequests(FILE_NAME);
            } catch (IOException | ClassNotFoundException e) {
                System.err.println(
                    "Error loading requests: " + e.getMessage());
            }
        }
    }

// PRIVATE CONSTRUCTOR:
// Prevents other classes from creating RequestSession objects.
// All functionality is accessed through static methods.
    private RequestSession() {
    }

// GET MANAGER:
// Returns the shared RequestManager object.
// This allows different GUI windows to access the same requests.
    public static RequestManager getManager() {
        return manager;
    }

// SAVE REQUESTS:
// Calls RequestManager to save the current requests.
// The requests are written to foodrequests.dat.
// IOException allows the caller to handle saving errors.
    public static void saveToFile() throws IOException {
        manager.saveRequests(FILE_NAME);
    }
}


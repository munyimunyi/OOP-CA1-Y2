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

public final class RequestSession {

    private static final RequestManager manager =
            new RequestManager();

    private static final String FILE_NAME =
            "foodrequests.dat";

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

    private RequestSession() {
    }

    public static RequestManager getManager() {
        return manager;
    }

    public static void saveToFile() throws IOException {
        manager.saveRequests(FILE_NAME);
    }
}


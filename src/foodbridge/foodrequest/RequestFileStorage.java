/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
/**
 *
 * @author Ethan
 */

package foodbridge.foodrequest;

import java.io.IOException;

    // INTERFACE - ABSTRACTION:
    // Defines the methods needed to save and load food requests.
    // RequestManager implements this interface.
    // The interface specifies WHAT methods are required,
    // while RequestManager defines HOW they work.
public interface RequestFileStorage {

    // SAVE METHOD:
    // Requires implementing classes to provide a method
    // that saves food requests to the specified filename.
    // IOException indicates that file operations may fail.
    void saveRequests(String filename) throws IOException;

    // LOAD METHOD:
    // Requires implementing classes to provide a method
    // that loads previously saved food requests from a file.
    // IOException handles file errors, while
    // ClassNotFoundException handles unknown serialized classes.
    void loadRequests(String filename)
            throws IOException, ClassNotFoundException;
}

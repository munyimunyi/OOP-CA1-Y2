/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodbridge.volunteers;
import java.io.Serializable;
/*
 * Author: Uche Uche
 * Purpose: Superclass that stores common
 * information shared by volunteers.
 */
public class Person implements Serializable {
    
    protected String name;
    protected String email;

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }
    
    

}

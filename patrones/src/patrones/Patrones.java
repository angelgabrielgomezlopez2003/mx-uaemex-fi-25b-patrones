
package patrones;

import patrones.uaemex.fi.isii.patterns.factory.Ship;
import patrones.uaemex.fi.isii.patterns.factory.Truck;

/**
 *
 * @author agomezl020
 */
public class Patrones {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Patron FACTORY
        Ship ship = new Ship();
        Truck truck = new Truck();
        
        System.out.println("Demostracion de factory");
        ship.deliver();
        truck.deliver();
        
        //Patron PROTOTYPE
        System.out.println("Demostracion de prototype");
        Ship originalShip = new Ship();

        Ship clonedShip = (Ship) originalShip.clone();
        System.out.println("Original: ");
        originalShip.deliver();
        System.out.println("Clon: ");
        clonedShip.deliver();
        
        //Patron BUILDER
        System.out.println("Demostracion de builder");
        Truck truckb = (Truck)new Truck().setTipoCarga("alimentos");
        truckb.builder();
    }
    
}

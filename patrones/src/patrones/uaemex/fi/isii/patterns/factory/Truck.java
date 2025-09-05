
package patrones.uaemex.fi.isii.patterns.factory;

/**
 *
 * @author agomezl020
 */
public class Truck implements Factory{
    @Override
    public void deliver(){
        System.out.println("Entrega de caja");
    }
}

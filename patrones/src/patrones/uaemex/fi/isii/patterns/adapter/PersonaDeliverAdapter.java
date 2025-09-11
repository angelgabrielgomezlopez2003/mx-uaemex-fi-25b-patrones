
package patrones.uaemex.fi.isii.patterns.adapter;
import patrones.uaemex.fi.isii.patterns.factory.Factory;
import patrones.uaemex.fi.isii.patterns.bridge.Transport;

/**
 *
 * @author agomezl020
 */
public class PersonaDeliverAdapter implements Factory, Transport{
    @Override
    public void deliver(){
        Persona persona = new Persona();
        persona.deliverPackage();
    }
}

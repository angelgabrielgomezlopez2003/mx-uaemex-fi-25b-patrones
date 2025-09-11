
package patrones.uaemex.fi.isii.patterns.bridge;

/**
 *
 * @author agomezl020
 */
public abstract class TransportBridge implements Transport{
    private WorkAction pickup;
    private WorkAction travel;
    private WorkAction deliver;

    protected TransportBridge(WorkAction pickup, WorkAction travel, WorkAction deliver) {
        this.pickup = pickup;
        this.travel = travel;
        this.deliver = deliver;
    }
    
}

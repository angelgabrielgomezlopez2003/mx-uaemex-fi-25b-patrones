
package patrones;

/**
 *
 * @author agomezl020
 */
public class Patrones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Hello world!");
        
        Singleton singleton = null;
        System.out.println("Valor inicial de singleton: " + singleton);
        singleton = Singleton.getInstance();
        System.out.println("Valor nueva instancia: " + singleton);
    }
    
}

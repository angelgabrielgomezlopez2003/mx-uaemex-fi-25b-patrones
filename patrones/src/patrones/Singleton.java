
package patrones;

/**
 *
 * @author agomezl020
 */
public class Singleton {
    private static Singleton instance;
    
    private Singleton (){
        //Constructor privado
    }
    
    public static Singleton getInstance(){
        if(instance == null){
            instance = new Singleton();
        }
        return null;
    }
    
    public void showMessage(){
        System.out.println("Hello, I am singleton");
    }
}

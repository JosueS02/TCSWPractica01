package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author josue
 */
public class Ejemplo {
    
    int a;
    int b;
    
    public Ejemplo(){
        
        a=10;
        b=10;
    }
    
    public Ejemplo(int a, int b){
        
        this.a = a;
        this.b = b;
    }
    
    public void suma(){
        
        int c=a+b;
        Logger.getLogger(Ejemplo.class.getName()).log(Level.SEVERE, "suma: {0}", c);
    }
}

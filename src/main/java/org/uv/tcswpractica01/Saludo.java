package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author josue
 */
public class Saludo implements Mensaje {

    @Override
    public void msg() {
        Logger.getLogger(Saludo.class.getName()).log(Level.SEVERE, "Hola mundo");    
    }
    
}

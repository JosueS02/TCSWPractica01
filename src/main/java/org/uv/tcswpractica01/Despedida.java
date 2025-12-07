package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author josue
 */
public class Despedida implements Mensaje{

    @Override
    public void msg() {
        Logger.getLogger(Despedida.class.getName()).log(Level.SEVERE, "Adios mundo..");
    }
    
}

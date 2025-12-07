package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author josue
 */
public class SingletonSample {

    static int a;

    private SingletonSample() {
    }

    public static void principal() {
        Logger.getLogger(SingletonSample.class.getName()).log(Level.SEVERE, "Metodo");
    }

    static {
        Logger.getLogger(SingletonSample.class.getName()).log(Level.SEVERE, "Bloque");
    }
}

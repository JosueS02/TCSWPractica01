package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.uv.tcswpractica01.Ejemplo;

/**
 *
 * @author josue
 */
/**
 * SingletonSampleDos sin = SingletonSampleDos.getInstance(); SingletonSampleDos
 * sin2 = SingletonSampleDos.getInstance(); SingletonSampleDos sin3 =
 * SingletonSampleDos.getInstance();
 *
 * System.out.println(sin); System.out.println(sin2); System.out.println(sin3);
 *
 * SingletonSampleDos obj1 = SingletonSampleDos.getInstance();
 * SingletonSampleDos obj2 = SingletonSampleDos.getInstance();
 *
 * System.out.println(obj1 == obj2); SingletonSample sin = new
 * SingletonSample(); SingletonSample.principal(); SingletonSample.a = 10;
 * IMensaje m; m = new SaludoI(); m.imprimir();
 *
 * m = new DespedidaI(); m.imprimir();
 *
 * m = new IMensaje() {
 *
 * @Override public void imprimir() {
 *
 * System.out.println("Otro msg ..."); } }; m.imprimir(); Mensaje m; m = new
 * Saludo(); m.imprimir();
 *
 * m = new Despedida(); m.imprimir();
 *
 * m = new Mensaje(){
 * @Override public void msg() { System.out.println("Otro Msg"); }
 *
 * };
 *
 * m.imprimir(); ejemplo ej = new ejemplo(); ej.suma();
 *
 * System.out.println(ej);
 *
 *
 * System.out.println("Hello World!");
 */

public class TCSWPractica01 {

     public static void main(String[] args) {
        ConexionBD con=ConexionBD.getInstance();
        
        String sql = "INSERT INTO empleados(clave, nombre, direccion, telefono) "
                   + "VALUES ('41','Gabriel','Av. 3333','77777')";
        boolean res = con.execute(sql);
        if(res)
          Logger.getLogger(TCSWPractica01.class.getName()).log(Level.INFO, "Se guardo");
        else
          Logger.getLogger(TCSWPractica01.class.getName()).log(Level.INFO, "No se guardo");
    }
}

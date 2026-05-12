/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sgbd.firebird;

/**
 *
 * @author Anna
 */
public class Firebird {
    
     public void iniciarFirebird() {
        System.out.println("Conectado ao banco Firebird");
    }

    public void executarFirebird(String sql) {
        System.out.println("Executando no Firebird: " + sql);
    }
}
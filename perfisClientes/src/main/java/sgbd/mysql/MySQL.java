/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sgbd.mysql;

/**
 *
 * @author Anna
 */
public class MySQL {
    
     public void conectarMySQL() {
        System.out.println("Conectado ao banco MySQL");
    }

    public void executarMySQL(String sql) {
        System.out.println("Executando no MySQL: " + sql);
    }
}
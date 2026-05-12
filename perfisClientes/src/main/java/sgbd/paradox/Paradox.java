/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sgbd.paradox;

/**
 *
 * @author Anna
 */
public class Paradox {
    
    public void abrirParadox() {
        System.out.println("Conectado ao banco Paradox");
    }

    public void rodarParadox(String sql) {
        System.out.println("Executando no Paradox: " + sql);
    }
}
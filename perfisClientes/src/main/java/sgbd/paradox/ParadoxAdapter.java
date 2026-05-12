/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sgbd.paradox;

/**
 *
 * @author Anna
 */
import interfaces.BancoDados;

public class ParadoxAdapter implements BancoDados{
  
    private Paradox paradox;

    public ParadoxAdapter() {
        paradox = new Paradox();
    }

    @Override
    public void conectar() {
        paradox.abrirParadox();
    }

    @Override
    public void executarQuery(String sql) {
        paradox.rodarParadox(sql);
    }
}
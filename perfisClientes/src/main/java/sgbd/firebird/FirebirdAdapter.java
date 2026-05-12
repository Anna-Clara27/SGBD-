/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sgbd.firebird;


/**
 *
 * @author Anna
 */
import interfaces.BancoDados;

public class FirebirdAdapter implements BancoDados  {
    
    private Firebird firebird;
     
    public FirebirdAdapter() {
        firebird = new Firebird();
    }

    @Override
    public void conectar() {
        firebird.iniciarFirebird();
    }

    @Override
    public void executarQuery(String sql) {
        firebird.executarFirebird(sql);
    }
}
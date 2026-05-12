/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sgbd.mysql;

/**
 *
 * @author Anna
 */
import interfaces.BancoDados;

public class MySQLAdapter implements BancoDados{
    
    private MySQL mysql;

    public MySQLAdapter() {
        mysql = new MySQL();
    }

    @Override
    public void conectar() {
        mysql.conectarMySQL();
    }

    @Override
    public void executarQuery(String sql) {
        mysql.executarMySQL(sql);
    }
}
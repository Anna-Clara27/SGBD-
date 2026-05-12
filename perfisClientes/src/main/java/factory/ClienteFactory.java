/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

/**
 *
 * @author Anna
 */
import interfaces.BancoDados;
import sgbd.firebird.FirebirdAdapter;
import sgbd.mysql.MySQLAdapter;
import sgbd.paradox.ParadoxAdapter;

public class ClienteFactory {
    
     public static BancoDados getBanco(String perfil) {

        if (perfil.equalsIgnoreCase("gratuito")) {
            return new ParadoxAdapter();

        } else if (perfil.equalsIgnoreCase("basico")) {
            return new FirebirdAdapter();

        } else if (perfil.equalsIgnoreCase("ultimate")) {
            return new MySQLAdapter();
        }

        return null;
    }
}
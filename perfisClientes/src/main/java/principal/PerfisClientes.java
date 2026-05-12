/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package principal;

/**
 *
 * @author Anna
 */
import factory.ClienteFactory;
import interfaces.BancoDados;
import java.util.Scanner;

public class PerfisClientes {

    public static void main(String[] args) {
     
        Scanner sc = new Scanner(System.in);
        
        System.out.println("===== SISTEMA =====");
        System.out.println("1 - Gratuito");
        System.out.println("2 - Basico");
        System.out.println("3 - Ultimate");

        System.out.print("Escolha o perfil: ");

        int op = sc.nextInt();

        String perfil = "";

        switch(op) {

            case 1:
                perfil = "gratuito";
                break;

            case 2:
                perfil = "basico";
                break;

            case 3:
                perfil = "ultimate";
                break;

            default:
                System.out.println("Perfil invalido");
                sc.close();
                return;
        }

        BancoDados banco = ClienteFactory.getBanco(perfil);

        banco.conectar();

        banco.executarQuery("SELECT * FROM usuarios");

        sc.close();
    }
}
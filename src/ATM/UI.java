package ATM;

import java.util.Scanner;

final public class UI {
    final static Scanner INPUT = new Scanner(System.in);

    final static String limitTND = "-------------------------------------------------------";

    private UI() {
    }

    public static String mainMenu(){
        System.out.println("1. Consultar saldo.");
        System.out.println("2. Hacer un retiro.");
        System.out.println("3. Hacer un depósito.");
        System.out.println("4. Salir.");
        System.out.println(limitTND);

        return INPUT.nextLine();
    }

    public static String[] askForAccountInfo(){

            System.out.println(limitTND);
            System.out.println("Ingresa el numero de la cuenta");
            String accountNumber = INPUT.nextLine();
            System.out.println("Ingresa la contrasenia");
            String accountPassword = INPUT.nextLine();
            System.out.println(limitTND);

            return (new String[]{accountNumber, accountPassword});
    }

}

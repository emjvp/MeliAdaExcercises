package ATM;

import ATM.Exceptions.SaldoInsuficienteException;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import static ATM.Constants.DB_PATH;
import static ATM.UI.mainMenu;
import static ATM.Validations.login;

public class Main {


    static void main(String[] args) {
        System.out.println("                       ATM                       ");
        int loginAttempts = 0;
        String accountNumber = "";

        do {
            accountNumber = login();
            if (accountNumber.isEmpty()) {
                loginAttempts++;
                System.out.printf("%d/3 intentos vuelve a intentar si no entras el sistema se bloqueara, \n\n", loginAttempts);
            }

        } while (loginAttempts < 3 && accountNumber.isEmpty());

        if (!accountNumber.isEmpty()) {
            String selectedOption = "";
            do{

                try {
                    selectedOption = mainMenu();
                    switch (selectedOption) {
                        case "1":

                            String amount = searchAccountBalance(accountNumber);
                            System.out.printf("La cantidad en la cuenta %s es: %s", accountNumber, amount);
                            break;
                        default:
                            System.out.println("La opción seleccionada no es válida");

                    }
                        }catch(SaldoInsuficienteException e) {
                            System.out.println(e.getMessage());
                        }

                catch (IOException e) {
                    throw new RuntimeException(e);
                }

            } while(!selectedOption.equals("4"));

        }

    }


    private static String searchAccountBalance(String accountId) throws IOException {


        try {
            List<String> lines = Files.readAllLines(DB_PATH);

            for (String line : lines) {

                if(line.split(",")[0].equals(accountId)) {
                    return line.split(",")[1];
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo de base de datos: " + e.getMessage());
        }

        return "";
    }


}


package ATM;

import ATM.Exceptions.SaldoInsuficienteException;
import ATM.Exceptions.ValoresPositivosException;

import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

import static ATM.Constants.DB_PATH;
import static ATM.Constants.INPUT;
import static ATM.UI.mainMenu;
import static ATM.Validations.login;

public class Main {


    static void main(String[] args) {
        System.out.println("                       ATM                       ");
        int loginAttempts = 0;
        String accountNumber;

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
                    double amount = 0.0;
                    String[][] txtData;
                    List<String> lines;
                    switch (selectedOption) {
                        case "1":

                            double balance = searchAccountBalance(accountNumber);
                            System.out.printf("La cantidad en la cuenta %s es: %.2f \n\n", accountNumber, balance);
                            break;
                            case "2":
                                amount = searchAccountBalance(accountNumber);
                                System.out.println("Ingrese la cantidad a retirar");
                                double quantityToSubstract = INPUT.nextDouble();
                                INPUT.nextLine();
                                if(quantityToSubstract < 0) {
                                    throw new ValoresPositivosException("Sólo se permite sacar valores positivos");
                                }
                                if (quantityToSubstract > amount) {
                                    throw new SaldoInsuficienteException("Saldo insuficiente para hacer esta transacción");
                                }
                                amount -= quantityToSubstract;
                                txtData = Files.readAllLines(DB_PATH)
                                        .stream()
                                        .map(line -> line.split(","))
                                        .toArray(String[][]::new);

                                for (String[] line : txtData) {
                                    if(line[0].equals(accountNumber))
                                    {
                                        line[2] = String.valueOf(amount);
                                    }
                                }

                                lines = Arrays.stream(txtData)
                                        .map(row -> String.join(",", row))
                                        .toList();

                                Files.write(DB_PATH, lines);

                                System.out.printf("Usted ha retirado: %.2f y quedan: %.2f\n", quantityToSubstract, amount);

                                break;
                                case "3":

                                    amount = searchAccountBalance(accountNumber);
                                    System.out.println("Ingrese la cantidad a depositar");
                                    double quantityToAdd = INPUT.nextDouble();
                                    INPUT.nextLine();
                                    if(quantityToAdd < 0) {
                                        throw new ValoresPositivosException("Sólo se permite agregar valores positivos");
                                    }

                                    amount += quantityToAdd;
                                    txtData =  Files.readAllLines(DB_PATH)
                                            .stream()
                                            .map(line -> line.split(","))
                                            .toArray(String[][]::new);

                                    for (String[] line : txtData) {
                                        if(line[0].equals(accountNumber))
                                        {
                                            line[2] = String.valueOf(amount);
                                        }
                                    }

                                    lines = Arrays.stream(txtData)
                                            .map(row -> String.join(",", row))
                                            .toList();

                                    Files.write(DB_PATH, lines);

                                    System.out.printf("Usted ha agregado: %.2f a la cuenta, el saldo total es: %.2f\n", quantityToAdd, amount);

                                    break;
                                    case "4":
                                        System.out.println("Saliendo del programa");
                                        break;
                        default:
                            System.out.println("La opción seleccionada no es válida");

                    }
                        }catch(SaldoInsuficienteException | ValoresPositivosException e) {
                            System.out.println(e.getMessage());
                        } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            } while(!selectedOption.equals("4"));

        }

    }


    private static double searchAccountBalance(String accountId) throws IOException {

        try {
            List<String> lines = Files.readAllLines(DB_PATH);

            for (String line : lines) {

                if(line.split(",")[0].equals(accountId)) {
                   return Double.parseDouble(line.split(",")[2]);
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo de base de datos: " + e.getMessage());
        }

        return 0.0;
    }


}
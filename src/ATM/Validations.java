package ATM;

import ATM.Exceptions.CuentaOClaveInvalidaException;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import static ATM.Constants.DB_PATH;
import static ATM.UI.askForAccountInfo;

final public class Validations {

    private Validations() {}

    public static String login(){

        try {

            final String[] accountInfo = askForAccountInfo();
            List<String> lines = Files.readAllLines(DB_PATH);

            final String accountId = accountInfo[0];
            final String password = accountInfo[1];

            for (String line : lines) {

                if(line.split(",")[0].equals(accountId) && line.split(",")[1].equals(password)) {
                    return accountId;
                }
            }

            throw new CuentaOClaveInvalidaException("La cuenta ingresada o la clave no son correctos");

        } catch (CuentaOClaveInvalidaException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return "";
    }

    private static boolean validateTransaction(){
        return true;
    }


}

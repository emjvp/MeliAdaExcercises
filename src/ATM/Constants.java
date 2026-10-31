package ATM;

import java.nio.file.Path;
import java.util.Scanner;

final public class Constants {
    private  Constants() {}

    final static Path workingDirectory = Path.of(System.getProperty("user.dir"));

    final public static Path DB_PATH = workingDirectory.resolve(
            Path.of("src", "ATM", "db", "db_accounts.txt")
    );

    final public static Scanner INPUT = new Scanner(System.in);

}

package ATM.Exceptions;

public class CuentaOClaveInvalidaException extends RuntimeException {
    public CuentaOClaveInvalidaException(String message) {
        super(message);
    }
}

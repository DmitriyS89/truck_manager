package exception;

public class TruckException extends Exception {

  public TruckException() {
    super("Ошибка!");
  }
  public TruckException(String message) {
    super(message);
  }
}

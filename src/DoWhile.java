import java.util.Scanner;
import java.util.logging.Logger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class DoWhile {

  public static Logger log =
      Logger.getLogger(DoWhile.class.getName());
  //Main es un metodo de la clase:
  //Void indica que la función llamda Main no retorna nada.

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    String continuar;
    int cantIteraciones = 0;

    //Ejecuta las instrucciones al menos 1 vez antes de evaluar la condicion.
    do{
      cantIteraciones++;
      log.info("Bienvenido desde el logger");
      log.warning("Ojo que esto es una advertencia");
      log.severe("Acá pasó algo grave");

      System.out.println("Bienvenido al Do While");
      log.info("Esta es la interación número: " + cantIteraciones);
      System.out.println("Desea volver a ver el mensaje de bienvenida= (s/n)");
      continuar = sc.next();
    }while(continuar.toLowerCase().equals("s"));


  }
}
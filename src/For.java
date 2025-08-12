import java.util.logging.Logger;

public class For {

  public static Logger log =
      Logger.getLogger(For.class.getName());
  //Main es un metodo de la clase:
  //Void indica que la función llamda Main no retorna nada.

  public static void main(String[] args) {

    //Usamos For cuando sabemos cuantas veces itera
    //Inicialización; condición; incremento

    for (int i = 0; i < 24; ++i){
      log.info("Es la hora: "+ i);

      if (i==12){
        log.info("Es hora del almuerzo: ");
        continue;
      }

      if (i==7){
        log.info("Es hora del té");
      }
    }//Cierra el for

    /*
    int j = 0;
    for (; j <24;){
    log.info("Es la hora: "+ j);
    j++;
    }//Cierra el for
     */

  }
}


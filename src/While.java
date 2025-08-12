import java.util.Scanner;

public class While {

  public static void main(String[] args) {
    //Quiero mostrar un "Bienvenido" y el número de iteración hasta que el user ongrese "No"

    Scanner sc = new Scanner(System.in);
    String continuar = "si";
    int cantIteracion = 0;

    //Sintaxis: While(predicado o condicion){}
    // while (continuar.equals("si") || continuar.equals("SI") || continuar.equals("Si")){
    //equals compara igualdad
    //toLowerCase para convertir a minúscula el String
    //toUpperCase para convertir a mayusculas el String

    while(continuar.toLowerCase().equals("si")){
      cantIteracion++;
      System.out.println("Bienvenido");
      System.out.println("Esta es la iteracion " + cantIteracion);

      System.out.println("Desea ver de nuevo el mensaje (si/no)");
      continuar=sc.next();
    }




  }







}

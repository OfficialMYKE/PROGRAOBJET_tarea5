import java.util.Scanner;

/*
Michael Carrillo
Parte 2 – Intentar acceder a variables privadas sin getters
Escenario: Tienes la clase Personaje con un atributo privado nombrePersonaje.
Quieres imprimirlo desde otra clase. Actividad guiada:
1. ¿Qué pasará si intentas acceder a nombrePersonaje directamente?
2. ¿Cómo resolverías el problema sin cambiar la privacidad del atributo?
 */
public class Personaje {
    private  String nombrePersonaje;

    public Personaje (String nombrePersonaje){
        this.nombrePersonaje = nombrePersonaje;
    }

    public void setNombrePersonaje(String nombrePersonaje) {
        this.nombrePersonaje = nombrePersonaje;
    }

    void impreimir(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre del personaje: ");
        nombrePersonaje = sc.nextLine();
        System.out.println("Personaje: "+nombrePersonaje);
    }

}

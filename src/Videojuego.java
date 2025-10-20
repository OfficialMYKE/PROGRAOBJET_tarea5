import java.util.Scanner;

/*
Michael Carrillo
Parte 1 – Uso correcto de getters y setters
Escenario: Tienes una clase Videojuego con atributos privados: titulo, plataforma y puntuacion. Actividad guiada:
1. Imagina que deseas leer la información de un videojuego desde otra clase.
2. Piensa: ¿cómo podrías obtener esos valores si los atributos son privados?
3. ¿Qué métodos deberías usar para cambiar los valores de manera segura?
 */
public class Videojuego {
    private String titulo;
    private String plataforma;
    private int puntuacion;

    public Videojuego (String titulo, String plataforma, int puntuacion){
        this.titulo=titulo;
        this.plataforma=plataforma;
        this.puntuacion=puntuacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    void Informacio(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el titulo: ");
        titulo = sc.nextLine();
        System.out.println("Ingrese la plataforma: ");
        plataforma = sc.nextLine();
        System.out.println("Ingrese la puntuacion: ");
        puntuacion = sc.nextInt();

        System.out.println("Titulo: "+titulo);
        System.out.println("Plataforma: "+plataforma);
        System.out.println("Puntuacion: "+puntuacion);
    }
}

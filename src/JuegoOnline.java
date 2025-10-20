import java.util.Scanner;
/*
Michael Carrillo
Parte 3 – Valores iniciales y modificación solo mediante setters
Escenario: Considera la clase JuegoOnline con atributo privado nivel inicializado en 1.
Actividad guiada:
1. Si quieres cambiar el nivel, ¿cómo deberías hacerlo?
2. Si intentas modificar el nivel directamente, ¿qué pasará?
3. ¿Cómo puedes controlar que el nivel nunca sea negativo?
 */
public class JuegoOnline {
    private int nivel = 1;

    public JuegoOnline(int nivel){
        setNivel(nivel);
    }

    public void setNivel(int nivel) {
        if (nivel < 1) {
            this.nivel = 1;
        } else {
            this.nivel = nivel;
        }
    }


    public void imprimirJuego() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nivel: ");
        int nuevoNivel = sc.nextInt();
        setNivel(nuevoNivel); // usa el setter para validar
        System.out.println("Nivel: " + nivel);
    }
}
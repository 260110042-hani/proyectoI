/*
 * Problema1.java
 * Proposito: Modulo geometrico-vectorial. Calcula los incrementos en X y en Y
 *            y la magnitud del vector entre dos puntos del plano cartesiano.
 * Entradas:  Coordenadas de P1 (x1,y1) y P2 (x2,y2) en formato "x,y" (numeros reales).
 *            Despues de cada operacion: 1 para repetir, 0 para salir.
 * Salidas:   Incremento en X, incremento en Y y magnitud del vector (2 decimales).
 *            Mensaje de error si deltax = 0, porque la pendiente no esta definida.
 */
import java.util.Scanner;

public class Problema1 {

    public static void main(String[] args) {
        // Objeto Scanner para ingresar datos
        Scanner sc = new Scanner(System.in);
        ModGeomVec(sc);
        sc.close();
    }

    // Metodo del modulo Geometrico-Vectorial
    public static void ModGeomVec(Scanner sc) {
        System.out.println();
        System.out.println("********************************************************************");
        System.out.println("*                   MODULO GEOMETRICO-VECTORIAL                    *");
        System.out.println("********************************************************************");

        // Variable que controla el ciclo
        int var_cont1 = 1;

        // Ciclo para realizar operaciones hasta que el usuario desee salir
        do {
            System.out.println();
            System.out.println("********************************************************************");
            System.out.println("* INGRESE LAS COORDENADAS DEL P1 EN EL FORMATO (X1,Y1):");
            System.out.print("* >> ");

            // Se lee como String para poder usar split y separar por la coma
            String P1 = sc.nextLine();
            String[] str1 = P1.split(",");
            // str1[0] es la primera posicion del arreglo y str1[1] la segunda
            double x1 = Double.parseDouble(str1[0]);
            double y1 = Double.parseDouble(str1[1]);

            System.out.println("* INGRESE LAS COORDENADAS DEL P2 EN EL FORMATO (X2,Y2):");
            System.out.print("* >> ");
            String P2 = sc.nextLine();
            String[] str2 = P2.split(",");
            double x2 = Double.parseDouble(str2[0]);
            double y2 = Double.parseDouble(str2[1]);
            System.out.println("********************************************************************");

            // Calculo de los incrementos en los ejes X y Y
            double deltax = x2 - x1;
            double deltay = y2 - y1;

            // Pendiente: no esta definida cuando deltax = 0 (division entre cero)
            double m;
            if (deltax == 0) {
                System.out.println();
                System.out.println("********************************************************************");
                System.out.println("*                              ERROR!                              *");
                System.out.println("* NO SE PUEDE CALCULAR PENDIENTE, DIVISION ENTRE CERO              *");
                System.out.println("********************************************************************");
                m = 0.0;
            } else {
                m = deltay / deltax;
            }

            // Formula para calcular la distancia (magnitud del vector)
            double distancia = Math.sqrt(Math.pow(deltax, 2) + Math.pow(deltay, 2));

            System.out.println();
            System.out.println("********************************************************************");
            System.out.println("*                            RESULTADOS                            *");
            System.out.println("********************************************************************");
            System.out.println("* COORDENADAS P1:           (" + x1 + " , " + y1 + ")");
            System.out.println("* COORDENADAS P2:           (" + x2 + " , " + y2 + ")");
            // %.2f%n: numero decimal con dos cifras y salto de linea
            System.out.printf("* INCREMENTO EN X:          %.2f%n", deltax);
            System.out.printf("* INCREMENTO EN Y:          %.2f%n", deltay);
            System.out.printf("* MAGNITUD DEL VECTOR:      %.2f UNIDADES%n", distancia);
            System.out.println("********************************************************************");

            System.out.println();
            System.out.println("********************************************************************");
            System.out.println("* DESEA REALIZAR OTRA OPERACION ?");
            System.out.println("* SI : INGRESE 1");
            System.out.println("* NO : INGRESE 0");
            System.out.print("* >> ");

            // Entrada para terminar o continuar el ciclo
            var_cont1 = sc.nextInt();
            sc.nextLine(); // limpia el salto de linea
            System.out.println("********************************************************************");
        } while (var_cont1 != 0);
    }
}
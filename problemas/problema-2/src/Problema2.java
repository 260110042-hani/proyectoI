/*
 * Problema 2: Modulo Logico-Financiero (evaluador de impuestos).
 *
 * Proposito: determinar la tasa de impuesto de un equipo informatico segun
 *            dos proposiciones logicas y calcular el importe total a pagar.
 *            p: el comprador es estudiante acreditado.
 *            q: el equipo pertenece al catalogo educativo.
 * Entradas:  p (1 = Si, 0 = No), q (1 = Si, 0 = No) y el costo del equipo.
 * Salidas:   categoria, tasa de impuesto (0%, 8% o 16%), total de impuesto
 *            e importe total.
 *            p y q verdaderas       -> 0%
 *            solo una verdadera     -> 8%
 *            p y q falsas           -> 16%
 */
import java.util.Scanner;

public class Problema2 {

    public static void main(String[] args) {
        // Crear objeto de la clase Scanner para ingresar datos
        Scanner sc = new Scanner(System.in);

        // Variable que controla el ciclo
        int var_cont2 = 1;

        // Ciclo para realizar operaciones hasta que el usuario desee salir
        do {
            System.out.println();
            System.out.println("*****************************************************************");
            System.out.println("*                                                               *");
            System.out.println("*                    MODULO FINANCIERO-LOGICO                   *");
            System.out.println("*                                                               *");
            System.out.println("*****************************************************************");
            System.out.println("* CONTESTE LAS SIGUIENTES PREGUNTAS                             *");
            System.out.println("*****************************************************************");

            // Entrada condicion 1 (p): solo valores enteros 1 o 0
            System.out.println();
            System.out.println("*****************************************************************");
            System.out.println("* 1.- EL COMPRADOR ES ESTUDIANTE ACREDITADO ?                   *");
            System.out.println("* INGRESE 1 SI SU RESPUESTA ES AFIRMATIVA,                      *");
            System.out.println("* EN CASO CONTRARIO INGRESE 0                                   *");
            System.out.print("* >> ");
            int con1 = sc.nextInt();
            System.out.println("*****************************************************************");

            // Verifica que la condicion 1 sea 0 o 1
            while (con1 > 1 || con1 < 0) {
                System.out.println();
                System.out.println("*****************************************************************");
                System.out.println("*                            ERROR!                             *");
                System.out.println("* INGRESE UN VALOR VALIDO                                       *");
                System.out.print("* >> ");
                con1 = sc.nextInt();
                System.out.println("*****************************************************************");
            }

            // Entrada condicion 2 (q): solo valores enteros 1 o 0
            System.out.println();
            System.out.println("*****************************************************************");
            System.out.println("* 2.- EL EQUIPO PERTENECE AL CATALOGO EDUCATIVO ?               *");
            System.out.println("* INGRESE 1 SI SU RESPUESTA ES AFIRMATIVA,                      *");
            System.out.println("* EN CASO CONTRARIO INGRESE 0                                   *");
            System.out.print("* >> ");
            int con2 = sc.nextInt();
            System.out.println("*****************************************************************");

            // Verifica que la condicion 2 sea 0 o 1
            while (con2 > 1 || con2 < 0) {
                System.out.println();
                System.out.println("*****************************************************************");
                System.out.println("*                            ERROR!                             *");
                System.out.println("* INGRESE UN VALOR VALIDO                                       *");
                System.out.print("* >> ");
                con2 = sc.nextInt();
                System.out.println("*****************************************************************");
            }

            System.out.println();
            System.out.println("*****************************************************************");
            System.out.println("* 3.- CUAL ES EL COSTO DEL EQUIPO ?                             *");
            System.out.print("* >> ");

            // Entrada costo del equipo
            double costo = sc.nextDouble(), impues, precio_final;
            System.out.println("*****************************************************************");

            // Caso exencion total de impuesto (p ^ q)
            if (con1 == 1 && con2 == 1) {
                impues = costo * 0;
                precio_final = impues + costo;
                mostrarResumen("IMP. EXENTO", "0%", costo, impues, precio_final);
            }

            // Caso impuesto reducido: (p ^ ~q) v (~p ^ q)
            if ((con1 == 1 && con2 == 0) || (con1 == 0 && con2 == 1)) {
                impues = costo * 0.08;
                precio_final = impues + costo;
                mostrarResumen("IMP. REDUCIDO", "8%", costo, impues, precio_final);
            }

            // Caso impuesto general: (~p ^ ~q)
            if (con1 == 0 && con2 == 0) {
                impues = costo * 0.16;
                precio_final = impues + costo;
                mostrarResumen("IMP. GENERAL", "16%", costo, impues, precio_final);
            }

            System.out.println();
            System.out.println("*****************************************************************");
            System.out.println("* DESEA REALIZAR OTRA OPERACION ?                               *");
            System.out.println("* SI : INGRESE 1                                                *");
            System.out.println("* NO : INGRESE 0                                                *");
            System.out.print("* >> ");

            // Entrada para terminar o continuar el ciclo
            var_cont2 = sc.nextInt();
            sc.nextLine(); // Limpia salto de linea
            System.out.println("*****************************************************************");
        } while (var_cont2 != 0);

        sc.close();
    }

    // Muestra el resumen de la compra con formato de dos decimales
    public static void mostrarResumen(String categoria, String tasa,
                                    double costo, double impues, double precioFinal) {
        System.out.println();
        System.out.println("*****************************************************************");
        System.out.println("*                       RESUMEN DE LA COMPRA                    *");
        System.out.println("*****************************************************************");
        System.out.printf("* COSTO:             %.2f%n", costo);
        System.out.println("* CATEGORIA:         " + categoria);
        System.out.println("* IMPUESTO:          " + tasa);
        System.out.printf("* TOTAL IMPUESTO:    %.2f%n", impues);
        System.out.printf("* IMPORTE TOTAL:     %.2f%n", precioFinal);
        System.out.println("*****************************************************************");
    }
}
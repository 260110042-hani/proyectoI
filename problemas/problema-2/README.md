# Problema 2: Evaluador de impuestos (módulo lógico-financiero)

## Enunciado y propósito

Una tienda o institución vende equipos informáticos con precios diferenciados para el sector educativo. Este programa determina qué tasa de impuesto corresponde a una compra a partir de dos proposiciones lógicas, y calcula el impuesto y el importe total a pagar.

- **p:** el comprador es estudiante acreditado.
- **q:** el equipo pertenece al catálogo educativo.

| p | q | Tasa de impuesto |
| --- | --- | --- |
| 1 | 1 | 0 % (exento) |
| 1 | 0 | 8 % (reducido) |
| 0 | 1 | 8 % (reducido) |
| 0 | 0 | 16 % (general) |

## Entradas y salidas

**Entradas**

| Dato | Tipo | Valores válidos |
| --- | --- | --- |
| p (acreditado) | `int` | 1 (sí) o 0 (no) |
| q (catálogo educativo) | `int` | 1 (sí) o 0 (no) |
| costo del equipo | `double` | número decimal positivo |
| otra operación | `int` | 1 (sí) o 0 (no) |

Si p o q son distintos de 0 y 1, el programa muestra un error y vuelve a pedir el dato.

**Salidas:** costo, categoría, tasa de impuesto, total de impuesto e importe total, con dos decimales.

## Procedimiento de solución

1. Leer p y validar que sea 0 o 1.
2. Leer q y validar que sea 0 o 1.
3. Leer el costo del equipo.
4. Evaluar las condiciones:
   - Si p y q son verdaderas, la tasa es 0 %.
   - Si solo una de las dos es verdadera, la tasa es 8 %.
   - Si ambas son falsas, la tasa es 16 %.
5. Calcular `impuesto = costo × tasa` e `importe total = costo + impuesto`.
6. Mostrar el resumen de la compra.
7. Preguntar si se desea realizar otra operación y repetir o terminar.

```text
INICIO
  repetir
    leer p; mientras p < 0 o p > 1: mostrar error y leer p
    leer q; mientras q < 0 o q > 1: mostrar error y leer q
    leer costo
    si p = 1 y q = 1 entonces tasa = 0
    si (p = 1 y q = 0) o (p = 0 y q = 1) entonces tasa = 0.08
    si p = 0 y q = 0 entonces tasa = 0.16
    impuesto = costo * tasa
    total = costo + impuesto
    mostrar resumen
    leer otra
  hasta que otra = 0
FIN
```

## Partes principales del programa

- **Comentario inicial:** indica propósito, entradas y salidas.
- **`main`:** contiene el ciclo `do-while` que repite la operación, la lectura de datos con `Scanner`, la validación con `while` y las decisiones con `if`.
- **`mostrarResumen`:** método que imprime el resumen con formato de dos decimales (`%.2f`).

## Cómo compilar y ejecutar

Se necesita el JDK de Java instalado. Desde la raíz del repositorio:

```bash
cd problemas/problema-2/src
javac Problema2.java
java Problema2
```

Responde cada pregunta escribiendo el número y presionando Enter.

## Ejemplo explicado

Entradas: p = `0`, q = `1`, costo = `10000`.

- Solo una condición es verdadera (el equipo es del catálogo, pero el comprador no está acreditado), por lo que la tasa es **8 %**.
- Impuesto: 10000 × 0.08 = **800.00**.
- Importe total: 10000 + 800 = **10800.00**.

Salida:

```text
COSTO:             10000.00
CATEGORIA:         IMP. REDUCIDO
IMPUESTO:          8%
TOTAL IMPUESTO:    800.00
IMPORTE TOTAL:     10800.00
```

## Pruebas

Consulta los diez casos manuales en [casos-prueba.md](pruebas/casos-prueba.md).
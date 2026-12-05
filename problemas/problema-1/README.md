# Problema 1: Módulo geométrico-vectorial

## Enunciado y propósito
Dados dos puntos P1(x1, y1) y P2(x2, y2) del plano cartesiano, el programa calcula los incrementos en X y en Y y la magnitud del vector que va de P1 a P2. Automatiza un cálculo que a mano es repetitivo y propenso a errores, sobre todo con decimales y números negativos.

## Entradas y salidas
**Entradas**
- Coordenadas de P1 y de P2 en formato `x,y` (por ejemplo `3,-5`). Los valores son números reales (`double`), positivos, negativos o decimales.
- Después de cada operación, un entero: `1` para repetir o `0` para salir.

**Salidas**
- Incremento en X (Δx) y en Y (Δy), con dos decimales.
- Magnitud del vector, con dos decimales.
- Si Δx = 0, un mensaje de error indicando que la pendiente no se puede calcular por división entre cero.

## Procedimiento de solución
1. Leer P1 y P2 como texto y separarlos por la coma (`split`).
2. Convertir cada parte a número (`Double.parseDouble`).
3. Calcular los incrementos: Δx = x2 − x1 y Δy = y2 − y1.
4. Si Δx = 0, mostrar el mensaje de error; en caso contrario calcular la pendiente m = Δy / Δx.
5. Calcular la magnitud: d = √(Δx² + Δy²).
6. Mostrar los resultados y preguntar si se desea otra operación.

## Partes principales del programa
- `main`: crea el `Scanner` y llama al módulo.
- `ModGeomVec(Scanner sc)`: contiene un ciclo `do-while` que pide los puntos, hace los cálculos y muestra los resultados hasta que el usuario ingresa `0`.
- El condicional `if (deltax == 0)` evita la división entre cero.
- La pendiente se calcula dentro del programa, pero no se muestra en pantalla.

## Cómo compilar y ejecutar
Desde la carpeta `problemas/problema-1/src`:

```
javac -d ~/salida-java Problema1.java
java -cp ~/salida-java Problema1
```

Los archivos `.class` se guardan fuera del repositorio. Se requiere tener instalado el JDK.

## Ejemplo
Entradas: P1 = `0,0`, P2 = `3,4`

Cálculo: Δx = 3 − 0 = 3; Δy = 4 − 0 = 4; d = √(3² + 4²) = √25 = 5

Salida del programa:
```
INCREMENTO EN X:          3.00
INCREMENTO EN Y:          4.00
MAGNITUD DEL VECTOR:      5.00 UNIDADES
```

## Pruebas
Los diez casos de prueba manuales están en [pruebas/casos-prueba.md](pruebas/casos-prueba.md).
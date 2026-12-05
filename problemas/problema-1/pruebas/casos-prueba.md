# Casos de prueba: Problema 1 (módulo geométrico-vectorial)

Para cada caso se calculó primero a mano el resultado esperado y después se ejecutó el programa `Problema1.java`. Se comparan dos decimales, porque el programa muestra los resultados con formato `%.2f`.

| Caso | Entradas (P1 y P2) | Cálculo manual | Esperado | Obtenido | Coincide |
| --- | --- | --- | --- | --- | --- |
| 1 | (0, 0) y (3, 4) | Δx = 3 − 0 = 3; Δy = 4 − 0 = 4; d = √(9 + 16) = √25 | Δx = 3.00; Δy = 4.00; d = 5.00 | Δx = 3.00; Δy = 4.00; d = 5.00 | Sí |
| 2 | (9.99, 6.867) y (25.26, 132) | Δx = 15.27; Δy = 132 − 6.867 = 125.133; d = √(233.17 + 15658.27) = √15891.44 | Δx = 15.27; Δy = 125.13; d = 126.06 | Δx = 15.27; Δy = 125.13; d = 126.06 | Sí |
| 3 | (6, 7) y (25.25, 78) | Δx = 19.25; Δy = 71; d = √(370.5625 + 5041) = √5411.5625 | Δx = 19.25; Δy = 71.00; d = 73.56 | Δx = 19.25; Δy = 71.00; d = 73.56 | Sí |
| 4 | (9, 8) y (3, −5) | Δx = 3 − 9 = −6; Δy = −5 − 8 = −13; d = √(36 + 169) = √205 | Δx = −6.00; Δy = −13.00; d = 14.32 | Δx = −6.00; Δy = −13.00; d = 14.32 | Sí |
| 5 | (87, 99) y (10000, 15867) | Δx = 9913; Δy = 15768; d = √(98 267 569 + 248 629 824) = √346 897 393 | Δx = 9913.00; Δy = 15768.00; d = 18625.18 | Δx = 9913.00; Δy = 15768.00; d = 18625.18 | Sí |
| 6 | (10, 20) y (20, 26) | Δx = 10; Δy = 6; d = √(100 + 36) = √136 | Δx = 10.00; Δy = 6.00; d = 11.66 | Δx = 10.00; Δy = 6.00; d = 11.66 | Sí |
| 7 | (5, 6) y (15, 25) | Δx = 10; Δy = 19; d = √(100 + 361) = √461 | Δx = 10.00; Δy = 19.00; d = 21.47 | Δx = 10.00; Δy = 19.00; d = 21.47 | Sí |
| 8 | (30000, 654321.654321) y (654321.654321, 30000) | Δx = 624321.654321; Δy = −624321.654321; d = 624321.654321 × √2 | Δx = 624321.65; Δy = −624321.65; d = 882924.15 | Δx = 624321.65; Δy = −624321.65; d = 882924.15 | Sí |
| 9 | (7, 35) y (13, 24) | Δx = 6; Δy = −11; d = √(36 + 121) = √157 | Δx = 6.00; Δy = −11.00; d = 12.53 | Δx = 6.00; Δy = −11.00; d = 12.53 | Sí |
| 10 | (67, 13) y (43, 40) | Δx = −24; Δy = 27; d = √(576 + 729) = √1305 | Δx = −24.00; Δy = 27.00; d = 36.12 | Δx = −24.00; Δy = 27.00; d = 36.12 | Sí |

## Registro de correcciones
Ningún caso falló: en los diez, el resultado obtenido coincidió con el cálculo manual, por lo que no fue necesario modificar el programa.

## Observaciones
- Los casos incluyen valores habituales, decimales, coordenadas negativas, números grandes y un caso de coordenadas intercambiadas (caso 8).
- El caso Δx = 0 (por ejemplo, P1 = (4, 2) y P2 = (4, 9)) hace que el programa muestre el mensaje de error de la pendiente, pero igual entrega los incrementos y la magnitud.
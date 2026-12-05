# Casos de prueba: Problema 2 (evaluador de impuestos)

Para cada caso se calculó primero a mano el resultado esperado y después se ejecutó `Problema2` para registrar el resultado obtenido.

| ID | p | q | Costo | Cálculo a mano | Esperado | Obtenido | ¿Coincide? |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 01 | 0 | 0 | 4000 | 4000 × 0.16 = 640 | 16 %, impuesto 640.00, importe 4640.00 | 16 %, impuesto 640.00, importe 4640.00 | Sí |
| 02 | 0 | 1 | 10000 | 10000 × 0.08 = 800 | 8 %, impuesto 800.00, importe 10800.00 | 8 %, impuesto 800.00, importe 10800.00 | Sí |
| 03 | 1 | 0 | 10800 | 10800 × 0.08 = 864 | 8 %, impuesto 864.00, importe 11664.00 | 8 %, impuesto 864.00, importe 11664.00 | Sí |
| 04 | 1 | 1 | 500 | 500 × 0 = 0 | 0 %, impuesto 0.00, importe 500.00 | 0 %, impuesto 0.00, importe 500.00 | Sí |
| 05 | 1 | 0 | 15867 | 15867 × 0.08 = 1269.36 | 8 %, impuesto 1269.36, importe 17136.36 | 8 %, impuesto 1269.36, importe 17136.36 | Sí |
| 06 | 0 | 1 | 121212.121212 | 121212.121212 × 0.08 = 9696.97 | 8 %, impuesto 9696.97, importe 130909.09 | 8 %, impuesto 9696.97, importe 130909.09 | Sí |
| 07 | 0 | 0 | 1234567898765.67 | 1234567898765.67 × 0.16 = 197530863802.51 | 16 %, impuesto 197530863802.51, importe 1432098762568.18 | 16 %, impuesto 197530863802.51, importe 1432098762568.18 | Sí |
| 08 | 2 (inválido), luego 1 | 1 | 30000 | p = 2 no es 0 ni 1, se vuelve a pedir; luego 30000 × 0 = 0 | Mensaje de error y nueva petición; luego 0 %, impuesto 0.00, importe 30000.00 | Mostró el mensaje de error y volvió a pedir p; luego 0 %, impuesto 0.00, importe 30000.00 | Sí |
| 09 | 1 | 0 | 24999 | 24999 × 0.08 = 1999.92 | 8 %, impuesto 1999.92, importe 26998.92 | 8 %, impuesto 1999.92, importe 26998.92 | Sí |
| 10 | 0 | 0 | 134340 | 134340 × 0.16 = 21494.40 | 16 %, impuesto 21494.40, importe 155834.40 | 16 %, impuesto 21494.40, importe 155834.40 | Sí |

## Registro de correcciones

Todos los casos coincidieron con el resultado esperado; no fue necesario corregir el programa.
# Colaboradores

Ejercicio de POO en Java (Bootcamp) que calcula y muestra la nómina de pago mensual de distintos tipos de colaboradores y proveedores, usando herencia, clases abstractas e interfaces.

## Estructura

- `IRemunerable.java` — interfaz con el contrato común: `calcularRemuneracion()` y `getNombre()`.
- `Colaborador.java` — clase abstracta base (`id`, `nombre`). Implementa `IRemunerable` y delega `calcularRemuneracion()` al método abstracto `calcularSueldo()`.
- `ColaboradorContratado.java` — colaborador con sueldo base y días trabajados en el mes; si trabajó menos de 30 días, el sueldo se calcula proporcionalmente.
- `ColaboradorAHonorarios.java` — colaborador que boletea por hora (`valorHora * horasTrabajadasMes`).
- `Proveedor.java` — no es un `Colaborador`, pero también implementa `IRemunerable`; su remuneración es el valor de su factura.
- `AppPagoRemuneraciones.java` — punto de entrada. Arma una lista de `IRemunerable` y muestra un menú por consola.

## Cómo compilar y ejecutar

Desde la carpeta `src`:

```bash
javac *.java -d out
java -cp out AppPagoRemuneraciones
```

## Uso

Al ejecutar se muestra un menú:

```
::Menú::
1: Lista nómina de pago.
0: Salir.
```

- `1` imprime el nombre y la remuneración (formateada como moneda CLP) de cada colaborador/proveedor en la lista.
- `0` termina el programa.

Los montos se formatean con `NumberFormat.getCurrencyInstance(Locale.of("es", "CL"))`.

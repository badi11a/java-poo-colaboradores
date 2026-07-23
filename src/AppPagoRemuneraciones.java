import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class AppPagoRemuneraciones {
    public static void main(String[] args) throws Exception {
        NumberFormat formateador =  NumberFormat.getCurrencyInstance(Locale.of("es", "CL"));
        int opcion = 0;
        List<IRemunerable> listaAPagar = new ArrayList<>();

        IRemunerable contratado = new ColaboradorContratado(1, "Juan Martinez", 23, 500000);
        IRemunerable contratado2 = new ColaboradorContratado(3, "Marcela Díaz", 30, 650000);
        IRemunerable conBoleta = new ColaboradorAHonorarios(2, "Marcelo Espinoza", 5420, 20);
        IRemunerable proveedor = new Proveedor("Oxxo", 50010, 135000);

        listaAPagar.add(contratado);
        listaAPagar.add(contratado2);
        listaAPagar.add(conBoleta);
        listaAPagar.add(proveedor);

        try (Scanner scanner = new Scanner(System.in)) {
            do {
                System.out.println("::Menú::");
                System.out.println("1: Lista nómina de pago.");
                System.out.println("0: Salir.");

                if (!scanner.hasNextInt()) {
                    System.out.println("Opción inválida, ingrese un número.");
                    scanner.next();
                    continue;
                }
                opcion = scanner.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.println("Nómina de pago mensual.");
                        for (IRemunerable unRemunerable : listaAPagar) {
                            System.out.println("Remuneración de " + unRemunerable.getNombre() + " "
                            + formateador.format(unRemunerable.calcularRemuneracion()));
                        }
                        break;
                    case 0:
                        System.out.println("El programa ha terminado.");
                        break;
                    default:
                        System.out.println("Opción no reconocida.");
                }
            } while (opcion != 0);
        }
    }
}

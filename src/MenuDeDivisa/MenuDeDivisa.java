package MenuDeDivisa;

import ApiConexion.ApiConexion;
import Resultado.Resultado;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuDeDivisa {
    private ApiConexion conexionAPI;
    private Scanner scanner;

    public MenuDeDivisa(ApiConexion conexionAPI) {
        this.conexionAPI = conexionAPI;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion = 0;
        mostrarBienvenida();

        while (opcion != 13) {
            mostrarOpciones();
            opcion = leerOpcion();
            procesarOpcion(opcion);
        }

        mostrarDespedida();
        scanner.close();
    }

    private void mostrarBienvenida() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║                                                    ║");
        System.out.println("║           💱 Conversor de Divisas - Bienvenido    ║");
        System.out.println("║                                                    ║");
        System.out.println("║         Conversor de Monedas en Tiempo Real        ║");
        System.out.println("║                                                    ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
    }

    private void mostrarOpciones() {
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("               MENÚ DE CONVERSIONES 💱");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println();
        System.out.println("  1)  💵 Dólar (USD)          →  Sol Peruano (PEN)");
        System.out.println("  2)  🇵🇪 Sol Peruano (PEN)    →  Dólar (USD)");
        System.out.println();
        System.out.println("  3)  💵 Dólar (USD)          →  Boliviano (BOB)");
        System.out.println("  4)  🇧🇴 Boliviano (BOB)      →  Dólar (USD)");
        System.out.println();
        System.out.println("  5)  💵 Dólar (USD)          →  Peso Colombiano (COP)");
        System.out.println("  6)  🇨🇴 Peso Colombiano (COP) →  Dólar (USD)");
        System.out.println();
        System.out.println("  7)  💵 Dólar (USD)          →  Real Brasileño (BRL)");
        System.out.println("  8)  🇧🇷 Real Brasileño (BRL) →  Dólar (USD)");
        System.out.println();
        System.out.println("  9)  💵 Dólar (USD)          →  Euro (EUR)");
        System.out.println("  10) 🇪🇺 Euro (EUR)           →  Dólar (USD)");
        System.out.println();
        System.out.println("  11) 🇵🇪 Sol Peruano (PEN)    →  Euro (EUR)");
        System.out.println("  12) 🇪🇺 Euro (EUR)           →  Sol Peruano (PEN)");
        System.out.println();
        System.out.println("  13) 🚪 Salir del programa");
        System.out.println();
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.print("👉 Selecciona una opción (1-13): ");
    }

    private void mostrarDespedida() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║                                                    ║");
        System.out.println("║      💱 Gracias por usar el Conversor de Divisas  ║");
        System.out.println("║                                                    ║");
        System.out.println("║              ¡Hasta pronto! 👋                     ║");
        System.out.println("║                                                    ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");
    }

    private int leerOpcion() {
        try {
            int opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion < 1 || opcion > 13) {
                System.out.println("\n⚠️  Opción inválida. Por favor elige entre 1 y 13.");
                return 0;
            }
            return opcion;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.out.println("\n⚠️  Error: Debes ingresar un número (1-13).");
            return 0;
        }
    }

    private double leerCantidad(String nombreMoneda) {
        System.out.print("\n💰 Ingresa la cantidad de " + nombreMoneda + ": ");
        try {
            double cantidad = scanner.nextDouble();
            scanner.nextLine();

            if (cantidad <= 0) {
                System.out.println("⚠️  La cantidad debe ser mayor a cero.");
                return -1;
            }
            return cantidad;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.out.println("⚠️  Error: Debes ingresar un número válido.");
            return -1;
        }
    }

    private void procesarOpcion(int opcion) {
        if (opcion == 13 || opcion == 0) {
            return;
        }

        String codigoOrigen = "";
        String codigoDestino = "";
        String nombreOrigen = "";
        String nombreDestino = "";
        String simboloOrigen = "";
        String simboloDestino = "";

        switch (opcion) {
            case 1:
                codigoOrigen = "USD"; codigoDestino = "PEN";
                nombreOrigen = "Dólares"; nombreDestino = "Soles Peruanos";
                simboloOrigen = "$"; simboloDestino = "S/";
                break;
            case 2:
                codigoOrigen = "PEN"; codigoDestino = "USD";
                nombreOrigen = "Soles Peruanos"; nombreDestino = "Dólares";
                simboloOrigen = "S/"; simboloDestino = "$";
                break;
            case 3:
                codigoOrigen = "USD"; codigoDestino = "BOB";
                nombreOrigen = "Dólares"; nombreDestino = "Bolivianos";
                simboloOrigen = "$"; simboloDestino = "Bs";
                break;
            case 4:
                codigoOrigen = "BOB"; codigoDestino = "USD";
                nombreOrigen = "Bolivianos"; nombreDestino = "Dólares";
                simboloOrigen = "Bs"; simboloDestino = "$";
                break;
            case 5:
                codigoOrigen = "USD"; codigoDestino = "COP";
                nombreOrigen = "Dólares"; nombreDestino = "Pesos Colombianos";
                simboloOrigen = "$"; simboloDestino = "$";
                break;
            case 6:
                codigoOrigen = "COP"; codigoDestino = "USD";
                nombreOrigen = "Pesos Colombianos"; nombreDestino = "Dólares";
                simboloOrigen = "$"; simboloDestino = "$";
                break;
            case 7:
                codigoOrigen = "USD"; codigoDestino = "BRL";
                nombreOrigen = "Dólares"; nombreDestino = "Reales Brasileños";
                simboloOrigen = "$"; simboloDestino = "R$";
                break;
            case 8:
                codigoOrigen = "BRL"; codigoDestino = "USD";
                nombreOrigen = "Reales Brasileños"; nombreDestino = "Dólares";
                simboloOrigen = "R$"; simboloDestino = "$";
                break;
            case 9:
                codigoOrigen = "USD"; codigoDestino = "EUR";
                nombreOrigen = "Dólares"; nombreDestino = "Euros";
                simboloOrigen = "$"; simboloDestino = "€";
                break;
            case 10:
                codigoOrigen = "EUR"; codigoDestino = "USD";
                nombreOrigen = "Euros"; nombreDestino = "Dólares";
                simboloOrigen = "€"; simboloDestino = "$";
                break;
            case 11:
                codigoOrigen = "PEN"; codigoDestino = "EUR";
                nombreOrigen = "Soles Peruanos"; nombreDestino = "Euros";
                simboloOrigen = "S/"; simboloDestino = "€";
                break;
            case 12:
                codigoOrigen = "EUR"; codigoDestino = "PEN";
                nombreOrigen = "Euros"; nombreDestino = "Soles Peruanos";
                simboloOrigen = "€"; simboloDestino = "S/";
                break;
        }

        realizarConversion(codigoOrigen, codigoDestino, nombreOrigen,
                nombreDestino, simboloOrigen, simboloDestino);
    }

    private void realizarConversion(String codigoOrigen, String codigoDestino,
                                    String nombreOrigen, String nombreDestino,
                                    String simboloOrigen, String simboloDestino) {

        System.out.println("\n┌────────────────────────────────────────────────────┐");
        System.out.println("│  💱 Conversión: " + codigoOrigen + " → " + codigoDestino);
        System.out.println("└────────────────────────────────────────────────────┘");

        double cantidad = leerCantidad(nombreOrigen);

        if (cantidad == -1) {
            System.out.println("❌ Conversión cancelada. Volviendo al menú...");
            return;
        }

        System.out.println("\n⏳ Consultando tasas de cambio en tiempo real...");

        Resultado resultado = conexionAPI.convertirMoneda(
                codigoOrigen,
                codigoDestino,
                cantidad
        );

        if (resultado != null && resultado.getResult().equals("success")) {
            mostrarResultado(resultado, cantidad, nombreOrigen, nombreDestino,
                    simboloOrigen, simboloDestino, codigoOrigen, codigoDestino);
        } else {
            System.out.println("\n❌ No se pudo completar la conversión.");
            System.out.println("   Por favor verifica tu conexión e intenta nuevamente.");
        }
    }

    private void mostrarResultado(Resultado resultado, double cantidad,
                                  String nombreOrigen, String nombreDestino,
                                  String simboloOrigen, String simboloDestino,
                                  String codigoOrigen, String codigoDestino) {

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║          💱 RESULTADO DE CONVERSIÓN                ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println();

        System.out.printf("  📤 Cantidad original:                              \n");
        System.out.printf("     %s %.2f %s (%s)\n",
                simboloOrigen, cantidad, nombreOrigen, codigoOrigen);
        System.out.println();

        System.out.println("              ⬇️  Convertido a  ⬇️");
        System.out.println();

        System.out.printf("  📥 Cantidad convertida:                            \n");
        System.out.printf("     %s %.2f %s (%s)\n",
                simboloDestino, resultado.getConversionResult(), nombreDestino, codigoDestino);
        System.out.println();

        System.out.println("  ─────────────────────────────────────────────────");
        System.out.println();

        System.out.printf("  📊 Tasa de cambio aplicada:                       \n");
        System.out.printf("     1 %s = %.4f %s\n",
                codigoOrigen, resultado.getConversionRate(), codigoDestino);
        System.out.println();

        System.out.println("════════════════════════════════════════════════════");
        System.out.println();
    }
}
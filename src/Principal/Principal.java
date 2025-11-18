package Principal;

import ApiConexion.ApiConexion;
import MenuDeDivisa.MenuDeDivisa;

public class Principal {
    private static final String API_KEY = "41c76ae1b0a5d42f55ebcc1c";

    public static void main(String[] args) {
        mostrarBannerInicio();

        System.out.println("🔧 Inicializando servicio de API...");
        ApiConexion conexionAPI = new ApiConexion(API_KEY);
        System.out.println("✅ Servicio inicializado correctamente");

        if (!conexionAPI.verificarConexion()) {
            mostrarErrorConexion();
            return;
        }

        MenuDeDivisa menu = new MenuDeDivisa(conexionAPI);
        menu.iniciar();
    }

    private static void mostrarBannerInicio() {
        System.out.println("\n\n");
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                            ║");
        System.out.println("║                  💱 Conversor de Divisas v1.0              ║");
        System.out.println("║                                                            ║");
        System.out.println("║            Conversor de Monedas en Tiempo Real             ║");
        System.out.println("║                                                            ║");
        System.out.println("║  Monedas soportadas:                                       ║");
        System.out.println("║  • USD - Dólar estadounidense                              ║");
        System.out.println("║  • PEN - Sol peruano                                       ║");
        System.out.println("║  • BOB - Boliviano                                         ║");
        System.out.println("║  • COP - Peso colombiano                                   ║");
        System.out.println("║  • BRL - Real brasileño                                    ║");
        System.out.println("║  • EUR - Euro                                              ║");
        System.out.println("║                                                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    private static void mostrarErrorConexion() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                            ║");
        System.out.println("║          ❌ ERROR: NO SE PUDO CONECTAR CON LA API          ║");
        System.out.println("║                                                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("⚠️  Posibles causas y soluciones:");
        System.out.println();
        System.out.println("1️⃣  SIN CONEXIÓN A INTERNET");
        System.out.println("   → Verifica que tu computadora esté conectada a Internet");
        System.out.println();
        System.out.println("2️⃣  API KEY INVÁLIDA");
        System.out.println("   → Verifica que la API Key sea correcta");
        System.out.println("   → API Key actual: " + API_KEY);
        System.out.println("   → Obtén una nueva en: https://www.exchangerate-api.com/");
        System.out.println();
        System.out.println("3️⃣  LÍMITE DE PETICIONES ALCANZADO");
        System.out.println("   → El plan gratuito permite 1,500 peticiones al mes");
        System.out.println("   → Espera hasta el próximo mes o actualiza tu plan");
        System.out.println();
        System.out.println("4️⃣  FIREWALL O ANTIVIRUS BLOQUEANDO");
        System.out.println("   → Verifica que tu firewall permita conexiones HTTP/HTTPS");
        System.out.println();
        System.out.println("════════════════════════════════════════════════════════════");
        System.out.println();
        System.out.println("🔄 Cerrando programa...");
        System.out.println();
    }
}
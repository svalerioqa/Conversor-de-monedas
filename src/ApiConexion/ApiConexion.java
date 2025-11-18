package ApiConexion;

import Resultado.Resultado;
import com.google.gson.Gson;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiConexion {
    private static final String URL_BASE = "https://v6.exchangerate-api.com/v6/";
    private String apiKey;
    private static final int TIMEOUT_CONEXION = 5000;
    private static final int TIMEOUT_LECTURA = 5000;

    public ApiConexion(String apiKey) {
        this.apiKey = apiKey;
    }

    public Resultado convertirMoneda(String monedaOrigen, String monedaDestino, double cantidad) {
        try {
            String urlCompleta = URL_BASE + apiKey + "/pair/" +
                    monedaOrigen + "/" + monedaDestino + "/" + cantidad;

            System.out.println("🔗 Conectando a la API...");
            System.out.println("   Conversión: " + monedaOrigen + " → " + monedaDestino);

            URL url = new URL(urlCompleta);
            HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
            conexion.setRequestMethod("GET");
            conexion.setConnectTimeout(TIMEOUT_CONEXION);
            conexion.setReadTimeout(TIMEOUT_LECTURA);

            int codigoRespuesta = conexion.getResponseCode();

            if (codigoRespuesta != 200) {
                System.out.println("❌ Error HTTP: Código " + codigoRespuesta);
                switch (codigoRespuesta) {
                    case 401:
                        System.out.println("   API Key inválida o expirada");
                        break;
                    case 404:
                        System.out.println("   Recurso no encontrado");
                        break;
                    case 429:
                        System.out.println("   Demasiadas peticiones - límite alcanzado");
                        break;
                    default:
                        System.out.println("   Error del servidor");
                }
                return null;
            }

            BufferedReader lector = new BufferedReader(
                    new InputStreamReader(conexion.getInputStream())
            );

            StringBuilder respuestaJson = new StringBuilder();
            String linea;

            while ((linea = lector.readLine()) != null) {
                respuestaJson.append(linea);
            }

            lector.close();
            conexion.disconnect();

            Gson gson = new Gson();
            Resultado respuesta = gson.fromJson(
                    respuestaJson.toString(),
                    Resultado.class
            );

            if (respuesta != null && respuesta.getResult().equals("success")) {
                System.out.println("✅ Conversión exitosa");
                return respuesta;
            } else {
                System.out.println("❌ La API respondió con error");
                return null;
            }

        } catch (java.net.UnknownHostException e) {
            System.out.println("❌ Error: No hay conexión a Internet");
            System.out.println("   Verifica tu conexión y vuelve a intentar");
            return null;
        } catch (java.net.SocketTimeoutException e) {
            System.out.println("❌ Error: Tiempo de espera agotado");
            System.out.println("   La API está tardando mucho en responder");
            return null;
        } catch (Exception e) {
            System.out.println("❌ Error inesperado: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public boolean verificarConexion() {
        System.out.println("\n🔍 Verificando conexión con ExchangeRate-API...");
        Resultado prueba = convertirMoneda("USD", "EUR", 1);
        boolean exito = (prueba != null && prueba.getResult().equals("success"));

        if (exito) {
            System.out.println("✅ Conexión establecida - API Key válida\n");
        } else {
            System.out.println("❌ No se pudo establecer conexión\n");
        }

        return exito;
    }

    public String getApiKey() {
        return apiKey;
    }
}
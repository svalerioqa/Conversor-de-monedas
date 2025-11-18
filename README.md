# Conversor-de-monedas
Es una aplicación en Java que permite convertir monedas latinoamericanas y el dólar estadounidense. Obteniendo el tipo de cambio en tiempo real desde una API externa.
# 💱 Conversor de Divisas

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Estado](https://img.shields.io/badge/Estado-Activo-success?style=for-the-badge)
![Licencia](https://img.shields.io/badge/Licencia-MIT-blue?style=for-the-badge)
![Versión](https://img.shields.io/badge/Versión-1.0-orange?style=for-the-badge)

<p align="center">
  <img src="https://i.imgur.com/yOurImageHere.png" alt="Banner del Conversor" width="600">
</p>

---

## 📑 Índice

- [Descripción del Proyecto](#-descripción-del-proyecto)
- [Estado del Proyecto](#-estado-del-proyecto)
- [Demostración de Funciones](#-demostración-de-funciones-y-aplicaciones)
- [Acceso al Proyecto](#-acceso-al-proyecto)
- [Tecnologías Utilizadas](#️-tecnologías-utilizadas)
- [Personas Contribuyentes](#-personas-contribuyentes)
- [Personas Desarrolladoras](#-personas-desarrolladoras-del-proyecto)
- [Licencia](#-licencia)

---

## 📝 Descripción del Proyecto

**Conversor de Divisas** es una aplicación de consola desarrollada en Java que permite realizar conversiones de monedas en tiempo real utilizando la API de ExchangeRate-API.

Este proyecto fue desarrollado como parte de un ejercicio académico para practicar:
- Consumo de APIs REST
- Manejo de JSON con Gson
- Programación orientada a objetos
- Manejo de excepciones
- Interacción con el usuario mediante consola

### 💰 Monedas Soportadas

- 🇺🇸 **USD** - Dólar Estadounidense
- 🇵🇪 **PEN** - Sol Peruano
- 🇧🇴 **BOB** - Boliviano
- 🇨🇴 **COP** - Peso Colombiano
- 🇧🇷 **BRL** - Real Brasileño
- 🇪🇺 **EUR** - Euro

---

## 📊 Estado del Proyecto

<h4 align="center">
✅ Proyecto finalizado y funcional
</h4>

**Características implementadas:**
- ✅ Conversión entre 6 monedas diferentes
- ✅ Interfaz de consola amigable
- ✅ Manejo de errores robusto
- ✅ Validación de entrada de usuario
- ✅ Tasas de cambio en tiempo real
- ✅ Múltiples opciones de conversión

---

## 🎬 Demostración de Funciones y Aplicaciones

### Funcionalidades Principales

#### 1. **Menú Interactivo**
```
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
               MENÚ DE CONVERSIONES 💱
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

  1)  💵 Dólar (USD)          →  Sol Peruano (PEN)
  2)  🇵🇪 Sol Peruano (PEN)    →  Dólar (USD)
  ...
```

#### 2. **Conversión en Tiempo Real**
El sistema consulta las tasas de cambio actualizadas desde ExchangeRate-API y realiza la conversión automáticamente.

#### 3. **Resultados Detallados**
```
╔════════════════════════════════════════════════════╗
║          💱 RESULTADO DE CONVERSIÓN                ║
╚════════════════════════════════════════════════════╝

  📤 Cantidad original:
     $ 100.00 Dólares (USD)

              ⬇️  Convertido a  ⬇️

  📥 Cantidad convertida:
     S/ 375.20 Soles Peruanos (PEN)

  📊 Tasa de cambio aplicada:
     1 USD = 3.7520 PEN
```

#### 4. **Validación de Entradas**
- Verifica que el usuario ingrese números válidos
- Valida que las cantidades sean mayores a cero
- Maneja errores de entrada de forma clara

#### 5. **Detección de Errores de Conexión**
El programa detecta automáticamente problemas de:
- Conexión a Internet
- API Key inválida
- Límite de peticiones alcanzado
- Bloqueos de firewall

---

## 🚀 Acceso al Proyecto

### Prerrequisitos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

- **Java JDK 11** o superior
- **Conexión a Internet** (para consultar la API)
- **Librería Gson** para manejo de JSON

### Instalación

1. **Clona el repositorio:**
```bash
git clone https://github.com/tuusuario/conversor-divisas.git
cd conversor-divisas
```

2. **Descarga la librería Gson:**
   - Descarga `gson-2.10.1.jar` desde [Maven Repository](https://mvnrepository.com/artifact/com.google.code.gson/gson)
   - Coloca el archivo JAR en una carpeta `lib/` dentro del proyecto

3. **Configura tu API Key:**
   - Regístrate en [ExchangeRate-API](https://www.exchangerate-api.com/)
   - Obtén tu API Key gratuita
   - Abre el archivo `Principal.java`
   - Reemplaza la API Key en la línea:
   ```java
   private static final String API_KEY = "TU_API_KEY_AQUI";
   ```

### Compilación

```bash
javac -cp ".;lib/gson-2.10.1.jar" Principal/*.java ApiConexion/*.java MenuDeDivisa/*.java Resultado/*.java
```

*Nota: En Linux/Mac usa `:` en lugar de `;`*

### Ejecución

```bash
java -cp ".;lib/gson-2.10.1.jar" Principal.Principal
```

---

## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| ![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white) | 11+ | Lenguaje de programación |
| ![Gson](https://img.shields.io/badge/Gson-2.10.1-blue?style=flat) | 2.10.1 | Serialización/deserialización JSON |
| ![API](https://img.shields.io/badge/ExchangeRate_API-v6-green?style=flat) | v6 | API de tasas de cambio |

### Estructura del Proyecto

```
conversor-divisas/
│
├── Principal/
│   └── Principal.java          # Clase principal
│
├── ApiConexion/
│   └── ApiConexion.java        # Manejo de conexión HTTP
│
├── MenuDeDivisa/
│   └── MenuDeDivisa.java       # Lógica del menú
│
├── Resultado/
│   └── Resultado.java          # Modelo de datos
│
├── lib/
│   └── gson-2.10.1.jar         # Librería Gson
│
└── README.md
```

---

## 👥 Personas Contribuyentes

<table>
  <tr>
    <td align="center">
      <a href="#">
        <img src="https://via.placeholder.com/100" width="100px;" alt=""/>
        <br />
        <sub><b>Tu Nombre</b></sub>
      </a>
      <br />
      <sub>Desarrollador Principal</sub>
    </td>
  </tr>
</table>

*Si deseas contribuir a este proyecto, por favor lee las guías de contribución y abre un Pull Request.*

---

## 👨‍💻 Personas Desarrolladoras del Proyecto

**[Tu Nombre]**
- 📧 Email: tuemail@ejemplo.com
- 🔗 GitHub: [@tuusuario](https://github.com/tuusuario)
- 💼 LinkedIn: [Tu Perfil](https://linkedin.com/in/tuperfil)

### Agradecimientos

- A **ExchangeRate-API** por proporcionar su API gratuita
- A la comunidad de Java por la documentación y recursos
- A **Oracle Academy** por los materiales educativos

---

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - mira el archivo [LICENSE](LICENSE) para más detalles.

```
MIT License

Copyright (c) 2024 [Tu Nombre]

Se concede permiso para usar, copiar, modificar y distribuir este software
con fines educativos y comerciales, siempre que se incluya este aviso.
```

---

## 📞 Contacto y Soporte

Si tienes preguntas o problemas:

1. 🐛 Abre un [Issue](https://github.com/tuusuario/conversor-divisas/issues)
2. 📧 Envía un email a: tuemail@ejemplo.com
3. 💬 Únete a nuestro [Discord](https://discord.gg/tuservidor)

---

<p align="center">
  Hecho con ❤️ por [Tu Nombre]
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Gracias-por%20visitar-blue?style=for-the-badge">
</p>

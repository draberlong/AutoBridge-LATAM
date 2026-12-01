<p align="center">
  <a href="#descarga"><img src="docs/social-preview.jpg" alt="AutoBridge LATAM: Android Auto en pantallas CarbitLink y QDLink para autos en México y Latinoamérica." width="100%" /></a>
</p>

<p align="center">
  <a href="https://github.com/draberlong/AutoBridge-LATAM/releases/latest"><img src="https://img.shields.io/github/downloads/draberlong/AutoBridge-LATAM/total?label=descargas&color=0F766E" alt="Descargas" /></a>
  <a href="https://github.com/draberlong/AutoBridge-LATAM/stargazers"><img src="https://img.shields.io/github/stars/draberlong/AutoBridge-LATAM?style=flat&color=0F766E" alt="Estrellas" /></a>
</p>

# AutoBridge LATAM

**AutoBridge LATAM** lleva **Android Auto** a vehículos de México y Latinoamérica cuya pantalla solo soporta mirroring por **CarbitLink** (también llamado EasyConnection) o **QDLink**.

La app corre en tu teléfono: inicia una sesión local de Android Auto y la proyecta a la pantalla del auto por cable USB o de forma inalámbrica vía Wi-Fi Direct. Los toques en la pantalla del coche regresan directo a Android Auto.

### Novedades de la edición LATAM
- **Interfaz 100% en español** (incluyendo menú Avanzado y diagnósticos).
- **Perfiles para autos LATAM** y selector de **Resolución (1080p) y DPI** para ajustar la nitidez en pantallas panorámicas de 10" a 12".
- **Auto-inicio por Bluetooth** y detección de protocolo de conexión.
- **Seguridad reforzada:** validación TLS *fail-closed*, puente restringido estrictamente a `127.0.0.1` (loopback) y logs de diagnóstico sanitizados en versiones release.

---

## Descarga

Descarga la última versión firmada desde la sección de **[Releases](https://github.com/draberlong/AutoBridge-LATAM/releases/latest)**. Android te pedirá una sola vez permiso para instalar apps desde tu navegador o gestor de archivos.

Si **AutoBridge LATAM** funcionó en tu coche, dale una estrella (⭐) a este repositorio para ayudar a otros conductores a encontrarlo.

---

## Capturas de pantalla

<p align="center">
  <img src="docs/screenshots/android-auto-starting" alt="Android Auto iniciando en la pantalla de un Geely Emgrand 2026" width="480" />
</p>
<p align="center"><sub>Geely Emgrand 2026 (pantalla panorámica).</sub></p>
<p align="center">
  <img src="docs/screenshots/home-searching.png" alt="AutoBridge LATAM buscando el vehículo" height="280" />
  <img src="docs/screenshots/home-connected.jpg" alt="AutoBridge LATAM conectado con Android Auto en pantalla" height="280" />
</p>

---

## ¿Funcionará en mi auto?

- **Probado en campo:** Geely Emgrand 2026 (México, QDLink por cable USB y audio Bluetooth automático) y Geely Emgrand 2026 (CarbitLink por cable e inalámbrico).
- **Reportado funcionando por usuarios:** Geely Atlas Pro 2023 (CarbitLink, cable), Livan X3 Pro (CarbitLink), Chery/Chirey Tiggo 8 (QDLink), BAIC BJ30 y Changan CS35 Plus.
- **Alta probabilidad de compatibilidad:** vehículos Geely, Chirey/Omoda/Jaecoo, MG, JAC, Changan, Jetour, BAIC y GAC con CarbitLink, EasyConnection o QDLink.
- **¿Lo probaste en tu auto?** Ayuda a la comunidad reportando tu modelo, año y si te funcionó en el **[Formulario oficial de compatibilidad y sugerencias](https://docs.google.com/forms/d/e/1FAIpQLSdWmVbzVbSqoZZpeGd3FrMiwDNslz9EGNW2DIE9FS5rP5KJGw/viewform)**.

---

## Requisitos

- Celular con **Android 10 o superior** y Android Auto instalado.
- Auto con pantalla compatible con **CarbitLink**, **EasyConnection** o **QDLink**.
- Cable USB de datos (o Wi-Fi encendido para autos compatibles con conexión inalámbrica).

---

## Configuración inicial (una sola vez)

La app te guía paso a paso la primera vez que la abres:

1. Otorga permisos de **notificaciones, ubicación y micrófono**.
2. Activa el **Modo desarrollador en Android Auto**: entra a los ajustes de Android Auto en tu celular y toca **Versión 10 veces**.
3. Inicia el servidor: toca el menú de tres puntos (`⋮`) arriba a la derecha y elige **Iniciar servidor del head unit**.
4. Conéctate a tu coche:
   - **Por cable:** conecta el teléfono al puerto USB de datos del auto, elige **AutoBridge LATAM** y toca **Siempre**.
   - **Sin cable:** toca *Conectar sin cable* y selecciona tu auto (mantén abierta la pantalla de *phone-link* en el coche).

---

## En cada viaje

- **Por cable:** solo conecta el USB; Android Auto abrirá automáticamente en la pantalla del coche.
- **Sin cable:** abre AutoBridge LATAM; al detectar tu coche y conectar, puedes minimizar la app.

La música, indicaciones de voz y llamadas salen por el **Bluetooth** del teléfono hacia el auto, así que mantén tu celular vinculado al coche.

---

## Consideraciones importantes de uso (leído obligatorio)

### 1. Si no se escucha el audio por Bluetooth
Al conectar Android Auto, algunos estéreos dejan en pausa o silenciada la fuente Bluetooth del auto:
- Entra a la pantalla nativa de **Música (Bluetooth)** del estéreo de tu coche y dale **Reproducir (Play)** la primera vez.
- **Nota:** Deberás repetir este paso cada vez que arranques desde cero el **servidor del head unit** de Android Auto para que el coche enlace el canal de audio correctamente.

### 2. Micrófono y botón físico de voz en el volante
- Los botones del volante para **cambiar de canción y subir/bajar volumen** funcionan normalmente.
- El **botón físico de asistente de voz del volante** suele estar bloqueado por el sistema nativo del auto y no se reenvía a través de QDLink.
- **Solución:** Usa el comando manos libres **«Hey Google»** o toca el ícono del micrófono en la pantalla de Android Auto. Asegúrate de tener activada la detección de *«Hey Google»* en los ajustes de Android Auto y el permiso de micrófono concedido a **AutoBridge LATAM**.

### 3. Pantalla muy grande o poco nítida (Resolución y DPI)
- Si los íconos y el mapa se ven demasiado grandes (común en pantallas de 12" como el Geely Emgrand), entra a **Ajustes → Resolución y DPI**, selecciona **1080p** y ajusta a **160 DPI** (o un valor menor si prefieres todo más compacto).
- **Importante:** Después de cambiar la resolución o el DPI, **desconecta y vuelve a conectar el cable USB** para que Android Auto aplique el nuevo escalado.

---

## Solución de problemas

- **«Android Auto necesita un toque»:** el servidor del *head unit* se detiene al reiniciar el celular. Toca la notificación, luego `⋮` y **Iniciar servidor del head unit**.
- **Se queda trabado en «Iniciando…»:** ve a *Ajustes → Aplicaciones → Android Auto → Forzar detención* y vuelve a iniciar el servidor.
- **Se abre la app original de QDLink en vez de AutoBridge:** ve a *Ajustes → Aplicaciones → QDLink → Abrir de forma predeterminada*, borra los valores predeterminados, vuelve a conectar el USB y elige **AutoBridge LATAM → Siempre**.
- **No encuentra tu coche (inalámbrico):** confirma que la pantalla del auto esté abierta en la sección de *phone-link* y que el Wi-Fi del celular esté encendido.

# Seguridad y privacidad (Endurecimiento LATAM)

Antes de distribuir esta edición se realizó una auditoría de seguridad sobre el código base y se corrigieron dos riesgos importantes:

| Hallazgo original | Por qué era un riesgo | Cómo se resolvió en AutoBridge LATAM |
|---|---|---|
| **Validación TLS permisiva** (`AaIdentity.kt`) | Aceptaba certificados sin verificar en el handshake de Android Auto, abriendo la puerta a suplantación (*man-in-the-middle*) en red local. | Se implementó validación **fail-closed** anclada a la CA de Android Auto y se restringió el puente estrictamente a `127.0.0.1` (*loopback*). |
| **Volcado de bytes crudos en logs** (`DiagnosticLogger.kt`) | Guardaba payloads completos de la sesión en hexadecimal/ASCII y permitía exportarlos, pudiendo exponer datos sensibles. | Se desactivó el volcado de payloads en compilaciones `release`; ahora solo se registran metadatos seguros (estados, errores y eventos) y la exportación requiere acción explícita en modo `debug`. |

> **Estado de remediación:** ✅ **Resuelto en `v1.4.0-latam`.** Ambos hallazgos (validación TLS *fail-closed* + restricción a `127.0.0.1` y sanitización de logs en `release`) fueron corregidos antes de la publicación.
---
#####

## Limitaciones conocidas

- El modo desarrollador de Android Auto no es una función oficial para usuarios finales, por lo que una actualización de Google podría requerir ajustes futuros.
- Los autos con **QDLink** funcionan únicamente por cable USB.

---

## Apoyo voluntario

**AutoBridge LATAM** es software libre y gratuito. Si te ahorró comprar un adaptador externo o te ha sido útil, puedes apoyar el mantenimiento del proyecto:

- **Ko-fi / PayPal (LATAM e internacional):** https://ko-fi.com/freddqr
- **Mercado Pago (México):** https://mpago.la/1sTFcsQ
- **Transferencia SPEI (México):** Banco **BBVA** · Titular: **Freddy Quintos** · CLABE: `012840015115903219`

---

## Compilación desde código fuente

Requiere **JDK 17** y el **Android SDK**.

```bash
./gradlew assembleDebug
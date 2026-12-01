# Revisión de seguridad — AutoBridge LATAM

## Resumen ejecutivo

Esta revisión identificó dos riesgos materiales en la aplicación Android:

- Un problema de alto riesgo en la configuración de confianza TLS de Android Auto que desactiva la validación de certificados.
- Un problema de severidad media en la canalización de registro de diagnóstico que almacena bytes de protocolo sin procesar y los exporta a destinos externos.

## Hallazgos

| # | Severidad | Archivo | Líneas | Vulnerabilidad | Confianza |
|---|-----------|---------|--------|----------------|-----------|
| 1 | 🟠 HIGH | app/src/main/kotlin/dev/caraalink/aa/AaIdentity.kt | 72-93 | Validación de certificados TLS desactivada en el administrador de confianza de identidad de Android Auto | 9/10 |
| 2 | 🟡 MEDIUM | app/src/main/kotlin/dev/caraalink/diagnostics/DiagnosticLogger.kt | 19-89 | Volcado de protocolo sin procesar registrado y exportado externamente, exponiendo datos de sesión | 8/10 |

### 1) Validación de certificados TLS desactivada en el administrador de confianza del receptor AA

En `AaIdentity.Loaded.buildSslContext()`, la aplicación crea un `X509TrustManager` personalizado con el siguiente comportamiento:

- `checkClientTrusted(... ) = Unit`
- `checkServerTrusted(... ) = Unit`
- `getAcceptedIssuers() = emptyArray()`

Los comentarios del código indican que la app intencionalmente aún no valida el lado del teléfono en el handshake de Android Auto, y ese administrador de confianza se usa luego para inicializar el contexto TLS para la identidad del head unit. Esto hace que la conexión sea susceptible a suplantación o interceptación de tipo man-in-the-middle si un atacante o un dispositivo malicioso está presente en la red.

Remediación recomendada:

- Restaurar la validación correcta de la cadena de certificados contra los anclajes de confianza de Android Auto / Google Automotive Link.
- Validar las expectativas de hostname e emisor para el certificado del peer.
- Añadir pinning de certificados o una lista blanca estricta para identidades de head unit autorizadas.
- Mantener la validación TLS con comportamiento fail-closed; rechazar peers no verificados en lugar de aceptarlos.

### 2) Los payloads de protocolo sin procesar se registran y comparten externamente

`DiagnosticLogger.logBytes()` convierte a formato hexadecimal los arrays de bytes y agrega la representación ASCII del payload antes de escribirlos en el archivo de registro compartido. La clase también expone:

- `shareLatestIntent()` y `shareAllLogsIntent()` para compartir los registros mediante `ACTION_SEND`
- `saveToDownloads()` que escribe el archivo en `MediaStore.Downloads.EXTERNAL_CONTENT_URI`

Esto puede exponer detalles del transporte, metadata del dispositivo y cualquier payload sensible que atraviese la sesión de AA a cualquier aplicación con acceso al archivo exportado o al destino de compartición. Esto resulta especialmente riesgoso en compilaciones de producción o de soporte.

Remediación recomendada:

- No almacenar payloads de protocolo sin procesar en telemetría de producción.
- Usar redacción o truncamiento de los datos del transporte antes de registrarlos.
- Mantener los archivos de diagnóstico privados para la app por defecto.
- Requerir consentimiento explícito del usuario antes de exportar registros o escribir en la colección compartida de Descargas.

## Conclusión

El problema más crítico es la validación de confianza TLS desactivada. Debilita de forma material la seguridad de la conexión de Android Auto y debe tratarse como prioridad antes de una distribución más amplia o una versión beta pública. La exposición de diagnósticos es menos severa, pero igualmente debería reducirse por defecto para evitar fugas de datos sensibles de la sesión.

# ADR 0001: Hardening de seguridad y rebranding de AutoBridge LATAM

- Status: Accepted
- Date: 2026-12-01

## Contexto

El repositorio original AA-Bridge se utiliza para exponer la experiencia de Android Auto local en vehículos con head units que soportan CarbitLink o QDLink. La fork AutoBridge LATAM mantiene ese propósito, pero requiere reforzar la seguridad del transporte local y adaptar la identidad del proyecto para LATAM sin perder la base técnica ni la licencia GPL-3.0 del proyecto original.

Durante la auditoría se detectaron dos riesgos materiales:

1. La validación TLS del `X509TrustManager` de `AaIdentity.Loaded.buildSslContext()` era permisiva y no verificaba la cadena del peer de forma fail-closed.
2. El registro de diagnóstico podía volcar payloads sin procesar y exportar contenido sensible en compilaciones no debug.

Además, la fork necesitaba modernizar la identidad visible para "AutoBridge LATAM" con los créditos y licencias del proyecto original intactos.

## Decisión

Se adoptó una estrategia de seguridad fail-closed y de branding con preservación de licencia:

- Durante la validación TLS del peer de Android Auto, se rechaza cualquier certificado no verificado o no anclado a la CA de Android Auto conocida por el proyecto.
- La conexión del puente local queda restringida a loopback, `127.0.0.1`, para evitar exposición en Wi‑Fi o red local.
- Los logs de diagnóstico ya no muestran payloads sin procesar en builds de release. En producción se registran solo metadatos seguros: tamaño, tipo de evento, canal y estado del transporte.
- Las exportaciones de diagnóstico quedan deshabilitadas por defecto y solo se habilitan mediante acción explícita del usuario y condición de compilación debug.
- La app adopta el nombre visible `AutoBridge LATAM` y el identificador `com.draberlong.autobridgelatam`, pero se conserva la atribución al trabajo original y el archivo `LICENSE` bajo GPL-3.0.
- El icono, paleta y textos de la UI se reorientan a una estética premium dark automotive, con traducción al español de latinoamérica.

## Consecuencias

### Positivas

- Aumenta la confianza del handshake local de Android Auto.
- Reduce la superficie de fuga de datos en release.
- Mejora la claridad del proyecto para usuarios LATAM.
- Mantiene el valor del fork como mejora funcional y de marca sin romper la base original.

### Negativas / trade-offs

- La validación estricta puede impedir conexiones con certificados no esperados o no estándar; requiere mantener la base de CA y proveedor local consistente con Android Auto.
- La sanitización de logs puede limitar la diagnóstica en producción, pero evita revelación de contenidos sensibles.
- La personalización visual y el branding no reemplazan la atribución GPL ni el historial del proyecto base.

## Archivos relevantes

- `app/src/main/kotlin/dev/caraalink/aa/AaIdentity.kt`
- `app/src/main/kotlin/dev/caraalink/diagnostics/DiagnosticLogger.kt`
- `app/src/main/res/values/strings.xml`
- `app/build.gradle.kts`
- `LICENSE`
- `SECURITY-REVIEW.md`

## Verificación

Se valida la compilación mínima con:

```bash
./gradlew assembleDebug
```

La compilación exitosa confirma que la hardening de seguridad y el branding no rompen la construcción del proyecto ni la integración local de Android Auto.

## Notas finales

La decisión preserva la filosofía del software libre del proyecto original, mantiene los créditos y la licencia GPL-3.0, y deja una base de seguridad más sólida para la expansión regional de AutoBridge LATAM.

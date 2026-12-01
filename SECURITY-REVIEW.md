# Security Review — AA-Bridge

## Executive summary

This review identified two material risks in the Android app:

- A high-risk issue in the Android Auto TLS trust configuration that disables certificate validation.
- A medium-risk issue in the diagnostic logging pipeline that records raw protocol bytes and exports them to external destinations.

## Findings

| # | Severity | File | Lines | Vulnerability | Confidence |
|---|----------|------|-------|---------------|------------|
| 1 | 🟠 HIGH | app/src/main/kotlin/dev/caraalink/aa/AaIdentity.kt | 72-93 | TLS certificate validation disabled in Android Auto identity trust manager | 9/10 |
| 2 | 🟡 MEDIUM | app/src/main/kotlin/dev/caraalink/diagnostics/DiagnosticLogger.kt | 19-89 | Raw protocol dumps logged and exported externally, exposing session data | 8/10 |

### 1) TLS certificate validation disabled in the AA receiver trust manager

In `AaIdentity.Loaded.buildSslContext()`, the app creates a custom `X509TrustManager` with the following behavior:

- `checkClientTrusted(... ) = Unit`
- `checkServerTrusted(... ) = Unit`
- `getAcceptedIssuers() = emptyArray()`

The code comments state that the app is intentionally not yet verifying the phone side of the Android Auto handshake, and the trust manager is then used to initialize the TLS context for the head-unit identity. This makes the connection susceptible to impersonation or man-in-the-middle interception if an attacker or rogue device is present on the network.

Recommended remediation:

- Restore proper certificate-chain validation against trusted Android Auto / Google Automotive Link anchors.
- Validate hostname and issuer expectations for the peer certificate.
- Add certificate pinning or a strict allowlist for approved head-unit identities.
- Keep the TLS validation fail-closed; reject unverified peers instead of accepting them.

### 2) Raw protocol payloads are logged and shared externally

`DiagnosticLogger.logBytes()` hex-dumps byte arrays and appends the ASCII rendering of the payload before writing them to the shared log file. The class also exposes:

- `shareLatestIntent()` and `shareAllLogsIntent()` to share the logs through `ACTION_SEND`
- `saveToDownloads()` which writes the file into the public `MediaStore.Downloads.EXTERNAL_CONTENT_URI`

This can expose transport/session details, device metadata, and any sensitive payloads that traverse the AA session to any app with access to the exported file or the sharing target. This is especially risky in production or support builds.

Recommended remediation:

- Do not store raw protocol payloads in production telemetry.
- Use redaction or truncation for transport data before logging.
- Keep diagnostic files app-private by default.
- Require explicit user consent before exporting logs or writing to the shared Downloads collection.

## Conclusion

The most critical issue is the disabled TLS trust validation. It materially weakens the security of the Android Auto connection and should be treated as a priority before broader distribution or public beta release. The diagnostics exposure is less severe but still should be reduced by default to avoid leaking sensitive session data.

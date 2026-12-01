package dev.caraalink.ui

import androidx.compose.ui.res.painterResource
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import dev.caraalink.ui.theme.Dash
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import dev.caraalink.BuildConfig
import dev.caraalink.R
import dev.caraalink.support.SupportAsk

private const val REPORT_URL = "https://docs.google.com/forms/d/e/1FAIpQLSdWmVbzVbSqoZZpeGd3FrMiwDNslz9EGNW2DIE9FS5rP5KJGw/viewform"
private const val GPL_URL = "https://www.gnu.org/licenses/gpl-3.0.html"
private const val REPO_URL = "https://github.com/draberlong/AutoBridge-LATAM"
private const val CREDIT_URL = "https://github.com/alimorgaan/AA-Bridge"

@Composable
fun AboutScreen(onBack: () -> Unit) {
    SubScreen(stringResource(R.string.settings_about), onBack) {
        Column(Modifier.padding(horizontal = 24.dp)) {
            Spacer(Modifier.height(24.dp))
            Box(
                Modifier.size(72.dp).background(Dash.GlowTeal, RoundedCornerShape(22.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    painterResource(R.drawable.ic_stat_bridge),
                    contentDescription = null,
                    tint = Dash.Teal,
                    modifier = Modifier.size(42.dp),
                )
            }
            Spacer(Modifier.height(16.dp))
            Text(stringResource(R.string.app_name), style = MaterialTheme.typography.headlineMedium, color = Dash.Text)
            Text(BuildConfig.VERSION_NAME, style = MaterialTheme.typography.bodyLarge, color = Dash.Muted)
            Spacer(Modifier.height(20.dp))
            Text("Mantenido por Freddy Quintos (Cloud & DevOps Engineer, Xalapa, México)", style = MaterialTheme.typography.bodyLarge, color = Dash.Text)
            Spacer(Modifier.height(8.dp))
            Link("Créditos al proyecto original AA-Bridge", CREDIT_URL)
            Link("Licencia GPL-3.0", GPL_URL)
            Link("Repositorio de este fork", REPO_URL)
            SupportLink(R.string.support_coffee, SupportAsk.KO_FI_URL)
            SupportLink(R.string.support_mercado_pago, SupportAsk.MERCADO_PAGO_URL)
            SpeiOption()
            Link("Reportar mi auto / Sugerir mejora", REPORT_URL)
        }
    }
}

@Composable
private fun Link(label: String, url: String) {
    val uriHandler = LocalUriHandler.current
    Text(
        label,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.primary,
        textDecoration = TextDecoration.Underline,
        modifier = Modifier.clickable { runCatching { uriHandler.openUri(url) } }.padding(vertical = 10.dp),
    )
}

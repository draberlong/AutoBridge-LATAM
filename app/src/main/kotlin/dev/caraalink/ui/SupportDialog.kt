package dev.caraalink.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import dev.caraalink.R
import dev.caraalink.support.SupportAsk
import dev.caraalink.ui.theme.Dash

/** The ask and the payment in one place: the monthly pop-up, the banner and Settings all open this. */
@Composable
fun SupportDialog(onDismiss: () -> Unit, onSupported: () -> Unit) = Dialog(onDismissRequest = onDismiss) {
        Column(
            Modifier.clip(RoundedCornerShape(24.dp)).background(Dash.Tile).verticalScroll(rememberScrollState()).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(stringResource(R.string.support_action), color = Dash.Teal, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center)
            Spacer(Modifier.height(8.dp))
            Text(stringResource(R.string.support_if_helped), color = Dash.Text, fontSize = 16.sp, textAlign = TextAlign.Center)
            Spacer(Modifier.height(14.dp))
            Text(stringResource(R.string.support_popup_body), color = Dash.Text, fontSize = 16.sp, lineHeight = 26.sp, textAlign = TextAlign.Center)
            Spacer(Modifier.height(14.dp))
            SupportLink(R.string.support_coffee, SupportAsk.KO_FI_URL)
            SupportLink(R.string.support_mercado_pago, SupportAsk.MERCADO_PAGO_URL)
            SpeiOption()
            DashLink(stringResource(R.string.support_not_now), onDismiss)
            DashLink(stringResource(R.string.support_already), onSupported)
        }
}

@Composable
fun SupportLink(label: Int, url: String) {
    val uri = LocalUriHandler.current
    val context = LocalContext.current
    GlowButton(stringResource(label), onClick = {
        try {
            uri.openUri(url)
        } catch (e: IllegalArgumentException) {
            Toast.makeText(context, R.string.support_link_error, Toast.LENGTH_SHORT).show()
        }
    })
    Spacer(Modifier.height(8.dp))
}

@Composable
fun SpeiOption() {
    val context = LocalContext.current
    Text(stringResource(R.string.support_spei), color = Dash.Text, fontWeight = FontWeight.Bold)
    Text(stringResource(R.string.support_bank_details, SupportAsk.CLABE), color = Dash.Text)
    OutlinedButton(onClick = {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("CLABE", SupportAsk.CLABE))
        Toast.makeText(context, R.string.support_clabe_copied, Toast.LENGTH_SHORT).show()
    }) { Text(stringResource(R.string.support_copy_clabe)) }
}

@Composable
fun SupportBanner(onClick: () -> Unit, modifier: Modifier = Modifier) {
    val ink = Color(0xFF032724)
    Row(
        modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(Dash.Teal).clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
    ) {
        Icon(painterResource(R.drawable.ic_coffee), contentDescription = null, tint = ink, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(12.dp))
        Text(stringResource(R.string.support_banner), color = ink, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold)
    }
}

package com.telotaxi.planner.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.telotaxi.planner.maps.MapsLauncher
import com.telotaxi.planner.strings.LocalAppStrings
import com.telotaxi.planner.ui.theme.TaxiBlue
import com.telotaxi.planner.ui.theme.TextSecondary

private const val SUPPORT_WHATSAPP_NUMBER = "22899373635" // format international sans '+'

/**
 * Pied de page affiché tout en bas de l'application, sur tous les écrans principaux.
 * Le numéro de contact est cliquable et ouvre directement une conversation WhatsApp.
 *
 * Footer shown at the very bottom of the app, on every main screen.
 * The contact number is tappable and opens a WhatsApp conversation directly.
 */
@Composable
fun AppFooter() {
    val context = LocalContext.current
    val strings = LocalAppStrings.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "${strings.footerCreatedBy} — ",
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary
        )
        Text(
            text = strings.footerContact,
            style = MaterialTheme.typography.labelSmall,
            color = TaxiBlue,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.clickable {
                MapsLauncher.openWhatsApp(context, SUPPORT_WHATSAPP_NUMBER)
            }
        )
    }
}

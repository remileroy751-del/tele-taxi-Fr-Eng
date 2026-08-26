package com.telotaxi.planner.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalTaxi
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.telotaxi.planner.data.AppLanguage
import com.telotaxi.planner.strings.stringsFor
import com.telotaxi.planner.ui.theme.TaxiBlue
import com.telotaxi.planner.ui.theme.TextSecondary

/**
 * Écran affiché uniquement au tout premier lancement de l'application, avant même
 * l'écran de bienvenue : l'utilisateur choisit Français ou English, précédé du
 * drapeau correspondant.
 *
 * Shown only on the very first app launch, before the welcome screen: the user
 * picks French or English, each option preceded by its flag.
 */
@Composable
fun LanguageSelectionScreen(onLanguageSelected: (AppLanguage) -> Unit) {
    // Les libellés sont affichés dans les deux langues à la fois, car l'utilisateur
    // n'a encore fait aucun choix de langue à ce stade.
    var selected by remember { mutableStateOf<AppLanguage?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                Icons.Default.LocalTaxi,
                contentDescription = null,
                tint = TaxiBlue,
                modifier = Modifier.size(64.dp)
            )
            Spacer(Modifier.height(16.dp))
            Text(
                "Choisissez votre langue",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                "Choose your language",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(28.dp))

            LanguageOptionCard(
                flag = "🇫🇷",
                label = "Français",
                isSelected = selected == AppLanguage.FRENCH,
                onClick = { selected = AppLanguage.FRENCH }
            )
            Spacer(Modifier.height(14.dp))
            LanguageOptionCard(
                flag = "🇬🇧",
                label = "English",
                isSelected = selected == AppLanguage.ENGLISH,
                onClick = { selected = AppLanguage.ENGLISH }
            )

            Spacer(Modifier.height(28.dp))

            Button(
                onClick = { selected?.let(onLanguageSelected) },
                enabled = selected != null,
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                val strings = selected?.let { stringsFor(it) }
                Text(strings?.continueButton ?: "Continuer / Continue")
            }
        }
    }
}

@Composable
private fun LanguageOptionCard(
    flag: String,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) TaxiBlue.copy(alpha = 0.10f) else MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            width = if (isSelected) 2.dp else 1.dp,
            color = if (isSelected) TaxiBlue else TextSecondary.copy(alpha = 0.3f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = flag, fontSize = 32.sp)
            Spacer(Modifier.width(16.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.weight(1f)
            )
            if (isSelected) {
                Icon(
                    Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = TaxiBlue
                )
            }
        }
    }
}

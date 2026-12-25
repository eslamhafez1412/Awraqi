package com.eslam.awraqi.ui

import com.eslam.awraqi.*

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.work.*

@Composable
fun PrivacyDialog(lang: String, onClose: () -> Unit) {
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text(S.t(lang, "privacy"), fontWeight = FontWeight.Bold) },
        text = { Text(S.t(lang, "privacyBody"), fontSize = 13.sp) },
        confirmButton = { TextButton(onClick = onClose) { Text(S.t(lang, "cancel")) } }
    )
}

/* ===================== التطبيق ===================== */

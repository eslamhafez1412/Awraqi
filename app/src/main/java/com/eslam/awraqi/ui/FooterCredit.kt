package com.eslam.awraqi.ui

import com.eslam.awraqi.*
import com.eslam.awraqi.theme.*

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.work.*

@Composable
fun FooterCredit(lang: String) {
    Column(Modifier.fillMaxWidth().padding(vertical = 18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(S.t(lang, "designedBy"), fontSize = 11.sp, color = Muted)
    }
}

/* ===================== الكالندر ===================== */

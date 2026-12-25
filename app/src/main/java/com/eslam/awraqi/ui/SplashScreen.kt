package com.eslam.awraqi.ui

import com.eslam.awraqi.R

import com.eslam.awraqi.*
import com.eslam.awraqi.theme.*

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.work.*

@Composable
fun SplashScreen(lang: String) {
    Box(Modifier.fillMaxSize().background(Cream), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(painterResource(R.drawable.logo), null, modifier = Modifier.size(140.dp))
            Spacer(Modifier.height(14.dp))
            Text(S.t(lang, "app"), fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = TealDark)
            Spacer(Modifier.height(4.dp))
            Text(S.t(lang, "tagline"), fontSize = 12.sp, color = Muted, textAlign = TextAlign.Center)
        }
    }
}

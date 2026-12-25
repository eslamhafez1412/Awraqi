package com.eslam.awraqi.ui

import com.eslam.awraqi.R

import com.eslam.awraqi.*
import com.eslam.awraqi.theme.*

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.work.*

@Composable
fun DisclosureScreen(lang: String, onAgree: () -> Unit, onPrivacy: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Cream).verticalScroll(rememberScrollState()).padding(20.dp)) {
        Image(painterResource(R.drawable.logo), null, modifier = Modifier.size(72.dp))
        Spacer(Modifier.height(10.dp))
        Text(S.t(lang, "discTitle"), fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Ink)
        Spacer(Modifier.height(8.dp))
        Text(S.t(lang, "discIntro"), fontSize = 13.sp, color = Ink)
        Spacer(Modifier.height(14.dp))
        Text(S.t(lang, "discPerms"), fontWeight = FontWeight.Bold, color = TealDark, fontSize = 14.sp)
        Spacer(Modifier.height(6.dp))
        listOf("perm1", "perm2", "perm3", "perm4", "perm5", "perm6").forEach { key ->
            Text("• " + S.t(lang, key), fontSize = 12.sp, color = Ink, modifier = Modifier.padding(vertical = 3.dp))
        }
        Spacer(Modifier.height(10.dp))
        Text(S.t(lang, "discNoInternet"), fontSize = 12.sp, color = Muted)
        Spacer(Modifier.height(18.dp))
        Button(onClick = onAgree, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Teal)) {
            Text(S.t(lang, "discAgree"))
        }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = onPrivacy, modifier = Modifier.fillMaxWidth()) {
            Text(S.t(lang, "discPrivacy"), fontSize = 13.sp)
        }
        Spacer(Modifier.height(20.dp))
    }
}

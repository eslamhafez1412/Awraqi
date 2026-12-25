package com.eslam.awraqi.ui

import com.eslam.awraqi.*
import com.eslam.awraqi.data.*
import com.eslam.awraqi.theme.*
import com.eslam.awraqi.util.*

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.work.*

@Composable
fun ServicesScreen(lang: String, onOpen: (Service) -> Unit) {
    var q by remember { mutableStateOf("") }
    var cat by remember { mutableStateOf("all") }
    val ctx = LocalContext.current
    val list = Repo.services.filter { s ->
        (cat == "all" || s.category == cat) && (
            q.isBlank() || normalize(
                listOf(s.nameAr, s.nameEn, s.docsAr.joinToString(" "), s.docsEn.joinToString(" ")).joinToString(" ")
            ).contains(normalize(q))
        )
    }
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item {
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = q, onValueChange = { q = it }, modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(S.t(lang, "search"), fontSize = 12.sp, color = Muted) }, singleLine = true,
                leadingIcon = { Icon(Icons.Default.Search, null, tint = Muted) },
                shape = RoundedCornerShape(14.dp),
                colors = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Ink, unfocusedTextColor = Ink,
                    focusedContainerColor = CardBg, unfocusedContainerColor = CardBg,
                    focusedBorderColor = Teal, unfocusedBorderColor = CardBorder,
                    cursorColor = Teal
                )
            )
        }
        item { LazyRowChips(lang, cat) { cat = it } }
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = PortalBg),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEADFB8))
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(S.t(lang, "portal"), fontWeight = FontWeight.Bold, color = TealDark, fontSize = 13.sp)
                    Text(S.t(lang, "portalBody"), fontSize = 10.sp, color = Muted)
                    Spacer(Modifier.height(6.dp))
                    Button(onClick = { openUrl(ctx, "https://www.digital.gov.eg") }, colors = ButtonDefaults.buttonColors(containerColor = Teal)) {
                        Text(S.t(lang, "portalCta"), fontSize = 11.sp)
                    }
                }
            }
        }
        items(list) { s ->
            Card(
                Modifier.fillMaxWidth().clickable { onOpen(s) },
                colors = CardDefaults.cardColors(containerColor = CardBg),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder)
            ) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(s.name(lang), fontWeight = FontWeight.Bold, color = Ink, fontSize = 14.sp)
                        Text(Repo.categories.firstOrNull { it.id == s.category }?.name(lang) ?: "", fontSize = 10.sp, color = Muted)
                    }
                    Icon(Icons.Default.KeyboardArrowLeft, null, tint = Muted)
                }
            }
        }
        item { FooterCredit(lang) }
    }
}

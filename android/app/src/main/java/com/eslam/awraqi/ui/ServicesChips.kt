package com.eslam.awraqi.ui

import com.eslam.awraqi.theme.*
import androidx.compose.ui.graphics.Color

import com.eslam.awraqi.data.*

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.work.*

@Composable
fun LazyRowChips(lang: String, selected: String, onSelect: (String) -> Unit) {
    val cats = listOf(Category("all", "الكل", "All")) + Repo.categories
    androidx.compose.foundation.lazy.LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(cats) { c ->
            FilterChip(
                selected = selected == c.id,
                onClick = { onSelect(c.id) },
                label = { Text(c.name(lang), fontSize = 11.sp) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Teal, selectedLabelColor = Color.White,
                    labelColor = Muted
                )
            )
        }
    }
}

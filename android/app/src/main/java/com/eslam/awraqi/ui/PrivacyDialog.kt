package com.eslam.awraqi.ui

import com.eslam.awraqi.*

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.work.*

/** الشاشة الكاملة بقت في PrivacyScreen — الاسم هنا للتوافق مع نداءات App.kt. */
@Composable
fun PrivacyDialog(lang: String, onClose: () -> Unit) = PrivacyScreen(lang, onClose)

/* ===================== التطبيق ===================== */

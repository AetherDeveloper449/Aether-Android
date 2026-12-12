package com.aether.app

import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private enum class AppSection(val title: String, val symbol: String) {
    HOME("Home", "⌂"), SPACE("Space", "▦"), INTELLIGENCE("Intelligence", "✦"),
    CONTROL("Control", "☷"), SETTINGS("Settings", "⚙")
}

private data class HomeCard(
    val id: String, val title: String, val subtitle: String, val isVisible: Boolean = true
)

private val defaultHomeCards = listOf(
    HomeCard("workspace", "Your Space", "Everything starts here."),
    HomeCard("intelligence", "Intelligence", "Explore intelligent tools and assistance."),
    HomeCard("control", "Control", "Your connected controls in one place."),
    HomeCard("creator", "Creator", "Bring ideas and personal modules to life."),
    HomeCard("adaptive", "Adaptive Space", "A workspace that evolves with you.")
)

private const val HOME_LAYOUT_KEY = "aether.home.layout"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AetherApp(getSharedPreferences("aether_preferences", MODE_PRIVATE))
        }
    }
}

@Composable
fun AetherApp(preferences: SharedPreferences) {
    var selectedSection by remember { mutableStateOf(AppSection.HOME) }
    val cards = remember {
        mutableStateListOf<HomeCard>().apply { addAll(loadHomeCards(preferences)) }
    }

    fun saveCards() {
        val value = cards.joinToString("|") { it.id + ":" + it.isVisible.toString() }
        preferences.edit().putString(HOME_LAYOUT_KEY, value).apply()
    }
    fun toggleCard(id: String) {
        val index = cards.indexOfFirst { it.id == id }
        if (index >= 0) {
            cards[index] = cards[index].copy(isVisible = !cards[index].isVisible)
            saveCards()
        }
    }
    fun moveCard(from: Int, to: Int) {
        if (from !in cards.indices || to !in cards.indices) return
        val card = cards.removeAt(from)
        cards.add(to, card)
        saveCards()
    }
    fun resetCards() {
        cards.clear()
        cards.addAll(defaultHomeCards)
        saveCards()
    }

    MaterialTheme {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    AppSection.entries.forEach { section ->
                        NavigationBarItem(
                            selected = selectedSection == section,
                            onClick = { selectedSection = section },
                            icon = { Text(section.symbol, fontSize = 18.sp, fontWeight = FontWeight.Medium) },
                            label = { Text(section.title, maxLines = 1) }
                        )
                    }
                }
            }
        ) { innerPadding ->
            when (selectedSection) {
                AppSection.HOME -> HomeScreen(
                    cards.filter { it.isVisible }, cards, ::toggleCard, ::moveCard, ::resetCards,
                    Modifier.padding(innerPadding)
                )
                else -> PlaceholderScreen(selectedSection, Modifier.padding(innerPadding))
            }
        }
    }
}

@Composable
private fun HomeScreen(
    cards: List<HomeCard>,
    allCards: List<HomeCard>,
    onToggleCard: (String) -> Unit,
    onMoveCard: (Int, Int) -> Unit,
    onResetCards: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showingCustomization by remember { mutableStateOf(false) }
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("AETHER", style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
            Text("Welcome.", style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.SemiBold)
            Text("One platform. Multiple Possibilities.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Text("Your Home", style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold)
            TextButton(onClick = { showingCustomization = true }) { Text("Customize") }
        }
        cards.forEach { card ->
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                Column(Modifier.fillMaxWidth().padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(card.title, style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold)
                    Text(card.subtitle, style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
    if (showingCustomization) {
        HomeCustomizationDialog(allCards, { showingCustomization = false },
            onToggleCard, onMoveCard, onResetCards)
    }
}

@Composable
private fun HomeCustomizationDialog(
    cards: List<HomeCard>,
    onDismiss: () -> Unit,
    onToggleCard: (String) -> Unit,
    onMoveCard: (Int, Int) -> Unit,
    onResetCards: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Customize Home") },
        text = {
            Column(Modifier.heightIn(max = 420.dp).verticalScroll(rememberScrollState())) {
                Text("Show or hide cards and change their order.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(12.dp))
                cards.forEachIndexed { index, card ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(card.isVisible, { onToggleCard(card.id) })
                        Text(card.title, Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                        TextButton(
                            onClick = { onMoveCard(index, index - 1) },
                            enabled = index > 0,
                            contentPadding = PaddingValues(horizontal = 8.dp)
                        ) { Text("↑") }
                        TextButton(
                            onClick = { onMoveCard(index, index + 1) },
                            enabled = index < cards.lastIndex,
                            contentPadding = PaddingValues(horizontal = 8.dp)
                        ) { Text("↓") }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Done") } },
        dismissButton = { TextButton(onClick = onResetCards) { Text("Restore Defaults") } }
    )
}

@Composable
private fun PlaceholderScreen(section: AppSection, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text(section.title, style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Text("Coming soon.", style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

private fun loadHomeCards(preferences: SharedPreferences): List<HomeCard> {
    val saved = preferences.getString(HOME_LAYOUT_KEY, null) ?: return defaultHomeCards
    val entries = saved.split("|")
    val savedIds = entries.map { it.substringBefore(":") }
    val restored = entries.mapNotNull { entry ->
        val id = entry.substringBefore(":")
        val visible = entry.substringAfter(":", "true").toBoolean()
        defaultHomeCards.firstOrNull { it.id == id }?.copy(isVisible = visible)
    }
    return restored + defaultHomeCards.filter { it.id !in savedIds }
}
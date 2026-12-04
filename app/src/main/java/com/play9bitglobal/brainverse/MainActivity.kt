package com.play9bitglobal.brainverse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.content.Context

private val Night = Color(0xFF10172D)
private val Panel = Color(0xFF1B2744)
private val Lime = Color(0xFFC9F36A)
private val Cyan = Color(0xFF72E0DF)
private val Muted = Color(0xFFAAB5CC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("brainverse_native", Context.MODE_PRIVATE)
        setContent { BrainverseApp(prefs) }
    }
}

private data class World(val name: String, val subtitle: String, val icon: String, val color: Color)
private val worlds = listOf(
    World("Word Woods", "English & communication", "🌳", Color(0xFF4E9C78)),
    World("Math Mountain", "Math & logic", "⛰️", Color(0xFF6488D8)),
    World("Science Station", "Science & discovery", "🧪", Color(0xFF8B72D8)),
    World("Code City", "Programming basics", "💻", Color(0xFF3D9EAF)),
    World("Curious Galaxy", "General knowledge", "🌌", Color(0xFFB47AD5))
)

@Composable
private fun BrainverseApp(prefs: android.content.SharedPreferences) {
    var tab by remember { mutableStateOf(0) }
    var xp by remember { mutableIntStateOf(prefs.getInt("xp", 0)) }
    var coins by remember { mutableIntStateOf(prefs.getInt("coins", 0)) }
    var completed by remember { mutableIntStateOf(prefs.getInt("completed", 0)) }
    var selectedWorld by remember { mutableStateOf(worlds.first()) }
    var showLesson by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Lime, secondary = Cyan, background = Night, surface = Panel,
        onPrimary = Night, onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(
            containerColor = Night,
            bottomBar = {
                NavigationBar(containerColor = Panel, contentColor = Lime) {
                    NavigationBarItem(selected = tab == 0, onClick = { tab = 0 }, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") })
                    NavigationBarItem(selected = tab == 1, onClick = { tab = 1 }, icon = { Icon(Icons.Default.Explore, null) }, label = { Text("Worlds") })
                    NavigationBarItem(selected = tab == 2, onClick = { tab = 2 }, icon = { Icon(Icons.Default.EmojiEvents, null) }, label = { Text("Rewards") })
                    NavigationBarItem(selected = tab == 3, onClick = { tab = 3 }, icon = { Icon(Icons.Default.Person, null) }, label = { Text("Profile") })
                }
            }
        ) { padding ->
            if (showLesson) {
                LessonScreen(world = selectedWorld, onComplete = {
                    xp += 10; coins += 5; completed += 1
                    prefs.edit().putInt("xp", xp).putInt("coins", coins).putInt("completed", completed).apply()
                    showLesson = false
                }, onBack = { showLesson = false })
            } else {
                when (tab) {
                    0 -> HomeScreen(xp, coins, completed, onExplore = { tab = 1 })
                    1 -> WorldsScreen(onSelect = { selectedWorld = it; showLesson = true })
                    2 -> RewardsScreen(xp, coins, completed)
                    else -> ProfileScreen(xp, coins, completed)
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(xp: Int, coins: Int, completed: Int, onExplore: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), contentPadding = PaddingValues(top = 28.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Text("BRAINVERSE", color = Lime, fontSize = 13.sp, fontWeight = FontWeight.Black, letterSpacing = 3.sp)
            Text("Learn. Explore. Level Up.", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
            Text("Your next adventure starts here.", color = Muted, fontSize = 14.sp)
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard("⚡ XP", xp.toString(), Modifier.weight(1f))
                StatCard("🪙 Coins", coins.toString(), Modifier.weight(1f))
                StatCard("🎯 Lessons", completed.toString(), Modifier.weight(1f))
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("🌠 YOUR LEARNING JOURNEY", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text("Five worlds. Countless discoveries.", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                    Text("Learn new skills through short missions and earn rewards as you grow.", color = Muted)
                    Button(onClick = onExplore, colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = Night)) { Text("Explore worlds  →", fontWeight = FontWeight.Bold) }
                }
            }
        }
        item { Text("EXPLORE WORLDS", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold) }
        items(worlds.take(3)) { world -> WorldRow(world) { onExplore() } }
    }
}

@Composable
private fun WorldsScreen(onSelect: (World) -> Unit) {
    LazyColumn(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Text("Learning Worlds", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold); Text("Choose a world and begin a mission.", color = Muted) }
        items(worlds) { world -> WorldRow(world) { onSelect(world) } }
    }
}

@Composable
private fun WorldRow(world: World, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(54.dp).background(world.color.copy(alpha = .2f), RoundedCornerShape(15.dp)), contentAlignment = Alignment.Center) { Text(world.icon, fontSize = 27.sp) }
            Column(Modifier.weight(1f).padding(start = 14.dp)) { Text(world.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp); Text(world.subtitle, color = Muted, fontSize = 12.sp) }
            Icon(Icons.Default.ChevronRight, null, tint = Lime)
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(15.dp)) {
        Column(Modifier.padding(12.dp)) { Text(label, color = Muted, fontSize = 10.sp); Text(value, color = Lime, fontSize = 19.sp, fontWeight = FontWeight.ExtraBold) }
    }
}

@Composable
private fun LessonScreen(world: World, onComplete: () -> Unit, onBack: () -> Unit) {
    var answer by remember { mutableStateOf(-1) }
    val options = listOf("Explore and learn", "Ignore every clue", "Stop practising", "Skip the mission")
    Column(Modifier.fillMaxSize().padding(22.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        Text("← Back", color = Cyan, modifier = Modifier.clickable { onBack() })
        Text(world.icon + "  " + world.name, color = Lime, fontWeight = FontWeight.Bold)
        Text("Mission 01", color = Muted)
        Text("What is the best way to grow a new skill?", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        options.forEachIndexed { index, option ->
            Card(modifier = Modifier.fillMaxWidth().clickable { answer = index }, colors = CardDefaults.cardColors(containerColor = if (answer == index) Color(0xFF344B54) else Panel), shape = RoundedCornerShape(14.dp)) {
                Text(option, Modifier.padding(17.dp), color = Color.White)
            }
        }
        if (answer >= 0) Text(if (answer == 0) "Correct! Great explorer. 🌟" else "Good try! The best answer is to practise and explore.", color = Cyan, fontWeight = FontWeight.Bold)
        Spacer(Modifier.weight(1f))
        Button(onClick = onComplete, enabled = answer == 0, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = Night)) { Text("Complete mission · +10 XP") }
    }
}

@Composable
private fun RewardsScreen(xp: Int, coins: Int, completed: Int) {
    Column(Modifier.fillMaxSize().padding(22.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {
        Text("Rewards", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
        StatCard("⚡ Total XP", xp.toString(), Modifier.fillMaxWidth())
        StatCard("🪙 Coin balance", coins.toString(), Modifier.fillMaxWidth())
        StatCard("🏅 Missions completed", completed.toString(), Modifier.fillMaxWidth())
        Text("Keep learning to unlock more milestones and achievements.", color = Muted)
    }
}

@Composable
private fun ProfileScreen(xp: Int, coins: Int, completed: Int) {
    Column(Modifier.fillMaxSize().padding(22.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Explorer Profile", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
        Text("🧑‍🚀", fontSize = 58.sp)
        Text("Rising Explorer", color = Lime, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text("Publisher · Play9bit Global", color = Muted)
        Text("Level ${xp / 100 + 1}  ·  $xp XP  ·  $coins coins  ·  $completed lessons", color = Color.White)
    }
}

@Composable
private fun LessonPlaceholder() { }

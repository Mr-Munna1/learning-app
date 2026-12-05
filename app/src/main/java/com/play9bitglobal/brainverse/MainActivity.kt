package com.play9bitglobal.brainverse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import java.util.Calendar

private val Night = Color(0xFF0B1220)
private val Panel = Color(0xFF172338)
private val PanelSoft = Color(0xFF1D2C43)
private val Lime = Color(0xFFA3E635)
private val Teal = Color(0xFF38D6C5)
private val Muted = Color(0xFFA5B4C7)
private val White = Color(0xFFF4F7FB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Lime,
                    secondary = Teal,
                    background = Night,
                    surface = Panel,
                    onPrimary = Night,
                    onBackground = White,
                    onSurface = White
                )
            ) {
                BrainverseApp()
            }
        }
    }
}

private fun dayKeyAfter(days: Int): Int {
    val calendar = Calendar.getInstance()
    calendar.add(Calendar.DAY_OF_YEAR, days)
    return calendar.get(Calendar.YEAR) * 1000 + calendar.get(Calendar.DAY_OF_YEAR)
}

private fun localDayKeys(): Pair<Int, Int> {
    val today = Calendar.getInstance()
    val todayKey = today.get(Calendar.YEAR) * 1000 + today.get(Calendar.DAY_OF_YEAR)
    val yesterday = today.clone() as Calendar
    yesterday.add(Calendar.DAY_OF_YEAR, -1)
    val yesterdayKey = yesterday.get(Calendar.YEAR) * 1000 + yesterday.get(Calendar.DAY_OF_YEAR)
    return todayKey to yesterdayKey
}

private data class TabItem(val label: String, val icon: ImageVector)
private val tabs = listOf(
    TabItem("Home", Icons.Filled.Home),
    TabItem("Learn", Icons.Filled.MenuBook),
    TabItem("Code", Icons.Filled.Code),
    TabItem("Arena", Icons.Filled.EmojiEvents),
    TabItem("Profile", Icons.Filled.Person)
)

@Composable
private fun BrainverseApp() {
    val context = LocalContext.current
    val progressPrefs = remember { context.getSharedPreferences("brainverse_learning_progress", android.content.Context.MODE_PRIVATE) }
    var progress by remember { mutableStateOf(LearningProgress(
        completedLessonIds = progressPrefs.getStringSet("completed_lessons", emptySet())?.toSet() ?: emptySet(),
        totalXp = progressPrefs.getInt("total_xp", 0).coerceAtLeast(0)
    )) }
    var activityStreak by remember { mutableStateOf(ActivityStreak(
        lastActiveDayKey = progressPrefs.getInt("last_active_day_key", 0),
        currentStreak = progressPrefs.getInt("current_streak", 0).coerceAtLeast(0),
        bestStreak = progressPrefs.getInt("best_streak", 0).coerceAtLeast(0)
    )) }
    var revisionPlan by remember { mutableStateOf(RevisionPlan.fromStoredValues(
        progressPrefs.getStringSet("revision_entries", emptySet())?.toSet() ?: emptySet()
    )) }
    var showRevision by remember { mutableStateOf(false) }
    val completedIds = progress.completedLessonIds
    val totalXp = progress.totalXp
    var selectedCourse by remember { mutableStateOf<LearningCourse?>(null) }
    var selectedLessonIndex by remember { mutableIntStateOf(0) }
    var lessonOpen by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableIntStateOf(0) }
    Scaffold(
        containerColor = Night,
        bottomBar = {
            NavigationBar(containerColor = Panel, contentColor = White) {
                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label, fontSize = 10.sp) }
                    )
                }
            }
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            if (showRevision) {
                RevisionScreen(
                    plan = revisionPlan,
                    todayKey = localDayKeys().first,
                    onBack = { showRevision = false },
                    onOpenLesson = { lessonId ->
                        val match = learningCourses.firstNotNullOfOrNull { course ->
                            val index = course.lessons.indexOfFirst { it.id == lessonId }
                            if (index >= 0) course to index else null
                        }
                        if (match != null) {
                            selectedCourse = match.first
                            selectedLessonIndex = match.second
                            lessonOpen = true
                            selectedTab = 1
                            showRevision = false
                        }
                    }
                )
            } else when (selectedTab) {
                0 -> HomeScreen(
                    totalXp = totalXp,
                    completedCount = completedIds.size,
                    currentStreak = activityStreak.currentStreak,
                    revisionDueCount = revisionPlan.dueEntries(localDayKeys().first).size,
                    onReview = { showRevision = true },
                    onLearn = { selectedTab = 1 },
                    onCode = { selectedTab = 2 },
                    onArena = { selectedTab = 3 }
                )
                1 -> {
                    val course = selectedCourse
                    when {
                        course == null -> LearningHubScreen(completedIds) { selectedCourse = it }
                        lessonOpen -> LessonPlayerScreen(
                            course = course,
                            lesson = course.lessons[selectedLessonIndex],
                            isCompleted = completedIds.contains(course.lessons[selectedLessonIndex].id),
                            onBack = { lessonOpen = false },
                            onAnswer = { isCorrect ->
                                val dueDayKeys = listOf(1, 3, 7, 14, 30).map { dayKeyAfter(it) }
                                val updatedPlan = revisionPlan.recordAnswer(
                                    course.lessons[selectedLessonIndex].id,
                                    isCorrect,
                                    dueDayKeys
                                )
                                if (updatedPlan != revisionPlan) {
                                    revisionPlan = updatedPlan
                                    progressPrefs.edit().putStringSet("revision_entries", updatedPlan.toStoredValues()).apply()
                                }
                            },
                            onComplete = {
                                val lessonId = course.lessons[selectedLessonIndex].id
                                val updatedProgress = progress.completeLesson(lessonId)
                                if (updatedProgress != progress) {
                                    val (todayKey, yesterdayKey) = localDayKeys()
                                    val updatedStreak = activityStreak.recordActivity(todayKey, yesterdayKey)
                                    progress = updatedProgress
                                    activityStreak = updatedStreak
                                    progressPrefs.edit()
                                        .putStringSet("completed_lessons", updatedProgress.completedLessonIds)
                                        .putInt("total_xp", updatedProgress.totalXp)
                                        .putInt("last_active_day_key", updatedStreak.lastActiveDayKey)
                                        .putInt("current_streak", updatedStreak.currentStreak)
                                        .putInt("best_streak", updatedStreak.bestStreak)
                                        .apply()
                                }
                            }
                        )
                        else -> CourseDetailScreen(
                            course = course,
                            completedIds = completedIds,
                            onBack = { selectedCourse = null },
                            onOpenLesson = { selectedLessonIndex = it; lessonOpen = true }
                        )
                    }
                }
                2 -> CodeStudioScreen()
                3 -> ArenaScreen()
                else -> ProfileScreen(
                    completedCount = completedIds.size,
                    totalXp = totalXp,
                    currentStreak = activityStreak.currentStreak,
                    bestStreak = activityStreak.bestStreak
                )
            }
        }
    }
}


@Composable
private fun RevisionScreen(plan: RevisionPlan, todayKey: Int, onBack: () -> Unit, onOpenLesson: (String) -> Unit) {
    val due = plan.dueEntries(todayKey)
    val upcoming = plan.entries.values.filter { it.dueDayKey > todayKey }.sortedBy { it.dueDayKey }
    LazyColumn(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            OutlinedButton(onClick = onBack) { Text("Back to Home") }
            Text("Smart Revision", fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
            Text("Short reviews at spaced intervals help strengthen long-term memory.", color = Muted, fontSize = 12.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard(due.size.toString(), "Due now", Modifier.weight(1f))
                StatCard(plan.entries.size.toString(), "In revision plan", Modifier.weight(1f))
            }
        }
        if (due.isEmpty()) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("You're all caught up!", color = Lime, fontWeight = FontWeight.Bold)
                        Text("When you miss a quiz question, that lesson will appear here for a focused revision.", color = Muted, fontSize = 12.sp)
                    }
                }
            }
        } else {
            item { Text("READY TO REVIEW", color = Teal, fontSize = 10.sp, fontWeight = FontWeight.Bold) }
            items(due, key = { it.lessonId }) { entry ->
                val lesson = learningCourses.asSequence().flatMap { it.lessons.asSequence() }.firstOrNull { it.id == entry.lessonId }
                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                        Text(lesson?.title ?: entry.lessonId, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("Due now · ${entry.successfulReviews} successful review(s) · ${entry.intervalDays}-day interval", color = Muted, fontSize = 11.sp)
                        Button(onClick = { onOpenLesson(entry.lessonId) }, colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = Night)) {
                            Text("Start revision")
                        }
                    }
                }
            }
        }
        if (upcoming.isNotEmpty()) {
            item { Text("COMING UP", color = Teal, fontSize = 10.sp, fontWeight = FontWeight.Bold) }
            items(upcoming, key = { it.lessonId }) { entry ->
                val lesson = learningCourses.asSequence().flatMap { it.lessons.asSequence() }.firstOrNull { it.id == entry.lessonId }
                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.padding(14.dp)) {
                        Text(lesson?.title ?: entry.lessonId, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text("Scheduled · ${entry.intervalDays}-day interval", color = Muted, fontSize = 11.sp)
                    }
                }
            }
        }
        item { Spacer(Modifier.height(20.dp)) }
    }
}

@Composable
private fun HomeScreen(totalXp: Int, completedCount: Int, currentStreak: Int, revisionDueCount: Int, onReview: () -> Unit, onLearn: () -> Unit, onCode: () -> Unit, onArena: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(42.dp).clip(RoundedCornerShape(14.dp))
                        .background(Brush.linearGradient(listOf(Teal, Lime))),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = Night)
                }
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text("BRAINVERSE", fontWeight = FontWeight.Black, letterSpacing = 1.5.sp)
                    Text("PLAY9BIT GLOBAL", color = Muted, fontSize = 10.sp, letterSpacing = 1.8.sp)
                }
                Text("LEARN DAILY", color = Teal, fontSize = 9.sp, fontWeight = FontWeight.Bold)
            }
        }
        item {
            Card(
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = PanelSoft)
            ) {
                Box(
                    Modifier.fillMaxWidth()
                        .background(Brush.linearGradient(listOf(Color(0xFF193B50), Color(0xFF24354B), Color(0xFF263B30))))
                        .padding(22.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("YOUR NEXT CHAPTER STARTS HERE", color = Teal, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                        Text("Learn something.\nBuild something.", color = White, fontSize = 29.sp, lineHeight = 34.sp, fontWeight = FontWeight.ExtraBold)
                        Text("One curious step can change your future.", color = Muted, fontSize = 13.sp)
                        Button(onClick = onLearn, colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = Night)) {
                            Text("Explore learning", fontWeight = FontWeight.Bold)
                            Spacer(Modifier.width(6.dp))
                            Icon(Icons.Filled.PlayArrow, contentDescription = null)
                        }
                    }
                }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard(completedCount.toString(), "Lessons done", Modifier.weight(1f))
                StatCard("$totalXp XP", "Total XP", Modifier.weight(1f))
                StatCard("Level ${totalXp / 100 + 1}", "Your level", Modifier.weight(1f))
            }
        }
        item {
            StatCard("$currentStreak days", "Current learning streak", Modifier.fillMaxWidth())
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth().clickable(onClick = onReview),
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(20.dp)
            ) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("SMART REVISION", color = Teal, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Text(if (revisionDueCount == 0) "Keep your knowledge fresh" else "$revisionDueCount topics ready to revise", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        Text("Review at the right time to remember more", color = Muted, fontSize = 11.sp)
                    }
                    Text("OPEN  ›", color = Lime, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }
        }
        item {
            SectionHeading("PICK UP A NEW SKILL", "Explore")
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ActionCard("Code Studio", "Write and build", Icons.Filled.Code, Teal, Modifier.weight(1f), onCode)
                ActionCard("Brain Arena", "Challenge yourself", Icons.Filled.EmojiEvents, Lime, Modifier.weight(1f), onArena)
            }
        }
        item {
            SectionHeading("YOUR KNOWLEDGE UNIVERSE", "6 worlds")
        }
        items(worlds) { world ->
            WorldRow(world, onLearn)
        }
        item {
            Spacer(Modifier.height(8.dp))
            Text("Learn. Create. Compete. Become.", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(bottom = 18.dp))
        }
    }
}

private data class World(val title: String, val subtitle: String, val symbol: String, val color: Color)
private val worlds = listOf(
    World("Language World", "Speak, read and write with confidence", "文", Teal),
    World("Math Mountain", "Build logic from basics to advanced", "∑", Color(0xFFFBBF24)),
    World("Science Station", "Explore life, matter, energy and space", "⚛", Color(0xFF60A5FA)),
    World("Geography Globe", "Discover our planet and its people", "◎", Color(0xFF34D399)),
    World("Code City", "Learn programming by creating projects", "</>", Lime),
    World("Curious Galaxy", "History, inventions and general knowledge", "✦", Color(0xFFC4B5FD))
)

@Composable
private fun SectionHeading(title: String, action: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(title, color = White, fontWeight = FontWeight.Bold, fontSize = 13.sp, letterSpacing = 0.6.sp)
        Text(action, color = Teal, fontSize = 11.sp)
    }
}

@Composable
private fun StatCard(value: String, label: String, modifier: Modifier = Modifier) {
    Card(modifier, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(value, color = Lime, fontWeight = FontWeight.Bold, fontSize = 16.sp, maxLines = 1)
            Text(label, color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
private fun ActionCard(title: String, subtitle: String, icon: ImageVector, accent: Color, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(modifier.clickable(onClick = onClick), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
        Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(25.dp))
            Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
private fun WorldRow(world: World, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Panel),
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)
    ) {
        Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(44.dp).clip(RoundedCornerShape(14.dp)).background(world.color.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Text(world.symbol, color = world.color, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(world.title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(world.subtitle, color = Muted, fontSize = 11.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
            Icon(Icons.Filled.Explore, contentDescription = null, tint = Muted)
        }
    }
}

@Composable
private fun LearnScreen() {
    LazyColumn(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Text("Explore the universe", fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
            Text("Choose a world. Follow a path. Master a skill.", color = Muted, fontSize = 13.sp)
        }
        items(worlds) { world ->
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    Text(world.title, color = world.color, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    Text(world.subtitle, color = Muted, fontSize = 12.sp)
                    Text("Structured courses • Practice • Progress tracking", color = White, fontSize = 11.sp)
                }
            }
        }
    }
}

@Composable
private fun CodeStudioScreen() {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Code Studio", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
        Text("Your mobile-first space to learn programming and build real projects.", color = Muted, fontSize = 13.sp)
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Icon(Icons.Filled.Code, tint = Teal, contentDescription = null, modifier = Modifier.size(30.dp))
                Text("A professional coding workspace is coming in stages.", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text("The foundation will grow to include language courses, a multi-file editor, project workspace, terminal and safe execution engines.", color = Muted, fontSize = 12.sp)
            }
        }
        Text("Planned language paths", color = White, fontWeight = FontWeight.Bold)
        Text("Python  •  HTML  •  CSS  •  JavaScript  •  C  •  C++  •  Java  •  Kotlin  •  SQL  •  Dart  •  Go  •  Rust", color = Muted, fontSize = 13.sp, lineHeight = 21.sp)
    }
}

@Composable
private fun ArenaScreen() {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Brain Arena", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
        Text("Practice fairly. Improve consistently. Celebrate progress.", color = Muted, fontSize = 13.sp)
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Filled.EmojiEvents, tint = Lime, contentDescription = null, modifier = Modifier.size(30.dp))
                Text("Daily Brain Challenge", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Short challenges across science, maths, language and logic will live here.", color = Muted, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun ProfileScreen(completedCount: Int, totalXp: Int, currentStreak: Int, bestStreak: Int) {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Your profile", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
        Surface(shape = CircleShape, color = PanelSoft, modifier = Modifier.size(76.dp)) {
            Box(contentAlignment = Alignment.Center) {
                Icon(Icons.Filled.Person, contentDescription = null, tint = Teal, modifier = Modifier.size(38.dp))
            }
        }
        Text("Learner", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Text("Your learning journey, progress and achievements.", color = Muted, fontSize = 13.sp)
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                val learnerProgress = LearningProgress(totalXp = totalXp)
                Text("Learning passport", fontWeight = FontWeight.Bold)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("LEVEL ${learnerProgress.level}", color = Lime, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                    Text("$totalXp XP total", color = Teal, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
                LinearProgressIndicator(
                    progress = { learnerProgress.levelProgress },
                    modifier = Modifier.fillMaxWidth().height(8.dp),
                    color = Lime,
                    trackColor = PanelSoft
                )
                Text("${learnerProgress.xpIntoCurrentLevel}/${LearningProgress.XP_PER_LEVEL} XP in this level · ${learnerProgress.xpRemainingForNextLevel} XP to next level", color = Muted, fontSize = 11.sp)
                Text("Lessons completed: $completedCount\nProjects and assessed skills will be added in later stages.", color = Muted, fontSize = 12.sp, lineHeight = 19.sp)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard("$currentStreak days", "Current streak", Modifier.weight(1f))
                    StatCard("$bestStreak days", "Best streak", Modifier.weight(1f))
                }
                if (currentStreak == 0) {
                    Text("Complete a new lesson today to start your learning streak.", color = Muted, fontSize = 11.sp)
                }
            }
        }
    }
}

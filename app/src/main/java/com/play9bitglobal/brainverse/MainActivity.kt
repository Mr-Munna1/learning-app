package com.play9bitglobal.brainverse

import android.os.Bundle
import android.content.Context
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

private data class World(val name: String, val subtitle: String, val icon: String, val color: Color, val topics: List<String>)
private val worlds = listOf(
    World("Language World", "English, Hindi & communication", "🌳", Color(0xFF4E9C78), listOf("English", "Hindi", "Vocabulary", "Grammar", "Speaking & sentences", "Listening practice")),
    World("Math Mountain", "Math, logic & problem solving", "⛰️", Color(0xFF6488D8), listOf("Arithmetic", "Fractions", "Algebra", "Geometry", "Logic")),
    World("Science Station", "Physics, Chemistry, Biology & more", "🧪", Color(0xFF8B72D8), listOf("Physics", "Chemistry", "Biology", "Astronomy & Space", "Earth & Environment", "Human Body")),
    World("Geography Globe", "World geography & Indian geography", "🌍", Color(0xFF3D9EAF), listOf("Continents & Oceans", "Countries & Capitals", "India: States & Capitals", "Rivers & Lakes", "Mountains & Deserts", "Climate & Weather", "Maps, Directions & Latitudes")),
    World("Code City", "Programming & computer science", "💻", Color(0xFF3D9EAF), listOf("Computer Basics", "Algorithms", "Programming Logic", "Internet & Safety")),
    World("Curious Galaxy", "General knowledge & discovery", "🌌", Color(0xFFB47AD5), listOf("General Knowledge", "Inventions", "History & Culture"))
)

private data class QuizQuestion(val question: String, val options: List<String>, val answer: Int, val explanation: String)
private fun questionFor(world: String, topic: String): QuizQuestion = when (world) {
    "Science Station" -> when (topic) {
        "Physics" -> QuizQuestion("What is the SI unit of force?", listOf("Joule", "Newton", "Watt", "Pascal"), 1, "Force is measured in newtons (N), named after Isaac Newton.")
        "Chemistry" -> QuizQuestion("What is the chemical symbol for water?", listOf("CO₂", "O₂", "H₂O", "NaCl"), 2, "A water molecule contains two hydrogen atoms and one oxygen atom.")
        "Biology" -> QuizQuestion("Which part of a plant mainly absorbs water from soil?", listOf("Flower", "Roots", "Leaves", "Fruit"), 1, "Roots absorb water and minerals and help anchor the plant.")
        "Astronomy & Space" -> QuizQuestion("Which planet is known as the Red Planet?", listOf("Venus", "Mars", "Jupiter", "Mercury"), 1, "Iron-rich dust gives Mars its reddish appearance.")
        "Earth & Environment" -> QuizQuestion("Which gas do plants absorb during photosynthesis?", listOf("Oxygen", "Nitrogen", "Carbon dioxide", "Helium"), 2, "Plants use carbon dioxide, water and light to make sugars.")
        else -> QuizQuestion("Which organ pumps blood around the human body?", listOf("Lungs", "Brain", "Heart", "Kidneys"), 2, "The heart pumps blood through the circulatory system.")
    }
    "Geography Globe" -> when (topic) {
        "Continents & Oceans" -> QuizQuestion("Which is the largest ocean on Earth?", listOf("Atlantic", "Indian", "Arctic", "Pacific"), 3, "The Pacific Ocean is the largest and deepest ocean.")
        "Countries & Capitals" -> QuizQuestion("What is the capital of Japan?", listOf("Kyoto", "Tokyo", "Osaka", "Nagoya"), 1, "Tokyo is the capital of Japan.")
        "India: States & Capitals" -> QuizQuestion("What is the capital of West Bengal?", listOf("Siliguri", "Howrah", "Kolkata", "Durgapur"), 2, "Kolkata is the capital of West Bengal.")
        "Rivers & Lakes" -> QuizQuestion("Which river is often called the national river of India?", listOf("Yamuna", "Ganga", "Narmada", "Godavari"), 1, "The Ganga was declared India's national river in 2008.")
        "Mountains & Deserts" -> QuizQuestion("Which mountain range contains Mount Everest?", listOf("Alps", "Andes", "Himalayas", "Urals"), 2, "Mount Everest is in the Himalayan range.")
        "Climate & Weather" -> QuizQuestion("Which instrument measures temperature?", listOf("Barometer", "Thermometer", "Anemometer", "Compass"), 1, "A thermometer measures temperature.")
        else -> QuizQuestion("What does the Equator divide Earth into?", listOf("East and West", "Northern and Southern hemispheres", "Land and sea", "Day and night"), 1, "The Equator is an imaginary line dividing the Northern and Southern hemispheres.")
    }
    "Language World" -> when (topic) {
        "Hindi" -> QuizQuestion("Choose the Hindi meaning of 'Water'.", listOf("आग", "पानी", "हवा", "धरती"), 1, "Water in Hindi is पानी (paani).")
        "Vocabulary" -> QuizQuestion("What does 'curious' mean?", listOf("Eager to learn", "Very sleepy", "Angry", "Careless"), 0, "Curious means eager to know or learn something.")
        "Grammar" -> QuizQuestion("Which word is a noun in: 'The bright star shines'?", listOf("bright", "shines", "star", "the"), 2, "A noun names a person, place, thing or idea.")
        "Speaking & sentences" -> QuizQuestion("Choose the correct sentence.", listOf("She go to school.", "She goes to school.", "She going school.", "She gone school."), 1, "With 'she' in the simple present, use 'goes'.")
        "Listening practice" -> QuizQuestion("Which greeting is commonly used in the morning?", listOf("Good night", "Good morning", "Goodbye", "Good evening"), 1, "Good morning is a common morning greeting.")
        else -> QuizQuestion("Choose the correct English translation of 'Namaste'.", listOf("Goodbye", "Hello / Greetings", "Thank you", "Sorry"), 1, "Namaste is a respectful greeting.")
    }
    "Math Mountain" -> QuizQuestion("What is 12 × 8?", listOf("84", "92", "96", "108"), 2, "12 multiplied by 8 equals 96.")
    "Code City" -> QuizQuestion("What does CPU stand for?", listOf("Central Processing Unit", "Computer Personal Utility", "Core Program Use", "Central Power User"), 0, "CPU means Central Processing Unit.")
    else -> QuizQuestion("Which invention is used to observe very distant objects in space?", listOf("Microscope", "Telescope", "Periscope", "Thermometer"), 1, "A telescope collects light to observe distant objects.")
}

private fun questionBankFor(world: String, topic: String): List<QuizQuestion> {
    val first = questionFor(world, topic)
    val extras = when (world) {
        "Science Station" -> listOf(
            QuizQuestion("Why do scientists repeat an experiment?", listOf("To change the result", "To check that results are reliable", "To make it longer", "To avoid recording data"), 1, "Repeating tests helps check reliability and identify unusual results."),
            QuizQuestion("Which is the best habit during a science investigation?", listOf("Guess without observing", "Change many variables at once", "Record observations carefully", "Ignore unexpected results"), 2, "Careful records make an investigation easier to understand and repeat.")
        )
        "Geography Globe" -> listOf(
            QuizQuestion("Which tool helps you find direction on a map?", listOf("Thermometer", "Compass", "Microscope", "Stopwatch"), 1, "A compass shows direction and helps orient a map."),
            QuizQuestion("What is a map scale used for?", listOf("Showing distance on the ground", "Predicting rainfall", "Naming countries", "Measuring temperature"), 0, "A map scale relates map distance to real-world distance.")
        )
        "Language World" -> listOf(
            QuizQuestion("What is a good way to improve a new language?", listOf("Never practise", "Practise a little every day", "Only memorise one word", "Avoid listening"), 1, "Regular reading, listening, speaking and writing build language skills."),
            QuizQuestion("Which skill helps you understand spoken conversations?", listOf("Listening", "Drawing", "Measuring", "Coding"), 0, "Active listening helps you understand words, meaning and context.")
        )
        "Math Mountain" -> listOf(
            QuizQuestion("What should you do first when solving a word problem?", listOf("Ignore the question", "Understand what is being asked", "Guess an answer", "Skip the units"), 1, "Read carefully and identify the known information and what you need to find."),
            QuizQuestion("Which is a useful way to check a calculation?", listOf("Estimate or use the inverse operation", "Erase the working", "Change the numbers", "Avoid checking"), 0, "Estimation and inverse operations can help verify an answer.")
        )
        else -> listOf(
            QuizQuestion("What is the first step in solving a problem?", listOf("Understand the problem", "Skip the instructions", "Guess randomly", "Stop immediately"), 0, "Understand the goal before choosing a solution."),
            QuizQuestion("Why is practice useful when learning a new skill?", listOf("It builds understanding", "It removes all effort", "It replaces curiosity", "It prevents questions"), 0, "Practice strengthens memory and helps you apply what you learn.")
        )
    }
    return listOf(first) + extras
}

@Composable
private fun BrainverseApp(prefs: android.content.SharedPreferences) {
    var tab by remember { mutableIntStateOf(0) }
    var xp by remember { mutableIntStateOf(prefs.getInt("xp", 0)) }
    var coins by remember { mutableIntStateOf(prefs.getInt("coins", 0)) }
    var completed by remember { mutableIntStateOf(prefs.getInt("completed", 0)) }
    var selectedWorld by remember { mutableStateOf(worlds.first()) }
    var selectedTopic by remember { mutableStateOf("") }
    var showLesson by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = darkColorScheme(primary = Lime, secondary = Cyan, background = Night, surface = Panel, onPrimary = Night, onBackground = Color.White, onSurface = Color.White)) {
        Scaffold(containerColor = Night, bottomBar = {
            NavigationBar(containerColor = Panel, contentColor = Lime) {
                NavigationBarItem(selected = tab == 0, onClick = { tab = 0; showLesson = false }, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") })
                NavigationBarItem(selected = tab == 1, onClick = { tab = 1; showLesson = false }, icon = { Icon(Icons.Default.Explore, null) }, label = { Text("Worlds") })
                NavigationBarItem(selected = tab == 2, onClick = { tab = 2; showLesson = false }, icon = { Icon(Icons.Default.EmojiEvents, null) }, label = { Text("Rewards") })
                NavigationBarItem(selected = tab == 3, onClick = { tab = 3; showLesson = false }, icon = { Icon(Icons.Default.Person, null) }, label = { Text("Profile") })
            }
        }) { padding ->
            Box(Modifier.fillMaxSize().padding(padding)) {
                if (showLesson) {
                    LessonScreen(selectedWorld, selectedTopic, onComplete = {
                        xp += 10; coins += 5; completed += 1
                        prefs.edit().putInt("xp", xp).putInt("coins", coins).putInt("completed", completed).apply()
                        showLesson = false
                    }, onBack = { showLesson = false })
                } else when (tab) {
                    0 -> HomeScreen(xp, coins, completed, onExplore = { tab = 1 })
                    1 -> WorldsScreen(onSelect = { world, topic -> selectedWorld = world; selectedTopic = topic; showLesson = true })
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
        item { Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatCard("⚡ XP", xp.toString(), Modifier.weight(1f))
            StatCard("🪙 Coins", coins.toString(), Modifier.weight(1f))
            StatCard("🎯 Lessons", completed.toString(), Modifier.weight(1f))
        } }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("🌠 YOUR LEARNING JOURNEY", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text("Science, Geography, Languages & more.", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                    Text("Explore subjects through short lessons, challenges and rewards.", color = Muted)
                    Button(onClick = onExplore, colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = Night)) { Text("Explore worlds  →", fontWeight = FontWeight.Bold) }
                }
            }
        }
        item { Text("YOUR WORLDS", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold) }
        items(worlds) { world -> WorldRow(world) { onExplore() } }
    }
}

@Composable
private fun WorldsScreen(onSelect: (World, String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp), contentPadding = PaddingValues(bottom = 24.dp)) {
        item { Text("Learning Worlds", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold); Text("Choose a subject, then pick a chapter.", color = Muted) }
        items(worlds) { world ->
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(48.dp).background(world.color.copy(alpha = .2f), RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) { Text(world.icon, fontSize = 25.sp) }
                        Column(Modifier.weight(1f).padding(start = 12.dp)) {
                            Text(world.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text(world.subtitle, color = Muted, fontSize = 11.sp)
                        }
                    }
                    Text("CHAPTERS & TOPICS", color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    world.topics.forEach { topic ->
                        Row(Modifier.fillMaxWidth().clickable { onSelect(world, topic) }.padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("•  $topic", Modifier.weight(1f), color = Color.White, fontSize = 13.sp)
                            Icon(Icons.Default.ChevronRight, null, tint = Lime)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WorldRow(world: World, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(50.dp).background(world.color.copy(alpha = .2f), RoundedCornerShape(15.dp)), contentAlignment = Alignment.Center) { Text(world.icon, fontSize = 25.sp) }
            Column(Modifier.weight(1f).padding(start = 13.dp)) { Text(world.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp); Text(world.subtitle, color = Muted, fontSize = 11.sp) }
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
private fun LessonScreen(world: World, topic: String, onComplete: () -> Unit, onBack: () -> Unit) {
    val questions = remember(world.name, topic) { questionBankFor(world.name, topic) }
    var questionIndex by remember(world.name, topic) { mutableIntStateOf(0) }
    var answer by remember(world.name, topic) { mutableIntStateOf(-1) }
    val question = questions[questionIndex]
    Column(Modifier.fillMaxSize().padding(22.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {
        Text("← Back to topics", color = Cyan, modifier = Modifier.clickable { onBack() })
        Text(world.icon + "  " + world.name, color = Lime, fontWeight = FontWeight.Bold)
        Text(topic.uppercase(), color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        val guide = remember(world.name, topic) { chapterGuide(world.name, topic) }
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(14.dp)) {
            Column(Modifier.padding(13.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text("WHAT YOU WILL LEARN", color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Text(guide.overview, color = Color.White, fontSize = 12.sp)
                Text(guide.keyPoints.joinToString("  •  "), color = Muted, fontSize = 10.sp, lineHeight = 15.sp)
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("QUESTION ${questionIndex + 1} OF ${questions.size}", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text("Progress: ${questionIndex + 1}/${questions.size}", color = Muted, fontSize = 11.sp)
        }
        LinearProgressIndicator(progress = { (questionIndex + 1).toFloat() / questions.size }, modifier = Modifier.fillMaxWidth(), color = Lime, trackColor = Panel)
        Text(question.question, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        question.options.forEachIndexed { index, option ->
            Card(modifier = Modifier.fillMaxWidth().clickable { if (answer == -1) answer = index }, colors = CardDefaults.cardColors(containerColor = when { answer == index && answer == question.answer -> Color(0xFF285747); answer == index -> Color(0xFF633D50); else -> Panel }), shape = RoundedCornerShape(14.dp)) {
                Text(option, Modifier.padding(16.dp), color = Color.White)
            }
        }
        if (answer >= 0) {
            Text(if (answer == question.answer) "Correct! Great explorer. 🌟" else "Not quite. Read the hint and try again.", color = Cyan, fontWeight = FontWeight.Bold)
            Text(question.explanation, color = Muted, fontSize = 13.sp)
            if (answer != question.answer) {
                OutlinedButton(
                    onClick = { answer = -1 },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Cyan)
                ) { Text("Try again") }
            }
        }
        Spacer(Modifier.weight(1f))
        if (questionIndex < questions.lastIndex) {
            Button(onClick = { questionIndex += 1; answer = -1 }, enabled = answer == question.answer, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = Night)) { Text("Next question  →") }
        } else {
            Button(onClick = onComplete, enabled = answer == question.answer, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = Night)) { Text("Complete lesson · +10 XP · +5 coins") }
        }
    }
}

@Composable
private fun RewardsScreen(xp: Int, coins: Int, completed: Int) {
    Column(Modifier.fillMaxSize().padding(22.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {
        Text("Rewards", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
        StatCard("⚡ Total XP", xp.toString(), Modifier.fillMaxWidth())
        StatCard("🪙 Coin balance", coins.toString(), Modifier.fillMaxWidth())
        StatCard("🏅 Lessons completed", completed.toString(), Modifier.fillMaxWidth())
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
        Text("Subjects: Languages · Science · Geography · Maths · Coding", color = Muted, fontSize = 12.sp)
    }
}

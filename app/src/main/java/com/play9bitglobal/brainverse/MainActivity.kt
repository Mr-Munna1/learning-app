package com.play9bitglobal.brainverse

import android.os.Bundle
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.border
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image

private val Night = Color(0xFF0B1220)
private val Panel = Color(0xFF172338)
private val Lime = Color(0xFFA3E635)
private val Cyan = Color(0xFF38D6C5)
private val Muted = Color(0xFFA5B4C7)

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
    World("Code City", "Learn coding languages, tools & tech skills", "💻", Color(0xFF3D9EAF), listOf("Computer Basics", "Programming Logic & Algorithms", "Python", "C Programming", "C++", "Java", "Kotlin (Android Apps)", "JavaScript", "HTML", "CSS", "SQL & Databases", "C# & .NET", "Swift (iOS)", "Dart & Flutter", "PHP", "Ruby", "Go", "Rust", "R for Data Science", "Bash & Command Line", "Git & GitHub", "Data Structures", "Web Development", "Android App Development", "Game Development", "AI & Machine Learning", "Cybersecurity Basics", "Internet & Digital Safety")),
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
    "Code City" -> when (topic) {
        "Python" -> QuizQuestion("Which symbol starts a comment in Python?", listOf("//", "#", "/*", "<!--"), 1, "A # begins a single-line comment in Python.")
        "C Programming" -> QuizQuestion("Which function is the usual entry point of a C program?", listOf("start()", "main()", "run()", "begin()"), 1, "Execution of a standard C program begins in main().")
        "C++" -> QuizQuestion("Which stream is commonly used to print output in C++?", listOf("cin", "cout", "print", "echo"), 1, "cout writes output to the standard output stream.")
        "Java" -> QuizQuestion("Which keyword is used to create a class in Java?", listOf("define", "class", "struct", "object"), 1, "The class keyword declares a class in Java.")
        "Kotlin (Android Apps)" -> QuizQuestion("Which keyword declares a read-only variable in Kotlin?", listOf("var", "let", "val", "const"), 2, "val declares a read-only reference; var is reassignable.")
        "JavaScript" -> QuizQuestion("Which keyword declares a block-scoped variable that can be reassigned?", listOf("let", "static", "define", "dim"), 0, "let declares a block-scoped variable that can be reassigned.")
        "HTML" -> QuizQuestion("Which HTML tag creates a hyperlink?", listOf("<p>", "<a>", "<img>", "<h1>"), 1, "The anchor tag <a> creates hyperlinks.")
        "CSS" -> QuizQuestion("Which CSS property changes text colour?", listOf("font-style", "background", "color", "text-size"), 2, "The color property sets an element’s text colour.")
        "SQL & Databases" -> QuizQuestion("Which SQL command reads data from a table?", listOf("SELECT", "DELETE", "DROP", "UPDATE"), 0, "SELECT retrieves rows from database tables.")
        "Git & GitHub" -> QuizQuestion("Which Git command records staged changes in a commit?", listOf("git push", "git commit", "git pull", "git status"), 1, "git commit creates a commit from staged changes.")
        else -> QuizQuestion("What does CPU stand for?", listOf("Central Processing Unit", "Computer Personal Utility", "Core Program Use", "Central Power User"), 0, "CPU means Central Processing Unit.")
    }
    else -> QuizQuestion("Which invention is used to observe very distant objects in space?", listOf("Microscope", "Telescope", "Periscope", "Thermometer"), 1, "A telescope collects light to observe distant objects.")
}

private fun questionBankFor(world: String, topic: String): List<QuizQuestion> {
    val first = questionFor(world, topic)
    val extras = when (world) {
        "Science Station" -> when (topic) {
            "Physics" -> listOf(
                QuizQuestion("Which force pulls objects towards Earth?", listOf("Friction", "Gravity", "Magnetism", "Buoyancy"), 1, "Gravity attracts objects with mass towards one another."),
                QuizQuestion("What is the SI unit of electric current?", listOf("Volt", "Ohm", "Ampere", "Watt"), 2, "Electric current is measured in amperes (A).")
            )
            "Chemistry" -> listOf(
                QuizQuestion("A substance with a pH below 7 is usually what?", listOf("Acidic", "Neutral", "Alkaline", "Metallic"), 0, "Acids have a pH below 7; pure water is about pH 7."),
                QuizQuestion("Which state of matter has a fixed shape and volume?", listOf("Gas", "Liquid", "Solid", "Plasma"), 2, "A solid keeps its own shape and volume.")
            )
            "Biology" -> listOf(
                QuizQuestion("Which cell structure contains most genetic material?", listOf("Nucleus", "Cell wall", "Vacuole", "Cytoplasm"), 0, "In eukaryotic cells, most DNA is stored in the nucleus."),
                QuizQuestion("What is the process by which plants make food using light?", listOf("Respiration", "Photosynthesis", "Digestion", "Evaporation"), 1, "Photosynthesis uses light energy to make sugars from carbon dioxide and water.")
            )
            "Astronomy & Space" -> listOf(
                QuizQuestion("What is the name of the star at the centre of our solar system?", listOf("Sirius", "Polaris", "The Sun", "Vega"), 2, "Earth and the other planets in our solar system orbit the Sun."),
                QuizQuestion("Which planet has the most prominent ring system?", listOf("Saturn", "Mercury", "Earth", "Mars"), 0, "Saturn is famous for its wide and bright rings.")
            )
            "Earth & Environment" -> listOf(
                QuizQuestion("Which action helps reduce household waste?", listOf("Burning plastic", "Reusing and recycling", "Dumping waste in rivers", "Using more single-use items"), 1, "Reusing items and recycling suitable materials reduce waste sent to landfills."),
                QuizQuestion("What is the main source of energy driving Earth's weather?", listOf("The Moon", "The Sun", "Earth's core", "Ocean tides"), 1, "Uneven heating from the Sun drives winds and much of the water cycle.")
            )
            else -> listOf(
                QuizQuestion("Which organs help you breathe by taking oxygen into the body?", listOf("Kidneys", "Lungs", "Stomach", "Liver"), 1, "The lungs bring oxygen into the blood and remove carbon dioxide."),
                QuizQuestion("Which part of blood carries oxygen?", listOf("Platelets", "Red blood cells", "Plasma only", "White blood cells"), 1, "Haemoglobin in red blood cells binds and transports oxygen.")
            )
        }
        "Geography Globe" -> when (topic) {
            "Continents & Oceans" -> listOf(
                QuizQuestion("Which continent is the Sahara Desert located in?", listOf("Asia", "Africa", "Europe", "South America"), 1, "The Sahara stretches across northern Africa."),
                QuizQuestion("Which ocean lies between Africa, Asia and Australia?", listOf("Arctic", "Atlantic", "Indian", "Southern"), 2, "The Indian Ocean is bordered by eastern Africa, southern Asia and western Australia.")
            )
            "Countries & Capitals" -> listOf(
                QuizQuestion("What is the capital of Australia?", listOf("Sydney", "Melbourne", "Canberra", "Perth"), 2, "Canberra is Australia's capital city."),
                QuizQuestion("What is the capital of France?", listOf("Rome", "Madrid", "Paris", "Lisbon"), 2, "Paris is the capital of France.")
            )
            "India: States & Capitals" -> listOf(
                QuizQuestion("What is the capital of Assam?", listOf("Guwahati", "Dispur", "Shillong", "Imphal"), 1, "Dispur is the capital of Assam."),
                QuizQuestion("What is the capital of Rajasthan?", listOf("Jodhpur", "Udaipur", "Jaipur", "Kota"), 2, "Jaipur is the capital of Rajasthan.")
            )
            "Rivers & Lakes" -> listOf(
                QuizQuestion("Which river flows through Egypt?", listOf("Nile", "Amazon", "Danube", "Thames"), 0, "The Nile flows north through Egypt to the Mediterranean Sea."),
                QuizQuestion("Which is the largest freshwater lake by surface area?", listOf("Lake Superior", "Lake Victoria", "Lake Baikal", "Lake Erie"), 0, "Lake Superior is the largest freshwater lake by surface area.")
            )
            "Mountains & Deserts" -> listOf(
                QuizQuestion("Which is the highest mountain above sea level?", listOf("K2", "Mount Everest", "Kangchenjunga", "Makalu"), 1, "Mount Everest is the world's highest mountain above sea level."),
                QuizQuestion("The Thar Desert is mainly located in which Indian state?", listOf("Kerala", "Rajasthan", "Assam", "Bihar"), 1, "Much of the Thar Desert lies in Rajasthan.")
            )
            "Climate & Weather" -> listOf(
                QuizQuestion("What causes day and night on Earth?", listOf("Earth's rotation", "Earth's revolution around the Sun", "The Moon's orbit", "Cloud movement"), 0, "Earth's rotation makes different parts face towards or away from the Sun."),
                QuizQuestion("Which instrument measures air pressure?", listOf("Rain gauge", "Barometer", "Thermometer", "Wind vane"), 1, "A barometer measures atmospheric pressure.")
            )
            else -> listOf(
                QuizQuestion("Which direction is usually at the top of a standard north-up map?", listOf("South", "East", "North", "West"), 2, "Most standard maps place north at the top."),
                QuizQuestion("Lines of latitude measure distance north or south of which line?", listOf("Prime Meridian", "Equator", "International Date Line", "Tropic of Capricorn"), 1, "Latitude is measured north or south of the Equator.")
            )
        }
        "Language World" -> when (topic) {
            "English" -> listOf(
                QuizQuestion("Choose the correct plural of 'child'.", listOf("Childs", "Children", "Childes", "Childrens"), 1, "The plural form of child is children."),
                QuizQuestion("Choose the correct sentence.", listOf("They is ready.", "They are ready.", "They am ready.", "They be ready."), 1, "Use 'are' with the subject 'they'.")
            )
            "Hindi" -> listOf(
                QuizQuestion("'धन्यवाद' का अर्थ क्या है?", listOf("नमस्ते", "धन्यवाद / Thank you", "अलविदा", "माफ़ कीजिए"), 1, "धन्यवाद का अर्थ है Thank you."),
                QuizQuestion("'विद्यालय' का समानार्थी शब्द कौन सा है?", listOf("अस्पताल", "स्कूल", "बाज़ार", "घर"), 1, "विद्यालय का सामान्य समानार्थी शब्द स्कूल है.")
            )
            "Vocabulary" -> listOf(
                QuizQuestion("Which word is closest in meaning to 'rapid'?", listOf("Slow", "Fast", "Quiet", "Weak"), 1, "Rapid means very fast or quick."),
                QuizQuestion("What is the opposite of 'ancient'?", listOf("Old", "Historic", "Modern", "Past"), 2, "Modern is the opposite of ancient.")
            )
            "Grammar" -> listOf(
                QuizQuestion("Which word is a verb in 'Birds fly high'?", listOf("Birds", "fly", "high", "the"), 1, "A verb expresses an action or state; fly is the action."),
                QuizQuestion("Which article correctly completes: '___ apple a day'?", listOf("A", "An", "Thee", "No article"), 1, "Use 'an' before a vowel sound, as in 'an apple'.")
            )
            "Speaking & sentences" -> listOf(
                QuizQuestion("Which is a polite way to ask for help?", listOf("Help me now!", "Could you please help me?", "You must help.", "Do it."), 1, "Could you please…? is a polite request."),
                QuizQuestion("Which response fits 'How are you?'", listOf("I am fine, thank you.", "It is a pencil.", "At 5 o'clock.", "Blue is nice."), 0, "I am fine, thank you is a natural response.")
            )
            else -> listOf(
                QuizQuestion("Which action best improves listening comprehension?", listOf("Interrupt constantly", "Listen for key words and meaning", "Ignore the speaker", "Only watch the clock"), 1, "Listening for key words and context helps you understand spoken messages."),
                QuizQuestion("If you do not understand a speaker, what is a polite response?", listOf("Be quiet!", "Could you repeat that, please?", "Go away.", "Never mind."), 1, "Asking someone to repeat politely helps avoid misunderstanding.")
            )
        }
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
                NavigationBarItem(selected = tab == 2, onClick = { tab = 2; showLesson = false }, icon = { Icon(Icons.Default.Code, null) }, label = { Text("Code Lab") })
                NavigationBarItem(selected = tab == 3, onClick = { tab = 3; showLesson = false }, icon = { Icon(Icons.Default.EmojiEvents, null) }, label = { Text("Rewards") })
                NavigationBarItem(selected = tab == 4, onClick = { tab = 4; showLesson = false }, icon = { Icon(Icons.Default.Person, null) }, label = { Text("Profile") })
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
                    2 -> CodeLabScreen()
                    3 -> RewardsScreen(xp, coins, completed)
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
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Image(painter = painterResource(R.drawable.ic_brainverse), contentDescription = "BRAINVERSE logo", modifier = Modifier.size(58.dp))
                Column {
                    Text("BRAINVERSE", color = Lime, fontSize = 16.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                    Text("A smarter way to grow.", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                }
            }
            Text("Big ideas. Small steps. Skills for every age.", color = Muted, fontSize = 13.sp)
        }
        item { Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatCard("⚡ XP", xp.toString(), Modifier.weight(1f))
            StatCard("🪙 Coins", coins.toString(), Modifier.weight(1f))
            StatCard("🎯 Lessons", completed.toString(), Modifier.weight(1f))
        } }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.Transparent), shape = RoundedCornerShape(26.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.background(Brush.linearGradient(listOf(Color(0xFF203B55), Color(0xFF26345B), Color(0xFF174A50))), RoundedCornerShape(26.dp)).padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("✦  YOUR NEXT CHAPTER STARTS HERE", color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.2.sp)
                    Text("Curiosity has no age limit.", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 30.sp)
                    Text("Build real-world knowledge with bite-sized lessons in science, geography, maths, languages and coding.", color = Color(0xFFD4E0EE), fontSize = 13.sp, lineHeight = 19.sp)
                    Button(onClick = onExplore, shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = Night)) { Text("Explore learning worlds  →", fontWeight = FontWeight.ExtraBold) }
                }
            }
        }
        item { Text("FIND YOUR NEXT INTEREST", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = .6.sp) }
        items(worlds) { world -> WorldRow(world) { onExplore() } }
    }
}

@Composable
private fun WorldsScreen(onSelect: (World, String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp), contentPadding = PaddingValues(bottom = 24.dp)) {
        item { Text("Learning Worlds", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold); Text("Choose a subject, then pick a chapter.", color = Muted) }
        items(worlds) { world ->
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth().border(1.dp, Color.White.copy(alpha = .07f), RoundedCornerShape(20.dp))) {
                Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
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
    Card(modifier = Modifier.fillMaxWidth().border(1.dp, Color.White.copy(alpha = .07f), RoundedCornerShape(20.dp)).clickable(onClick = onClick), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp)) {
        Row(Modifier.padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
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
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {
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
        Text("Correct answers: ${questionIndex + if (answer == question.answer) 1 else 0} / ${questions.size}", color = Lime, fontSize = 12.sp, fontWeight = FontWeight.Bold)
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

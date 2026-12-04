package com.play9bitglobal.brainverse

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chaquo.python.Python
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private val editorBg = Color(0xFF0B1220)
private val editorPanel = Color(0xFF172338)
private val editorMint = Color(0xFF38D6C5)
private val editorLime = Color(0xFFA3E635)
private val editorMuted = Color(0xFFA5B4C7)

private val codeLanguages = listOf("Python", "HTML", "CSS", "JavaScript", "C", "C++", "Java", "Kotlin", "SQL", "Dart", "PHP", "Go", "Rust", "C#")

private fun starterCode(language: String): String = when (language) {
    "Python" -> "# Your first Python program\nname = \"Learner\"\nprint(f\"Hello, {name}!\")\n"
    "HTML" -> "<!DOCTYPE html>\n<html lang=\"en\">\n<head>\n  <meta charset=\"UTF-8\">\n  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n  <title>My first page</title>\n</head>\n<body>\n  <h1>Hello, world!</h1>\n  <p>I am learning HTML.</p>\n</body>\n</html>\n"
    "CSS" -> "/* Style your web page */\nbody {\n  font-family: Arial, sans-serif;\n  background: #101827;\n  color: white;\n  padding: 24px;\n}\nh1 { color: #38d6c5; }\n"
    "JavaScript" -> "const learner = \"Explorer\";\nconsole.log(`Hello, \${learner}!`);\n"
    "C" -> "#include <stdio.h>\n\nint main(void) {\n    printf(\"Hello, world!\\n\");\n    return 0;\n}\n"
    "C++" -> "#include <iostream>\nusing namespace std;\n\nint main() {\n    cout << \"Hello, world!\" << endl;\n    return 0;\n}\n"
    "Java" -> "public class Main {\n    public static void main(String[] args) {\n        System.out.println(\"Hello, world!\");\n    }\n}\n"
    "Kotlin" -> "fun main() {\n    println(\"Hello, world!\")\n}\n"
    "SQL" -> "-- Read rows from a table\nSELECT name, age\nFROM students\nWHERE age >= 18\nORDER BY name;\n"
    "Dart" -> "void main() {\n  final learner = 'Explorer';\n  print('Hello, \$learner!');\n}\n"
    "PHP" -> "<?php\n\$name = 'Explorer';\necho \"Hello, \\$name!\";\n?>\n"
    "Go" -> "package main\nimport \"fmt\"\nfunc main() {\n    fmt.Println(\"Hello, world!\")\n}\n"
    "Rust" -> "fn main() {\n    println!(\"Hello, world!\");\n}\n"
    else -> "using System;\nclass Program {\n    static void Main() {\n        Console.WriteLine(\"Hello, world!\");\n    }\n}\n"
}

private fun fileExtension(language: String) = when (language) {
    "Python" -> "py"; "HTML" -> "html"; "CSS" -> "css"; "JavaScript" -> "js"
    "C" -> "c"; "C++" -> "cpp"; "Java" -> "java"; "Kotlin" -> "kt"
    "SQL" -> "sql"; "Dart" -> "dart"; "PHP" -> "php"; "Go" -> "go"
    "Rust" -> "rs"; else -> "cs"
}

private fun courseSteps(language: String): List<String> = when (language) {
    "Python" -> listOf("Setup: Python kya hai, interpreter aur .py file samjho.", "Syntax: print(), comments, indentation aur statements.", "Variables & data types: int, float, str, bool; input() aur type conversion.", "Conditions & loops: if/elif/else, for, while, break.", "Collections: list, tuple, set aur dictionary.", "Functions & modules: def, parameters, return, import.", "Files & errors: read/write, try/except aur debugging.", "Projects: calculator, quiz app, expense tracker.")
    "HTML" -> listOf("Setup: HTML file banao aur browser mein open karo.", "Document structure: doctype, html, head, body, title.", "Text & links: headings, paragraphs, lists, anchors.", "Media & forms: images, audio, inputs, labels, buttons.", "Semantic HTML: header, nav, main, section, article, footer.", "Accessibility: alt text, labels aur meaningful structure.", "Project: responsive personal portfolio ka page banao.")
    "CSS" -> listOf("Setup: style.css banao aur HTML se link karo.", "Selectors: element, class, id, grouping aur specificity.", "Values: colours, units, typography, backgrounds.", "Box model: margin, border, padding, width.", "Layout: display, Flexbox, Grid, positioning.", "Responsive design: media queries aur mobile-first layout.", "Polish: transitions, focus states aur reusable variables.", "Project: mobile-friendly landing page style karo.")
    "JavaScript" -> listOf("Setup: script.js ko HTML se connect karo.", "Basics: let, const, strings, numbers, booleans.", "Logic: operators, conditions aur loops.", "Functions, arrays, objects aur scope.", "DOM: elements select/update aur event listeners.", "Async: promises, async/await aur fetch basics.", "Project: interactive to-do list banao.")
    "C" -> listOf("Setup: compiler, source file aur compile/run cycle samjho.", "Program structure: headers, main() aur statements.", "Variables, data types, constants aur printf/scanf.", "Operators, if/else, switch aur loops.", "Functions, scope aur recursion.", "Arrays, strings aur pointers.", "Structs, files aur debugging.", "Project: menu-based marks calculator.")
    "C++" -> listOf("Setup: C++ compiler aur .cpp file.", "Basics: main(), cout, cin, variables aur types.", "Conditions, loops aur functions.", "References, pointers aur memory basics.", "Arrays, strings, vectors and maps.", "Classes, objects, constructors and inheritance.", "STL algorithms and file handling.", "Project: console-based library manager.")
    "Java" -> listOf("Setup: JDK, JVM, source file and compilation.", "Syntax: class, main(), variables and primitive types.", "Conditions, loops, methods and arrays.", "OOP: classes, objects, constructors, encapsulation.", "Inheritance, interfaces and polymorphism.", "Exceptions, collections and generics.", "Packages, files and debugging.", "Project: student record manager.")
    "Kotlin" -> listOf("Setup: Kotlin/JVM, Kotlin files and Android Studio overview.", "Syntax: fun main(), val, var and type inference.", "Null safety, strings, ranges and control flow.", "Functions, lambdas and collections.", "Classes, data classes, objects and interfaces.", "Coroutines and basic asynchronous work.", "Android basics: Activity, Compose UI and state.", "Project: simple Android task list.")
    "SQL" -> listOf("Setup: database, table, rows and columns samjho.", "Read data: SELECT, FROM, WHERE and ORDER BY.", "Filter: AND, OR, IN, BETWEEN, LIKE and NULL.", "Change data: INSERT, UPDATE and DELETE.", "Aggregate: COUNT, SUM, AVG, GROUP BY and HAVING.", "Relationships: primary keys, foreign keys and JOIN.", "Design: normalization, indexes and transactions.", "Project: student database queries.")
    else -> listOf("Setup: language runtime, compiler or SDK install karna seekho.", "Syntax: program structure, variables and data types.", "Control flow: conditions, loops and functions.", "Collections: arrays, lists, maps and iteration.", "Build reusable code with modules and packages.", "Debugging, errors, testing and code quality.", "Learn the language's object-oriented or functional features.", "Project: small practical app and version-control workflow.")
}

@Composable
internal fun CodeLabScreen() {
    var language by remember { mutableStateOf("Python") }
    var code by remember { mutableStateOf(starterCode("Python")) }
    var output by remember { mutableStateOf("Python code run karke output yahan dekho.") }
    var notice by remember { mutableStateOf("Workspace ready · Choose a language to begin.") }
    var isRunning by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf("Editor") }
    var expandedStep by remember { mutableIntStateOf(0) }
    val clipboard = LocalClipboardManager.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    LaunchedEffect(language) {
        code = starterCode(language)
        output = if (language == "Python") "Run dabao aur apna pehla program execute karo." else "$language editor ready. Is language ka runtime abhi available nahi hai."
        notice = "$language workspace opened."
        expandedStep = 0
    }

    Column(
        Modifier.fillMaxSize().background(editorBg).verticalScroll(rememberScrollState()).padding(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(13.dp)
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text("BRAINVERSE  /  CODE", color = editorMint, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.5.sp)
                Text("Code Studio", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold)
                Text("Learn it. Write it. Build it.", color = editorMuted, fontSize = 12.sp)
            }
            Surface(color = Color(0xFF20364A), shape = RoundedCornerShape(12.dp)) {
                Text("IDE", Modifier.padding(horizontal = 13.dp, vertical = 9.dp), color = editorMint, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }

        Card(colors = CardDefaults.cardColors(containerColor = editorPanel), shape = RoundedCornerShape(16.dp)) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Text("CHOOSE YOUR LANGUAGE", color = editorMint, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
                Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    codeLanguages.forEach { item ->
                        FilterChip(
                            selected = language == item,
                            onClick = { language = item },
                            label = { Text(item, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = editorLime, selectedLabelColor = editorBg, labelColor = Color.White)
                        )
                    }
                }
            }
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Editor", "Learn").forEach { tab ->
                FilterChip(
                    selected = selectedTab == tab,
                    onClick = { selectedTab = tab },
                    label = { Text(if (tab == "Learn") "📚 Learn $language" else "⌨ Editor") },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = editorMint, selectedLabelColor = editorBg, labelColor = Color.White)
                )
            }
        }

        if (selectedTab == "Learn") {
            Card(colors = CardDefaults.cardColors(containerColor = editorPanel), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("$language COMPLETE COURSE", color = editorLime, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                    Text("Beginner → Practical projects", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 19.sp)
                    Text("Har chapter ko order mein padho. Setup se shuru karke real project tak jao.", color = editorMuted, fontSize = 12.sp)
                    courseSteps(language).forEachIndexed { index, step ->
                        Card(
                            onClick = { expandedStep = if (expandedStep == index) -1 else index },
                            colors = CardDefaults.cardColors(containerColor = if (expandedStep == index) Color(0xFF263B55) else Color(0xFF101B2B)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(Modifier.fillMaxWidth().padding(13.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                                Text("CHAPTER ${index + 1}", color = editorMint, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                Text(step.substringAfter(": "), color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                                if (expandedStep == index) {
                                    Text(step, color = editorMuted, fontSize = 12.sp)
                                    Text("Study this concept, write a small example in Editor, then test what you learned.", color = editorLime, fontSize = 11.sp)
                                }
                            }
                        }
                    }
                    Button(onClick = { selectedTab = "Editor" }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = editorLime, contentColor = editorBg)) {
                        Text("Open $language editor  →", fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF101B2B)), shape = RoundedCornerShape(17.dp)) {
                Column(Modifier.padding(11.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("PROJECT  /  MAIN.${fileExtension(language)}", color = editorMint, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Text("Working file", color = editorMuted, fontSize = 10.sp)
                        }
                        Text("● EDITING", color = editorLime, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                    OutlinedTextField(
                        value = code,
                        onValueChange = { code = it; notice = "Unsaved changes in current workspace." },
                        modifier = Modifier.fillMaxWidth().heightIn(min = 300.dp),
                        textStyle = TextStyle(color = Color(0xFFE5EDF7), fontFamily = FontFamily.Monospace, fontSize = 13.sp, lineHeight = 19.sp),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = editorMint, unfocusedBorderColor = Color(0xFF34445B), focusedContainerColor = editorBg, unfocusedContainerColor = editorBg, cursorColor = editorLime),
                        shape = RoundedCornerShape(10.dp),
                        minLines = 14
                    )
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                        OutlinedButton(onClick = { code = starterCode(language); notice = "Starter file restored." }, modifier = Modifier.weight(1f), colors = ButtonDefaults.outlinedButtonColors(contentColor = editorMint)) { Text("Reset") }
                        OutlinedButton(onClick = { clipboard.setText(AnnotatedString(code)); notice = "Code copied." }, modifier = Modifier.weight(1f), colors = ButtonDefaults.outlinedButtonColors(contentColor = editorMint)) { Text("Copy") }
                    }
                    Button(
                        onClick = {
                            if (language != "Python") {
                                output = "$language ka editor aur learning path ready hai. Is language ka compiler/runtime abhi add nahi hua; Run filhaal Python ke liye active hai."
                            } else {
                                isRunning = true
                                output = "Running Python..."
                                scope.launch {
                                    output = try {
                                        withContext(Dispatchers.IO) {
                                            if (!Python.isStarted()) Python.start(com.chaquo.python.android.AndroidPlatform(context))
                                            Python.getInstance().getModule("runner").callAttr("run_code", code).toString()
                                        }
                                    } catch (error: Exception) {
                                        "Runner error: " + (error.message ?: "Unknown error")
                                    }
                                    isRunning = false
                                }
                            }
                        },
                        enabled = !isRunning,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = editorLime, contentColor = editorBg)
                    ) { Text(if (isRunning) "Running..." else "▶  Run code", fontWeight = FontWeight.ExtraBold) }
                }
            }

            Card(colors = CardDefaults.cardColors(containerColor = editorPanel), shape = RoundedCornerShape(15.dp)) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    Text("TERMINAL  /  OUTPUT", color = editorMint, fontWeight = FontWeight.ExtraBold, fontSize = 11.sp)
                    Text(notice, color = editorMuted, fontSize = 11.sp)
                    Text(output, color = Color(0xFFE5EDF7), fontFamily = FontFamily.Monospace, fontSize = 12.sp, lineHeight = 18.sp)
                }
            }
        }

        Text("14 language paths · Step-by-step chapters · Python on-device runner", color = editorMuted, fontSize = 11.sp)
        Text("Note: Only Python currently executes on-device. Other languages are learning/editor paths until their runtimes are integrated.", color = editorMuted, fontSize = 10.sp, lineHeight = 15.sp)
        Spacer(Modifier.height(12.dp))
    }
}

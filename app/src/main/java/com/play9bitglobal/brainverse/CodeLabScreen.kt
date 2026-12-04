package com.play9bitglobal.brainverse

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.chaquo.python.Python
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.launch
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val codeLanguages = listOf("Python", "C", "C++", "Java", "Kotlin", "JavaScript")

private fun starterCode(language: String): String = when (language) {
    "Python" -> "# Welcome to BRAINVERSE Code Lab\nname = \"Explorer\"\nprint(\"Hello, \" + name)\n"
    "C" -> "#include <stdio.h>\n\nint main() {\n    printf(\"Hello, Explorer!\\n\");\n    return 0;\n}\n"
    "C++" -> "#include <iostream>\nusing namespace std;\n\nint main() {\n    cout << \"Hello, Explorer!\" << endl;\n    return 0;\n}\n"
    "Java" -> "public class Main {\n    public static void main(String[] args) {\n        System.out.println(\"Hello, Explorer!\");\n    }\n}\n"
    "Kotlin" -> "fun main() {\n    println(\"Hello, Explorer!\")\n}\n"
    else -> "const name = \"Explorer\";\nconsole.log(\"Hello, \" + name);\n"
}

@Composable
internal fun CodeLabScreen() {
    var language by remember { mutableStateOf("Python") }
    var code by remember { mutableStateOf(starterCode("Python")) }
    var notice by remember { mutableStateOf("Choose a language and start editing your first program.") }
    val clipboard = LocalClipboardManager.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var output by remember { mutableStateOf("Run your Python program to see output here.") }
    var isRunning by remember { mutableStateOf(false) }
    val extension = when (language) {
        "Python" -> "py"
        "C" -> "c"
        "C++" -> "cpp"
        "Java" -> "java"
        "Kotlin" -> "kt"
        else -> "js"
    }

    LaunchedEffect(language) {
        code = starterCode(language)
        notice = "$language starter template loaded."
    }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("CODE LAB", color = Color(0xFFA3E635), fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp)
            Text("Build something real.", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
            Text("Your coding workspace — learn by writing code.", color = Color(0xFFA5B4C7), fontSize = 13.sp)
        }

        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF172338)), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("SELECT LANGUAGE", color = Color(0xFF38D6C5), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    codeLanguages.forEach { item ->
                        FilterChip(
                            selected = language == item,
                            onClick = { language = item },
                            label = { Text(item) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFFA3E635),
                                selectedLabelColor = Color(0xFF0B1220),
                                labelColor = Color.White
                            )
                        )
                    }
                }
            }
        }

        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF101B2B)), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("main.$extension", color = Color(0xFF38D6C5), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text("EDITOR", color = Color(0xFFA5B4C7), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
                OutlinedTextField(
                    value = code,
                    onValueChange = { code = it; notice = "Unsaved edits in this practice session." },
                    modifier = Modifier.fillMaxWidth().heightIn(min = 260.dp),
                    textStyle = TextStyle(
                        color = Color(0xFFE5EDF7),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF38D6C5),
                        unfocusedBorderColor = Color(0xFF34445B),
                        focusedContainerColor = Color(0xFF0B1220),
                        unfocusedContainerColor = Color(0xFF0B1220),
                        cursorColor = Color(0xFFA3E635)
                    ),
                    shape = RoundedCornerShape(12.dp),
                    minLines = 12
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = { code = starterCode(language); output = "Starter template restored."; notice = "Starter template restored." },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF38D6C5))
                    ) { Text("Reset") }
                    Button(
                        onClick = { clipboard.setText(AnnotatedString(code)); notice = "Code copied to clipboard." },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF263B55), contentColor = Color.White)
                    ) { Text("Copy code", fontWeight = FontWeight.Bold) }
                }
                Button(
                    onClick = {
                        if (language != "Python") {
                            output = "The on-device runner currently supports Python. Other language editors are ready for later runtime stages."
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
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFA3E635), contentColor = Color(0xFF0B1220))
                ) { Text(if (isRunning) "Running..." else "▶ Run code", fontWeight = FontWeight.ExtraBold) }
            }
        }

        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF172338)), shape = RoundedCornerShape(16.dp)) {
            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Text("WORKSPACE STATUS", color = Color(0xFF38D6C5), fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
                Text(notice, color = Color.White, fontSize = 12.sp)
                Text("OUTPUT", color = Color(0xFFA3E635), fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
                Text(output, color = Color(0xFFE5EDF7), fontFamily = FontFamily.Monospace, fontSize = 12.sp, lineHeight = 17.sp)
                Text(
                    "Python runs locally on this device. Other language editors are available, and their execution engines will be added in later stages. Only run code you understand; this first runner is a learning tool, not a secure sandbox.",
                    color = Color(0xFFA5B4C7),
                    fontSize = 11.sp,
                    lineHeight = 16.sp
                )
            }
        }

        Text("NEXT: expand real on-device execution to C, C++, Java and Kotlin.", color = Color(0xFFA3E635), fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
    }
}

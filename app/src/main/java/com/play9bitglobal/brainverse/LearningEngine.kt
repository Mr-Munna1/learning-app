package com.play9bitglobal.brainverse

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val LP = Color(0xFF172338)
private val LL = Color(0xFFA3E635)
private val LT = Color(0xFF38D6C5)
private val LM = Color(0xFFA5B4C7)
private val LW = Color(0xFFF4F7FB)
private val LN = Color(0xFF0B1220)

data class QuizItem(val prompt:String,val choices:List<String>,val answer:Int,val explanation:String)
enum class LearningActivityType { PHOTOSYNTHESIS_SIMULATION, MOTION_SPEED_SIMULATION, FRACTION_MODEL, WORLD_MAP_EXPLORER, PARTICLE_STATE_SIMULATION }
data class LessonActivity(val type:LearningActivityType,val title:String,val instruction:String)
data class LessonUnit(val id:String,val title:String,val duration:String,val overview:String,val points:List<String>,val questions:List<QuizItem>,val activity:LessonActivity?=null)
data class LearningCourse(val id:String,val world:String,val title:String,val level:String,val description:String,val lessons:List<LessonUnit>)
private fun q(p:String,a:String,b:String,c:String,d:String,n:Int,e:String)=QuizItem(p,listOf(a,b,c,d),n,e)

val learningCourses=listOf(
LearningCourse("science","Science Station","Science Foundations","Beginner","Matter, energy and scientific thinking.",listOf(
LessonUnit("sci-observe","Think like a scientist","8 min","Science uses observation, questions and fair tests to build explanations from evidence.",listOf("Observe carefully.","A hypothesis is testable.","Repeat experiments."),listOf(q("What begins an investigation?","Guessing","Observation and a question","Changing every variable","Ignoring results",1,"A clear investigation begins with observation and a question."),q("A hypothesis is…","A testable explanation","A final answer","A random fact","A tool",0,"A hypothesis is an explanation that can be tested."))),
LessonUnit("sci-matter","Matter and its states","10 min","Matter has mass and occupies space. Solids, liquids and gases differ in particle arrangement and movement.",listOf("Solids keep shape and volume.","Liquids flow and keep volume.","Gases fill their container."),listOf(q("Which state has fixed shape and volume?","Solid","Liquid","Gas","All gases",0,"Solids keep a fixed shape and volume."),q("Water freezes into…","Steam","Ice","Oxygen","Salt",1,"Freezing changes liquid water into solid ice.")),activity=LessonActivity(LearningActivityType.PARTICLE_STATE_SIMULATION,"Particle state experiment","Adjust the temperature model and observe how particles are arranged and move in solids, liquids and gases. This is a simplified concept model, not a real-time molecular simulation.")),
LessonUnit("sci-energy","Energy around us","9 min","Energy can cause change, transfer between objects and transform from one form into another.",listOf("Energy is measured in joules.","Energy changes form.","Efficiency compares output and input."),listOf(q("SI unit of energy?","Watt","Newton","Joule","Pascal",2,"The joule is the SI unit of energy."),q("An electric fan mainly converts electrical energy into…","Motion","Nuclear energy","Chemical energy","Light only",0,"Its motor produces kinetic motion.")))
)),
LearningCourse("geography","Geography Globe","Our Planet Earth","Beginner","Continents, oceans, maps and India.",listOf(
LessonUnit("geo-continents","Continents and oceans","8 min","Earth has seven commonly recognised continents and five major oceans.",listOf("Pacific is the largest ocean.","Africa contains the Sahara.","Antarctica is surrounded by the Southern Ocean."),listOf(q("Largest ocean?","Atlantic","Indian","Pacific","Arctic",2,"The Pacific is Earth's largest ocean."),q("The Sahara is in…","Africa","Europe","Australia","South America",0,"The Sahara stretches across northern Africa.")),activity=LessonActivity(LearningActivityType.WORLD_MAP_EXPLORER,"World map explorer","Tap a continent or ocean to complete five location missions. Use the simplified map to practise recognising major world regions.")),
LessonUnit("geo-maps","Maps and directions","9 min","Maps represent places with symbols, scale, direction and coordinates. A legend explains symbols.",listOf("A compass rose shows direction.","Scale compares map and real distance.","Latitude measures north-south position."),listOf(q("Opposite of east?","North","West","South","North-east",1,"West is opposite east."),q("Latitude lines run…","East to west","North to south","Randomly","Only at poles",0,"Latitude lines circle Earth east-west."))),
LessonUnit("geo-india","India: states and capitals","10 min","India is a union of states and union territories. Capitals are important administrative centres.",listOf("India has 28 states and 8 union territories.","New Delhi is the national capital.","States have their own capitals."),listOf(q("Capital of Rajasthan?","Bhopal","Jaipur","Lucknow","Patna",1,"Jaipur is Rajasthan's capital."),q("Capital of Assam?","Dispur","Shillong","Agartala","Imphal",0,"Dispur is Assam's capital.")))
)),
LearningCourse("english","Language World","Everyday English","Beginner","Build vocabulary, grammar and confident sentences.",listOf(
LessonUnit("eng-sentences","Build a clear sentence","7 min","A sentence expresses a complete thought. A simple English sentence usually places the subject before the verb.",listOf("Begin with a capital letter.","Use a clear subject and verb.","End statements with a full stop."),listOf(q("Choose the correct sentence.","running The child","The child is running.","Child the running is","Is running child the",1,"The subject comes before the verb phrase."),q("Which mark ends a statement?","Comma","Question mark","Full stop","Colon",2,"A full stop ends a statement."))),
LessonUnit("eng-vocab","Grow your vocabulary","8 min","Learn words with meaning, context, pronunciation and an example sentence.",listOf("Use context clues.","Learn synonyms and antonyms.","Review words regularly."),listOf(q("A synonym of rapid is…","Slow","Fast","Quiet","Ancient",1,"Rapid means fast or quick."),q("An antonym of ancient is…","Old","Historic","Modern","Past",2,"Modern is an opposite of ancient."))),
LessonUnit("eng-grammar","Nouns and verbs","9 min","Nouns name people, places, things or ideas. Verbs express actions, events or states.",listOf("Nouns name things.","Verbs show actions or states.","Sentence structure creates meaning."),listOf(q("Verb in 'Birds fly'?","Birds","Fly","The","None",1,"Fly is the action verb."),q("Which word is a noun?","Quickly","Beautiful","Teacher","Run",2,"Teacher names a person.")))
)),
LearningCourse("maths","Math Mountain","Maths Essentials","Beginner","Number sense, fractions and algebra foundations.",listOf(
LessonUnit("math-place","Place value","8 min","A digit's position determines its value. In base ten, each place is ten times the place to its right.",listOf("Position changes digit value.","Ten ones make one ten.","Zero can hold a place."),listOf(q("Value of 7 in 572?","7","70","700","7000",1,"The 7 is in the tens place, so its value is 70."),q("How many tens are in 340?","3","4","34","340",2,"340 contains 34 tens."))),
LessonUnit("math-fractions","Understand fractions","10 min","A fraction represents part of a whole. The denominator counts equal parts; the numerator counts selected parts.",listOf("Denominator cannot be zero.","Equivalent fractions have equal value.","Common denominators help compare."),listOf(q("In 3/5, what does 5 represent?","Selected parts","Total equal parts","Whole number","Percentage",1,"The denominator tells how many equal parts make the whole."),q("Which equals 1/2?","2/3","2/4","3/5","1/3",1,"2/4 simplifies to 1/2.")),activity=LessonActivity(LearningActivityType.FRACTION_MODEL,"Build a fraction","Change the number of equal parts and shade some of them. Observe how the numerator and denominator describe the same whole.")),
LessonUnit("math-algebra","First steps in algebra","10 min","Algebra uses symbols to represent unknown values. Equations state that two expressions are equal.",listOf("A variable represents a value.","Keep equations balanced.","Use inverse operations."),listOf(q("If x + 3 = 8, x equals…","3","5","8","11",1,"Subtract 3 from both sides: x = 5."),q("Which symbol often represents an unknown?","=","÷","x","%",2,"Letters such as x are common variables.")))
)),
LearningCourse("coding","Code City","Programming Fundamentals","Beginner","Understand algorithms, variables and conditional logic.",listOf(
LessonUnit("code-algorithms","What is programming?","8 min","Programming is writing instructions a computer can execute. An algorithm is a finite sequence of steps to solve a problem.",listOf("Break problems into steps.","Algorithms should be clear and finite.","Programs turn logic into instructions."),listOf(q("What is an algorithm?","A screen","Step-by-step solution method","A keyboard","A storage device",1,"An algorithm is a sequence of steps to solve a problem."),q("First step in solving a coding problem?","Type randomly","Understand the problem","Ignore inputs","Skip testing",1,"Understand inputs and expected outputs first."))),
LessonUnit("code-variables","Variables and data","9 min","A variable is a named place to hold data while a program runs. Languages support different data types.",listOf("Use meaningful names.","Values include numbers, text and booleans.","A variable's value can change."),listOf(q("A variable is used to…","Store a value","Charge a phone","Draw only","Delete programs",0,"Variables give names to values used by a program."),q("Which is a Boolean value?","42","Hello","true","3.14",2,"Boolean values represent true or false."))),
LessonUnit("code-conditions","Decisions with conditions","10 min","Conditional statements choose instructions depending on whether a condition is true or false.",listOf("if checks a condition.","else gives an alternative path.","Comparisons produce true or false."),listOf(q("An if statement…","Repeats forever","Checks a condition","Deletes variables","Compiles a phone",1,"An if statement runs a block when its condition is true."),q("Common equality operator?","==","+","++","%",0,"Double equals commonly compares values for equality.")))
)),
LearningCourse("knowledge","Curious Galaxy","World Knowledge Starter","Beginner","Inventions, history and critical thinking.",listOf(
LessonUnit("gk-inventions","Ideas that changed the world","8 min","Inventions solve problems by applying knowledge and creativity. Testing and iteration improve designs.",listOf("Inventions build on discoveries.","Innovation can improve daily life.","Prototypes test ideas."),listOf(q("An invention is…","A useful new creation","Weather","A border","A number only",0,"An invention is a new device, process or method."),q("Why test a prototype?","Avoid learning","Find problems and improve it","Skip users","Make it heavier",1,"Testing reveals weaknesses and guides improvement."))),
LessonUnit("gk-history","How we study history","9 min","History studies the human past through documents, objects, buildings, images and oral accounts.",listOf("Primary sources come from the period.","Sources need context.","Compare evidence and perspectives."),listOf(q("Which is a primary source?","Modern summary","Diary written during the event","Fictional story","Recent textbook",1,"A contemporary diary is direct evidence from the period."),q("Why compare historical sources?","Remove context","Evaluate evidence and perspectives","Avoid questions","Guess dates",1,"Comparing sources helps evaluate reliability."))),
LessonUnit("gk-critical","Think critically","8 min","Critical thinking means examining claims, checking evidence and considering alternatives before reaching a conclusion.",listOf("Separate facts from opinions.","Check sources and evidence.","Be ready to revise a conclusion."),listOf(q("How evaluate a claim?","Share immediately","Check reliable evidence","Trust headline only","Ignore source",1,"Evidence and source evaluation help assess claims."),q("A fact is…","A checkable statement","A preference","A guess","A feeling",0,"A fact can be checked against evidence.")))
)),
LearningCourse("biology","Science Station","Biology Foundations","Beginner","Cells, living systems and ecosystems.",listOf(
LessonUnit("bio-cells","The building blocks of life","8 min","Cells are the basic structural and functional units of living organisms. Some organisms consist of one cell; others contain many specialised cells.",listOf("Cells carry out life processes.","The cell membrane controls exchange.","The nucleus stores genetic information in many cells."),listOf(q("What is the basic unit of life?","Organ","Cell","Tissue","Organ system",1,"Cells are the basic structural and functional units of life."),q("Which structure controls what enters and leaves a cell?","Cell membrane","Ribosome","Chloroplast","Vacuole",0,"The cell membrane regulates movement into and out of the cell."))),
LessonUnit("bio-photosynthesis","How plants make food","9 min","Photosynthesis uses light energy to convert carbon dioxide and water into glucose, releasing oxygen. Chlorophyll helps capture light.",listOf("Photosynthesis occurs in chloroplasts.","Light provides the energy.","Carbon dioxide and water are reactants."),listOf(q("Which gas is used in photosynthesis?","Oxygen","Nitrogen","Carbon dioxide","Hydrogen",2,"Plants use carbon dioxide along with water during photosynthesis."),q("Which pigment absorbs light?","Haemoglobin","Chlorophyll","Melanin","Keratin",1,"Chlorophyll absorbs light energy for photosynthesis.")),activity=LessonActivity(LearningActivityType.PHOTOSYNTHESIS_SIMULATION,"Build a photosynthesis experiment","Adjust light and water. The simulation shows which factor limits the plant model.")),
LessonUnit("bio-ecosystems","Food chains and ecosystems","9 min","An ecosystem includes living organisms and their physical environment. Food chains show how energy passes between organisms.",listOf("Producers make their own food.","Consumers obtain energy by eating organisms.","Decomposers recycle nutrients."),listOf(q("Which organism is usually a producer?","Grass","Tiger","Mushroom","Eagle",0,"Green plants make food using photosynthesis and are producers."),q("What do decomposers do?","Create sunlight","Recycle nutrients","Stop all energy flow","Make rocks",1,"Decomposers break down dead material and return nutrients to ecosystems.")))
)),
LearningCourse("physics","Science Station","Physics Foundations","Beginner","Motion, forces and energy in everyday life.",listOf(
LessonUnit("phy-motion","Describing motion","8 min","Motion is a change in position over time. Speed describes distance travelled per unit of time.",listOf("Speed = distance ÷ time.","Displacement includes direction.","Use consistent units."),listOf(q("Speed is calculated as…","Time ÷ distance","Distance ÷ time","Mass × volume","Force ÷ area",1,"Speed is the distance travelled divided by the time taken."),q("Which is a unit of speed?","Metre","Second","Metre per second","Kilogram",2,"Metre per second (m/s) is a standard speed unit.")),activity=LessonActivity(LearningActivityType.MOTION_SPEED_SIMULATION,"Speed test track","Change the distance and time. Watch how average speed changes, then predict what happens when time doubles.")),
LessonUnit("phy-forces","Forces around us","9 min","A force is a push or pull that can change an object's motion or shape. Forces are measured in newtons.",listOf("Forces have magnitude and direction.","Balanced forces do not change motion.","Friction opposes relative motion."),listOf(q("The SI unit of force is…","Joule","Newton","Watt","Pascal",1,"Force is measured in newtons (N)."),q("Friction generally…","Opposes motion","Creates mass","Removes gravity","Stops time",0,"Friction acts against relative motion between surfaces."))),
LessonUnit("phy-energy-transfer","Energy transfer","9 min","Energy can move between objects by heating, work or radiation. It can change form while the total energy is conserved in a closed system.",listOf("Energy is conserved.","Heating transfers energy due to temperature difference.","Insulation reduces unwanted heat transfer."),listOf(q("Energy cannot be…","Transferred","Stored","Created from nothing in a closed system","Changed in form",2,"The conservation principle says energy is not created or destroyed."),q("A good thermal insulator…","Transfers heat quickly","Slows heat transfer","Produces gravity","Has no particles",1,"Insulators reduce the rate of heat transfer.")))
)),
LearningCourse("chemistry","Science Station","Chemistry Foundations","Beginner","Atoms, elements, mixtures and simple reactions.",listOf(
LessonUnit("chem-atoms","Atoms and elements","8 min","All ordinary matter is made of atoms. An element contains atoms with the same number of protons.",listOf("Atoms contain protons, neutrons and electrons.","Protons define an element.","Atoms are extremely small."),listOf(q("Which particle has a positive charge?","Electron","Neutron","Proton","Photon",2,"Protons carry a positive electric charge."),q("What defines a chemical element?","Number of protons","Number of colours","Shape of container","Temperature",0,"An element is defined by its atomic number, the number of protons."))),
LessonUnit("chem-mixtures","Pure substances and mixtures","9 min","A pure substance has a fixed composition. A mixture contains two or more substances physically combined and can often be separated physically.",listOf("Mixtures do not require chemical bonding.","Filtration separates insoluble solids from liquids.","Evaporation can recover a dissolved solid."),listOf(q("Air is best described as…","An element","A mixture of gases","A single compound","A metal",1,"Air contains several gases mixed together."),q("Which method can separate sand from water?","Filtration","Magnetising water","Freezing the sand","Combustion",0,"A filter traps insoluble sand while water passes through."))),
LessonUnit("chem-reactions","Understanding chemical reactions","10 min","A chemical reaction rearranges atoms to form new substances. The total number of each type of atom is conserved in a balanced equation.",listOf("Reactants form products.","Atoms are rearranged, not lost.","Equations must be balanced."),listOf(q("Substances present at the start are…","Products","Reactants","Catalysts only","Solvents only",1,"Reactants are the starting substances in a chemical reaction."),q("Why balance a chemical equation?","To conserve atoms","To change elements","To remove products","To change the law of gravity",0,"Balancing ensures each element has the same atom count on both sides.")))
))
)

@Composable
fun LearningHubScreen(completedIds:Set<String>,onOpenCourse:(LearningCourse)->Unit) {
 var search by remember { mutableStateOf("") }
 var selectedWorld by remember { mutableStateOf("All") }
 val worldFilters = listOf("All") + learningCourses.map { it.world }.distinct()
 val visible=learningCourses.filter {
  (selectedWorld=="All" || it.world==selectedWorld) &&
   (it.title.contains(search,true)||it.world.contains(search,true)||it.description.contains(search,true))
 }
 LazyColumn(Modifier.fillMaxSize().padding(horizontal=18.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
  item {
   Spacer(Modifier.height(8.dp))
   Text("Your learning universe",fontSize=26.sp,fontWeight=FontWeight.ExtraBold,color=LW)
   Text("Structured paths. Clear explanations. Real understanding.",color=LM,fontSize=12.sp)
   OutlinedTextField(value=search,onValueChange={search=it},modifier=Modifier.fillMaxWidth(),singleLine=true,label={Text("Search subjects and courses")})
   Text("EXPLORE BY WORLD",color=LT,fontSize=10.sp,fontWeight=FontWeight.Bold)
   LazyRow(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
    items(worldFilters) { world ->
     FilterChip(
      selected=selectedWorld==world,
      onClick={selectedWorld=world},
      label={Text(world)}
     )
    }
   }
   Text(visible.size.toString()+" learning paths · "+visible.sumOf { it.lessons.size }+" lessons",color=LT,fontSize=11.sp)
  }
  items(visible,key={it.id}) { course ->
   val done=course.lessons.count{completedIds.contains(it.id)}
   Card(Modifier.fillMaxWidth().clickable{onOpenCourse(course)},shape=RoundedCornerShape(20.dp),colors=CardDefaults.cardColors(containerColor=LP)) {
    Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
     Row { Text(course.world.uppercase(),color=LT,fontSize=9.sp,fontWeight=FontWeight.Bold,modifier=Modifier.weight(1f));Text(course.level,color=LM,fontSize=10.sp) }
     Text(course.title,color=LW,fontSize=18.sp,fontWeight=FontWeight.Bold)
     Text(course.description,color=LM,fontSize=12.sp)
     LinearProgressIndicator(progress={done.toFloat()/course.lessons.size},modifier=Modifier.fillMaxWidth(),color=LL,trackColor=Color(0xFF34445A))
     Text(done.toString()+"/"+course.lessons.size+" lessons completed    Open path →",color=LL,fontSize=11.sp)
    }
   }
  }
  if(visible.isEmpty()) item{Text("No matching course. Try another search.",color=LM)}
  item{Spacer(Modifier.height(16.dp))}
 }
}

@Composable
fun CourseDetailScreen(course:LearningCourse,completedIds:Set<String>,onBack:()->Unit,onOpenLesson:(Int)->Unit) {
 val done=course.lessons.count{completedIds.contains(it.id)}
 LazyColumn(Modifier.fillMaxSize().padding(18.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
  item { OutlinedButton(onClick=onBack){Icon(Icons.Filled.ArrowBack,null);Spacer(Modifier.width(6.dp));Text("All courses")};Text(course.world.uppercase(),color=LT,fontSize=10.sp,fontWeight=FontWeight.Bold);Text(course.title,color=LW,fontSize=27.sp,fontWeight=FontWeight.ExtraBold);Text(course.description,color=LM,fontSize=13.sp);Text(done.toString()+" of "+course.lessons.size+" lessons complete",color=LL,fontSize=12.sp);LinearProgressIndicator(progress={done.toFloat()/course.lessons.size},modifier=Modifier.fillMaxWidth(),color=LL) }
  items(course.lessons.size){index->
   val lesson=course.lessons[index];val complete=completedIds.contains(lesson.id)
   Card(Modifier.fillMaxWidth().clickable{onOpenLesson(index)},colors=CardDefaults.cardColors(containerColor=LP),shape=RoundedCornerShape(18.dp)){
    Row(Modifier.padding(15.dp),verticalAlignment=Alignment.CenterVertically){Icon(if(complete)Icons.Filled.CheckCircle else Icons.Filled.MenuBook,null,tint=if(complete)LL else LT,modifier=Modifier.size(28.dp));Spacer(Modifier.width(12.dp));Column(Modifier.weight(1f)){Text("LESSON "+(index+1)+" · "+lesson.duration,color=LT,fontSize=9.sp,fontWeight=FontWeight.Bold);Text(lesson.title,color=LW,fontWeight=FontWeight.Bold,fontSize=14.sp);Text(if(complete)"Completed · Review anytime" else "Read, understand and practise",color=LM,fontSize=10.sp)}}
   }
  }
 }
}

@Composable
private fun FractionModelLabCard(activity: LessonActivity) {
 var denominator by remember { mutableIntStateOf(5) }
 var numerator by remember { mutableIntStateOf(3) }
 val selected = numerator.coerceIn(0, denominator)
 val portion = selected.toFloat() / denominator.toFloat()
 Card(colors=CardDefaults.cardColors(containerColor=Color(0xFF173B38)),shape=RoundedCornerShape(20.dp)) {
  Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)) {
   Text("MATHS LAB · BUILD IT YOURSELF",color=Color(0xFF75E6D2),fontSize=10.sp,fontWeight=FontWeight.Bold)
   Text(activity.title,color=LW,fontSize=18.sp,fontWeight=FontWeight.Bold)
   Text(activity.instruction,color=Color(0xFFD0E8E2),fontSize=12.sp,lineHeight=18.sp)
   Surface(shape=RoundedCornerShape(16.dp),color=Color(0xFF24564B)) {
    Column(Modifier.fillMaxWidth().padding(14.dp),horizontalAlignment=Alignment.CenterHorizontally) {
     Text("$selected / $denominator",color=Color(0xFFB9F27C),fontSize=32.sp,fontWeight=FontWeight.ExtraBold)
     Text("Numerator / Denominator",color=LW,fontSize=11.sp)
     Spacer(Modifier.height(10.dp))
     LinearProgressIndicator(progress={portion},modifier=Modifier.fillMaxWidth().height(12.dp),color=Color(0xFFB9F27C),trackColor=Color(0xFF315C52))
     Text("${(portion*100).toInt()}% of the whole",color=Color(0xFFD0E8E2),fontSize=12.sp)
    }
   }
   Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
    Text("Equal parts (denominator)",color=LW,fontSize=12.sp,fontWeight=FontWeight.SemiBold)
    Text("$denominator",color=Color(0xFFB9F27C),fontSize=12.sp,fontWeight=FontWeight.Bold)
   }
   Slider(value=denominator.toFloat(),onValueChange={newValue->val newDen=newValue.toInt().coerceIn(2,12);denominator=newDen;numerator=numerator.coerceAtMost(newDen)},valueRange=2f..12f,steps=9)
   Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
    Text("Selected parts (numerator)",color=LW,fontSize=12.sp,fontWeight=FontWeight.SemiBold)
    Text("$selected",color=Color(0xFFB9F27C),fontSize=12.sp,fontWeight=FontWeight.Bold)
   }
   Slider(value=selected.toFloat(),onValueChange={newValue->numerator=newValue.toInt().coerceIn(0,denominator)},valueRange=0f..denominator.toFloat(),steps=(denominator-1).coerceAtLeast(0))
   Text("Try keeping the selected parts the same while increasing the total parts. The fraction changes its numbers, but you can compare its value.",color=LW,fontSize=12.sp,lineHeight=18.sp)
  }
 }
}

@Composable
private fun WorldMapExplorerCard(activity: LessonActivity) {
 val missions = listOf(
  "Find the continent that contains the Sahara Desert." to "Africa",
  "Find the world's largest ocean." to "Pacific Ocean",
  "Find the continent south of Europe, across the Mediterranean Sea." to "Africa",
  "Find the coldest continent." to "Antarctica",
  "Find the ocean between Africa, Asia and Australia." to "Indian Ocean"
 )
 val rows = listOf(
  listOf("North America","Atlantic Ocean","Europe","Asia"),
  listOf("South America","Africa","Indian Ocean","Pacific Ocean"),
  listOf("Antarctica","Southern Ocean","Oceania")
 )
 var missionIndex by remember { mutableIntStateOf(0) }
 var score by remember { mutableIntStateOf(0) }
 var feedback by remember { mutableStateOf("Choose the correct region on the map.") }
 var answered by remember { mutableStateOf(false) }
 val complete = missionIndex >= missions.size
 Card(colors=CardDefaults.cardColors(containerColor=Color(0xFF173B38)),shape=RoundedCornerShape(20.dp)) {
  Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)) {
   Text("GEOGRAPHY FIELD MISSION",color=Color(0xFF75E6D2),fontSize=10.sp,fontWeight=FontWeight.Bold)
   Text(activity.title,color=LW,fontSize=18.sp,fontWeight=FontWeight.Bold)
   Text(activity.instruction,color=Color(0xFFD0E8E2),fontSize=12.sp,lineHeight=18.sp)
   Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
    Text(if(complete) "MISSION COMPLETE" else "MISSION ${missionIndex+1} / ${missions.size}",color=LT,fontSize=11.sp,fontWeight=FontWeight.Bold)
    Text("Score: $score / ${missions.size}",color=LL,fontSize=11.sp,fontWeight=FontWeight.Bold)
   }
   LinearProgressIndicator(progress={missionIndex.toFloat()/missions.size},modifier=Modifier.fillMaxWidth(),color=LL,trackColor=Color(0xFF315C52))
   Surface(shape=RoundedCornerShape(14.dp),color=Color(0xFF24564B)) {
    Column(Modifier.fillMaxWidth().padding(14.dp)) {
     Text(if(complete) "Explorer badge earned!" else missions[missionIndex].first,color=LW,fontSize=15.sp,fontWeight=FontWeight.Bold,lineHeight=21.sp)
     if(complete) Text("You completed all five map missions. Keep exploring and revisit this lab to improve your score.",color=Color(0xFFD0E8E2),fontSize=12.sp)
    }
   }
   Text("SIMPLIFIED WORLD REGION MAP · NOT TO SCALE",color=Color(0xFFB7D1C9),fontSize=9.sp,fontWeight=FontWeight.Bold)
   rows.forEach { row ->
    Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
     row.forEach { region ->
      val isCorrect=complete || (answered && region==missions[missionIndex.coerceAtMost(missions.lastIndex)].second)
      Button(onClick={
       if(!complete && !answered) {
        if(region==missions[missionIndex].second) { score++;feedback="Correct! $region is the right region.";answered=true }
        else { feedback="Not quite. Try another region on the map.";answered=false }
       }
      },modifier=Modifier.weight(1f).heightIn(min=54.dp),enabled=!complete && !answered,
       shape=RoundedCornerShape(10.dp),contentPadding=PaddingValues(horizontal=4.dp,vertical=7.dp),
       colors=ButtonDefaults.buttonColors(containerColor=if(isCorrect) Color(0xFF286348) else Color(0xFF29445A),disabledContainerColor=if(isCorrect) Color(0xFF286348) else Color(0xFF29445A))) {
       Text(region,color=LW,fontSize=10.sp,lineHeight=13.sp,textAlign=androidx.compose.ui.text.style.TextAlign.Center)
      }
     }
    }
   }
   Text(feedback,color=if(answered && !complete && feedback.startsWith("Correct")) Color(0xFFB9F27C) else LW,fontSize=12.sp,lineHeight=18.sp)
   if(answered && !complete) {
    Button(onClick={missionIndex++;answered=false;feedback="Choose the correct region on the map."},modifier=Modifier.fillMaxWidth(),colors=ButtonDefaults.buttonColors(containerColor=LL,contentColor=LN)) {
     Text(if(missionIndex+1>=missions.size) "Finish explorer mission" else "Next map mission")
    }
   }
   if(complete) {
    Button(onClick={missionIndex=0;score=0;answered=false;feedback="Choose the correct region on the map."},modifier=Modifier.fillMaxWidth(),colors=ButtonDefaults.buttonColors(containerColor=LL,contentColor=LN)) { Text("Explore again") }
   }
   Text("Learning note: this is a simplified region layout for practice, not a precise navigational or political map.",color=Color(0xFFB7D1C9),fontSize=10.sp,lineHeight=15.sp)
  }
 }
}

@Composable
private fun ParticleStateLabCard(activity: LessonActivity) {
 var temperature by remember { mutableFloatStateOf(50f) }
 val state = when { temperature < 30f -> "SOLID"; temperature < 70f -> "LIQUID"; else -> "GAS" }
 val description = when(state) { "SOLID" -> "Particles stay close together and vibrate around fixed positions. A solid keeps its shape."; "LIQUID" -> "Particles stay close but can move past one another. A liquid flows and takes its container's shape."; else -> "Particles are far apart and move freely in this model. A gas spreads to fill its container." }
 Card(colors=CardDefaults.cardColors(containerColor=Color(0xFF173B38)),shape=RoundedCornerShape(20.dp)) {
  Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)) {
   Text("SCIENCE VIRTUAL LAB · PARTICLE MODEL",color=Color(0xFF75E6D2),fontSize=10.sp,fontWeight=FontWeight.Bold)
   Text(activity.title,color=LW,fontSize=18.sp,fontWeight=FontWeight.Bold)
   Text(activity.instruction,color=Color(0xFFD0E8E2),fontSize=12.sp,lineHeight=18.sp)
   Surface(shape=RoundedCornerShape(16.dp),color=Color(0xFF24564B)) {
    Column(Modifier.fillMaxWidth().padding(14.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.spacedBy(8.dp)) {
     Text(state,color=Color(0xFFB9F27C),fontSize=22.sp,fontWeight=FontWeight.ExtraBold)
     Text("Conceptual particle arrangement",color=LW,fontSize=10.sp)
     repeat(3) { row ->
      Row(horizontalArrangement=Arrangement.spacedBy(if(state=="GAS") 18.dp else if(state=="LIQUID") 9.dp else 5.dp)) {
       repeat(6) { col ->
        val offsetX=if(state=="GAS" && (row+col)%2==0) 5.dp else if(state=="LIQUID" && row==1) 2.dp else 0.dp
        Surface(modifier=Modifier.size(13.dp).offset(x=offsetX),shape=RoundedCornerShape(50),color=if(state=="SOLID") Color(0xFFB9F27C) else if(state=="LIQUID") Color(0xFF62D9CB) else Color(0xFFFFD166)) {}
       }
      }
     }
     Text(description,color=Color(0xFFD0E8E2),fontSize=12.sp,lineHeight=18.sp)
    }
   }
   Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
    Text("Temperature setting",color=LW,fontSize=12.sp,fontWeight=FontWeight.SemiBold)
    Text("${temperature.toInt()} / 100",color=Color(0xFFB9F27C),fontSize=12.sp,fontWeight=FontWeight.Bold)
   }
   Slider(value=temperature,onValueChange={temperature=it},valueRange=0f..100f)
   Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
    Text("Cold",color=LM,fontSize=10.sp); Text("Warm",color=LM,fontSize=10.sp); Text("Hot",color=LM,fontSize=10.sp)
   }
   Text("Model note: real substances change state at different temperatures depending on pressure and material. The slider shows the general particle idea only.",color=Color(0xFFB7D1C9),fontSize=10.sp,lineHeight=15.sp)
  }
 }
}

@Composable
private fun MotionSpeedLabCard(activity: LessonActivity) {
 var distance by remember { mutableFloatStateOf(100f) }
 var time by remember { mutableFloatStateOf(10f) }
 val speed = distance / time.coerceAtLeast(1f)
 Card(colors=CardDefaults.cardColors(containerColor=Color(0xFF173B38)),shape=RoundedCornerShape(20.dp)) {
  Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)) {
   Text("VIRTUAL PHYSICS LAB · TRY IT YOURSELF",color=Color(0xFF75E6D2),fontSize=10.sp,fontWeight=FontWeight.Bold)
   Text(activity.title,color=LW,fontSize=18.sp,fontWeight=FontWeight.Bold)
   Text(activity.instruction,color=Color(0xFFD0E8E2),fontSize=12.sp,lineHeight=18.sp)
   Surface(shape=RoundedCornerShape(16.dp),color=Color(0xFF24564B)) {
    Column(Modifier.fillMaxWidth().padding(14.dp),horizontalAlignment=Alignment.CenterHorizontally) {
     Text("AVERAGE SPEED",color=Color(0xFFB7D1C9),fontSize=10.sp,fontWeight=FontWeight.Bold)
     Text(String.format("%.1f m/s",speed),color=Color(0xFFB9F27C),fontSize=30.sp,fontWeight=FontWeight.ExtraBold)
     Text("distance ÷ time",color=LW,fontSize=11.sp)
    }
   }
   Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
    Text("Distance",color=LW,fontSize=12.sp,fontWeight=FontWeight.SemiBold)
    Text("${distance.toInt()} metres",color=Color(0xFFB9F27C),fontSize=12.sp,fontWeight=FontWeight.Bold)
   }
   Slider(value=distance,onValueChange={distance=it},valueRange=10f..500f)
   Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
    Text("Time",color=LW,fontSize=12.sp,fontWeight=FontWeight.SemiBold)
    Text("${time.toInt()} seconds",color=Color(0xFFB9F27C),fontSize=12.sp,fontWeight=FontWeight.Bold)
   }
   Slider(value=time,onValueChange={time=it},valueRange=1f..100f)
   Text(when { speed>20f->"Fast journey: the same distance is covered in less time.";speed<2f->"Slow journey: more time is taken for each metre.";else->"Try doubling the time while keeping distance fixed." },color=LW,fontSize=12.sp,lineHeight=18.sp)
   Text("Model assumes constant average speed. Real journeys may speed up or slow down.",color=Color(0xFFB7D1C9),fontSize=10.sp,lineHeight=15.sp)
  }
 }
}

@Composable
private fun PhotosynthesisLabCard(activity: LessonActivity) {
 var light by remember { mutableFloatStateOf(65f) }
 var water by remember { mutableFloatStateOf(65f) }
 val production = minOf(light, water)
 val limiting = when {
  light < water -> "Light is the limiting factor"
  water < light -> "Water is the limiting factor"
  else -> "Light and water are balanced"
 }
 Card(colors=CardDefaults.cardColors(containerColor=Color(0xFF173B38)),shape=RoundedCornerShape(20.dp)) {
  Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)) {
   Text("VIRTUAL LAB · TRY IT YOURSELF",color=Color(0xFF75E6D2),fontSize=10.sp,fontWeight=FontWeight.Bold)
   Text(activity.title,color=LW,fontSize=18.sp,fontWeight=FontWeight.Bold)
   Text(activity.instruction,color=Color(0xFFD0E8E2),fontSize=12.sp,lineHeight=18.sp)
   Box(Modifier.fillMaxWidth(),contentAlignment=Alignment.Center) {
    Surface(shape=RoundedCornerShape(18.dp),color=Color(0xFF24564B)) {
     Column(Modifier.padding(horizontal=28.dp,vertical=12.dp),horizontalAlignment=Alignment.CenterHorizontally) {
      Text(if(production>=70f)"🌿" else if(production>=35f)"🌱" else "🥀",fontSize=42.sp)
      Text("Plant model",color=LW,fontSize=11.sp,fontWeight=FontWeight.Bold)
     }
    }
   }
   Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
    Text("Sunlight",color=LW,fontWeight=FontWeight.SemiBold,fontSize=12.sp)
    Text("${light.toInt()}%",color=Color(0xFFB9F27C),fontWeight=FontWeight.Bold,fontSize=12.sp)
   }
   Slider(value=light,onValueChange={light=it},valueRange=0f..100f)
   Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
    Text("Water",color=LW,fontWeight=FontWeight.SemiBold,fontSize=12.sp)
    Text("${water.toInt()}%",color=Color(0xFFB9F27C),fontWeight=FontWeight.Bold,fontSize=12.sp)
   }
   Slider(value=water,onValueChange={water=it},valueRange=0f..100f)
   Text("Model photosynthesis activity",color=Color(0xFFD0E8E2),fontSize=11.sp)
   LinearProgressIndicator(progress={production/100f},modifier=Modifier.fillMaxWidth().height(8.dp),color=Color(0xFFB9F27C),trackColor=Color(0xFF315C52))
   Text("${production.toInt()}% · $limiting",color=LW,fontWeight=FontWeight.Bold,fontSize=12.sp)
   Text("Learning model only: real photosynthesis also depends on carbon dioxide, temperature and other conditions.",color=Color(0xFFB7D1C9),fontSize=10.sp,lineHeight=15.sp)
  }
 }
}

@Composable
fun LessonPlayerScreen(course:LearningCourse,lesson:LessonUnit,isCompleted:Boolean,onBack:()->Unit,onAnswer:(Boolean)->Unit,onComplete:()->Unit) {
 var questionIndex by remember(lesson.id){mutableIntStateOf(0)}
 var selected by remember(lesson.id){mutableIntStateOf(-1)}
 var finished by remember(lesson.id){mutableStateOf(false)}
 var hadWrongAnswer by remember(lesson.id){mutableStateOf(false)}
 val question=lesson.questions[questionIndex];val correct=selected==question.answer
 LazyColumn(Modifier.fillMaxSize().padding(horizontal=18.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
  item{
   Spacer(Modifier.height(6.dp));OutlinedButton(onClick=onBack){Icon(Icons.Filled.ArrowBack,null);Spacer(Modifier.width(6.dp));Text("Back to course")}
   Text(course.title.uppercase(),color=LT,fontSize=10.sp,fontWeight=FontWeight.Bold);Text(lesson.title,color=LW,fontSize=26.sp,fontWeight=FontWeight.ExtraBold)
   Card(colors=CardDefaults.cardColors(containerColor=LP),shape=RoundedCornerShape(20.dp)){Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){Text("THE BIG IDEA",color=LT,fontSize=10.sp,fontWeight=FontWeight.Bold);Text(lesson.overview,color=LW,fontSize=14.sp,lineHeight=21.sp);Text("KEY TAKEAWAYS",color=LL,fontSize=10.sp,fontWeight=FontWeight.Bold);lesson.points.forEach{Text("•  "+it,color=LM,fontSize=12.sp,lineHeight=18.sp)}}};lesson.activity?.let{activity->when(activity.type){LearningActivityType.PHOTOSYNTHESIS_SIMULATION->PhotosynthesisLabCard(activity);LearningActivityType.MOTION_SPEED_SIMULATION->MotionSpeedLabCard(activity);LearningActivityType.FRACTION_MODEL->FractionModelLabCard(activity);LearningActivityType.WORLD_MAP_EXPLORER->WorldMapExplorerCard(activity);LearningActivityType.PARTICLE_STATE_SIMULATION->ParticleStateLabCard(activity)}}
   Text("KNOWLEDGE CHECK · "+(questionIndex+1)+"/"+lesson.questions.size,color=LT,fontSize=10.sp,fontWeight=FontWeight.Bold);LinearProgressIndicator(progress={(questionIndex+1).toFloat()/lesson.questions.size},modifier=Modifier.fillMaxWidth(),color=LT);Text(question.prompt,color=LW,fontSize=17.sp,fontWeight=FontWeight.Bold)
  }
  items(question.choices.size){index->
   val chosen=selected==index;val isAnswer=question.answer==index
   val bg=if(selected>=0&&isAnswer)Color(0xFF244B3D) else if(chosen)Color(0xFF59343B) else LP
   Card(Modifier.fillMaxWidth().clickable(enabled=selected==-1){selected=index;if(index!=question.answer)hadWrongAnswer=true},colors=CardDefaults.cardColors(containerColor=bg),shape=RoundedCornerShape(14.dp)){Row(Modifier.padding(14.dp),verticalAlignment=Alignment.CenterVertically){Text(listOf("A","B","C","D")[index],color=LT,fontWeight=FontWeight.Bold);Spacer(Modifier.width(12.dp));Text(question.choices[index],color=LW,fontSize=13.sp)}}
  }
  item{
   if(selected>=0){Text((if(correct)"Correct! " else "Not quite. ")+question.explanation,color=if(correct)LL else Color(0xFFFFB4AB),fontSize=12.sp,lineHeight=18.sp)
    if(!correct)OutlinedButton(onClick={selected=-1}){Text("Try again")}
    else if(questionIndex<lesson.questions.lastIndex)Button(onClick={questionIndex++;selected=-1},colors=ButtonDefaults.buttonColors(containerColor=LL,contentColor=LN)){Text("Next question")}
    else{Button(onClick={if(!finished){finished=true;onAnswer(!hadWrongAnswer);onComplete()}},enabled=!finished,colors=ButtonDefaults.buttonColors(containerColor=LL,contentColor=LN)){Text(if(isCompleted)"Finish revision" else "Complete lesson · +20 XP")};if(finished||isCompleted)Text(if(isCompleted)"Revision session complete. Great work!" else "Lesson mastered. Great work!",color=LL,fontWeight=FontWeight.Bold)}
   }
   Spacer(Modifier.height(24.dp))
  }
 }
}

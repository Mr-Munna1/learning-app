// Brainverse Stage 17: offline, rule-based Study Companion
(() => {
 "use strict";
 const $=id=>document.getElementById(id);
 const form=$("studyForm"),worldSelect=$("studyWorld"),questionInput=$("studyQuestion"),answerBox=$("studyAnswer");
 if(!form||!worldSelect||!questionInput||!answerBox)return;
 const guides={
  "Word Woods":[
   {keys:["noun","pronoun","verb","adjective","grammar"],title:"Grammar basics",explain:"A sentence is built from words that do different jobs. A noun names a person, place or thing. A verb shows an action or state. An adjective describes a noun. A pronoun can take the place of a noun.",example:"Example: “The curious fox runs.” Fox is a noun, curious is an adjective and runs is a verb.",tip:"Find the action word first, then ask who or what is doing it."},
   {keys:["tense","past tense","present tense","future tense"],title:"Verb tenses",explain:"Tense tells us when an action happens. Present is happening now or regularly, past already happened, and future is expected to happen later.",example:"I play (present). I played (past). I will play (future).",tip:"Look for time clues such as yesterday, now and tomorrow."},
   {keys:["synonym","antonym","opposite","meaning"],title:"Word meaning",explain:"A synonym has a similar meaning to another word. An antonym has the opposite meaning.",example:"Happy and joyful are synonyms. Happy and sad are antonyms.",tip:"Try using the word in a sentence to check whether the meaning fits."}
  ],
  "Math Mountain":[
   {keys:["fraction","fractions","numerator","denominator"],title:"Understanding fractions",explain:"A fraction shows equal parts of a whole. The top number (numerator) tells how many parts you have. The bottom number (denominator) tells how many equal parts make the whole.",example:"3/4 means 3 parts out of 4 equal parts.",tip:"To compare fractions with the same denominator, compare their top numbers."},
   {keys:["percentage","percent","per cent"],title:"Percentages",explain:"Percent means “out of 100”. To turn a percentage into a decimal, divide by 100. To find a percentage of a number, multiply the number by the percentage as a decimal.",example:"25% of 80 = 0.25 × 80 = 20.",tip:"10% is one tenth; use it as a quick starting point."},
   {keys:["multiplication","multiply","times table"],title:"Multiplication",explain:"Multiplication is repeated addition of equal groups.",example:"4 × 3 means four groups of three: 3 + 3 + 3 + 3 = 12.",tip:"Break a difficult multiplication into smaller, easier parts."},
   {keys:["algebra","variable","equation"],title:"Algebra basics",explain:"A variable is a letter that stands for an unknown number. An equation says two expressions have the same value.",example:"x + 3 = 8. Subtract 3 from both sides, so x = 5.",tip:"Keep both sides balanced: whatever operation you do to one side, do to the other."}
  ],
  "Science Station":[
   {keys:["photosynthesis","plant","plants"],title:"Photosynthesis",explain:"Photosynthesis is how green plants use light energy to make sugar from water and carbon dioxide. Oxygen is released in the process.",example:"Sunlight + water + carbon dioxide → sugar + oxygen (simplified).",tip:"Remember the three inputs: light, water and carbon dioxide."},
   {keys:["gravity","gravitation"],title:"Gravity",explain:"Gravity is an attractive force between objects that have mass. Earth's gravity pulls objects toward its centre and keeps us on the ground.",example:"When you drop a ball, gravity makes it fall toward the ground.",tip:"Compare how objects move when they are dropped, while remembering air resistance can affect them."},
   {keys:["atom","atoms","molecule","molecules"],title:"Atoms and molecules",explain:"An atom is a basic unit of an element. A molecule forms when two or more atoms are chemically bonded.",example:"A water molecule (H₂O) contains two hydrogen atoms and one oxygen atom.",tip:"Atom = one basic unit; molecule = bonded group of atoms."},
   {keys:["planet","solar system","mars","earth"],title:"Our solar system",explain:"Our solar system includes the Sun, eight planets and many smaller objects. Planets orbit the Sun because of gravity.",example:"Earth is the third planet from the Sun; Mars is the fourth.",tip:"Practise the planet order starting from the Sun."}
  ],
  "Code City":[
   {keys:["html","web page","website structure"],title:"HTML basics",explain:"HTML stands for HyperText Markup Language. It describes the structure and meaning of web content using elements such as headings, paragraphs, links and images.",example:"<h1>Hello</h1> creates a main heading; <p>Welcome</p> creates a paragraph.",tip:"HTML is structure, CSS is presentation, and JavaScript adds behaviour."},
   {keys:["css","style","stylesheet"],title:"CSS basics",explain:"CSS stands for Cascading Style Sheets. It controls how web pages look, including colours, spacing, fonts and layout.",example:"p { color: teal; } makes paragraph text teal.",tip:"Use a class when you want to style a group of related elements."},
   {keys:["javascript","js","variable","let","const"],title:"JavaScript basics",explain:"JavaScript is a programming language used to add behaviour to web pages. Variables store values that your code can use later.",example:"const score = 10; stores the number 10 in a variable named score.",tip:"Use const when you do not need to reassign a variable; use let when its value must change."},
   {keys:["loop","for loop","while loop"],title:"Programming loops",explain:"A loop repeats a block of code. A for loop is useful when you know how many repetitions you need; a while loop repeats while a condition remains true.",example:"for (let i = 0; i < 3; i++) { /* repeat */ } runs three times.",tip:"Always check that a while-loop condition can eventually become false."}
  ],
  "Curious Galaxy":[
   {keys:["season","seasons","summer","winter"],title:"Why Earth has seasons",explain:"Earth's axis is tilted as Earth travels around the Sun. A hemisphere tilted toward the Sun gets more direct sunlight and longer days, producing warmer seasons.",example:"When it is summer in the Northern Hemisphere, it is winter in the Southern Hemisphere.",tip:"Seasons are mainly caused by Earth's axial tilt, not by Earth being much closer to the Sun."},
   {keys:["ocean","pacific","sea"],title:"Earth's oceans",explain:"The ocean is a connected body of salt water covering most of Earth's surface. The Pacific is the largest ocean.",example:"The five commonly named oceans are Pacific, Atlantic, Indian, Southern and Arctic.",tip:"Use a map to connect each ocean with the continents around it."},
   {keys:["leap year","calendar","february"],title:"Leap years",explain:"A leap year has 366 days, with an extra day added to February. In the Gregorian calendar, years divisible by 4 are usually leap years, except century years not divisible by 400.",example:"2024 was a leap year; 1900 was not; 2000 was.",tip:"Check the century-year exception before deciding."},
   {keys:["temperature","thermometer","weather"],title:"Measuring temperature",explain:"Temperature tells us how hot or cold something is. A thermometer measures temperature; common scales include Celsius and Fahrenheit.",example:"Water freezes at 0°C and boils at 100°C at standard sea-level pressure.",tip:"Always include the unit when writing a temperature."}
  ]
 };
 function normalise(value){return String(value||"").toLowerCase().replace(/[^a-z0-9\s]/g," ").replace(/\s+/g," ").trim();}
 function findGuide(world,question){
  const q=normalise(question),items=guides[world]||[];
  return items.find(item=>item.keys.some(key=>q.includes(normalise(key))))||null;
 }
 function render(world,question){
  const guide=findGuide(world,question);
  answerBox.replaceChildren();
  const title=document.createElement("h3"),explain=document.createElement("p"),example=document.createElement("p"),tip=document.createElement("p");
  if(guide){
   title.textContent=guide.title;explain.textContent=guide.explain;example.className="study-example";example.textContent=guide.example;tip.textContent="Study tip: "+guide.tip;
  }else{
   title.textContent="Let's break this topic down";
   explain.textContent="I don't have a ready-made explanation for that exact phrase yet. Try asking with a key topic word, such as “fraction”, “photosynthesis”, “HTML”, “gravity” or “seasons”.";
   example.className="study-example";example.textContent="A useful study method: write what you already know, identify one confusing word, then solve one small example.";
   tip.textContent="Study tip: Keep your question focused on one concept at a time. More topics will be added in future updates.";
  }
  answerBox.append(title,explain,example,tip);
 }
 form.addEventListener("submit",event=>{event.preventDefault();const question=questionInput.value.trim();if(!question)return;render(worldSelect.value,question);});
 document.querySelectorAll("[data-study]").forEach(button=>button.addEventListener("click",()=>{questionInput.value=button.dataset.study;render(worldSelect.value,button.dataset.study);}));
 document.addEventListener("brainverse:worldchange",event=>{const next=event.detail&&event.detail.world;if(next&&Array.from(worldSelect.options).some(option=>option.value===next||option.textContent===next))worldSelect.value=next;});
})();

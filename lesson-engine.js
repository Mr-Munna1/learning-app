// Brainverse Stage 8: chapter-based learning, difficulty gates and Mistake Garden
const BANK = {
 "Word Woods":[
  {q:"Choose the closest meaning of “curious”.",a:["Eager to know","Very sleepy","Always angry","Afraid of water"],c:0,why:"Curious means eager to learn or know."},
  {q:"Which sentence is grammatically correct?",a:["She go to school.","She goes to school.","She going school.","She gone to school."],c:1,why:"With 'she', use 'goes' in the simple present."},
  {q:"What is the opposite of “generous”?",a:["Kind","Selfish","Helpful","Cheerful"],c:1,why:"Selfish is the opposite of generous."}
 ],
 "Math Mountain":[
  {q:"What is 15 × 4?",a:["45","50","60","65"],c:2,why:"15 groups of 4 make 60."},
  {q:"What comes next? 3, 6, 12, 24, __",a:["30","36","42","48"],c:3,why:"Each number is doubled, so 24 × 2 = 48."},
  {q:"A book costs ₹80. You pay ₹100. What change should you get?",a:["₹10","₹20","₹25","₹30"],c:1,why:"₹100 − ₹80 = ₹20."}
 ],
 "Science Station":[
  {q:"Which planet is known as the Red Planet?",a:["Venus","Mars","Jupiter","Mercury"],c:1,why:"Iron-rich dust gives Mars its reddish appearance."},
  {q:"What do plants absorb from the air for photosynthesis?",a:["Oxygen","Nitrogen","Carbon dioxide","Helium"],c:2,why:"Plants use carbon dioxide, water and light to make food."},
  {q:"What is the boiling point of water at sea level?",a:["50°C","75°C","100°C","150°C"],c:2,why:"At standard atmospheric pressure, water boils at 100°C."}
 ],
 "Code City":[
  {q:"What does HTML mainly define?",a:["Web page structure","Wi-Fi speed","Computer battery","Image editing"],c:0,why:"HTML gives web content its structure."},
  {q:"Which symbol starts a JavaScript single-line comment?",a:["<!--","//","##","**"],c:1,why:"JavaScript single-line comments begin with //."},
  {q:"What is a variable used for?",a:["Store a value","Charge a phone","Open a browser only","Delete the internet"],c:0,why:"A variable stores data that a program can use."}
 ],
 "Curious Galaxy":[
  {q:"Which is the largest ocean on Earth?",a:["Atlantic","Indian","Arctic","Pacific"],c:3,why:"The Pacific Ocean is the largest."},
  {q:"How many days are there in a leap year?",a:["364","365","366","367"],c:2,why:"A leap year has 366 days."},
  {q:"Which instrument measures temperature?",a:["Barometer","Thermometer","Compass","Ruler"],c:1,why:"A thermometer measures temperature."}
 ]
};
const ICONS={"Word Woods":"📖","Math Mountain":"🧩","Science Station":"🧪","Code City":"💻","Curious Galaxy":"🪐"};
const CHAPTERS=["Chapter 1 · Foundations","Chapter 2 · Skill Builder","Chapter 3 · World Challenge"];
const DIFFICULTY={easy:{label:"Easy",pass:1,multiplier:1},normal:{label:"Normal",pass:2,multiplier:1.25},hard:{label:"Hard",pass:3,multiplier:1.5}};
const $=id=>document.getElementById(id);
let world="Word Woods",session=[],index=0,correct=0,reviewMode=false,activeChapter=0,activeDifficulty="normal";
let mistakes=[];try{mistakes=JSON.parse(localStorage.getItem("brainverse-mistakes")||"[]");if(!Array.isArray(mistakes))mistakes=[];}catch{mistakes=[];}
let xp=Number(localStorage.getItem("brainverse-xp")||120);
const progressKey="brainverse-chapter-progress";
function readProgress(){try{return JSON.parse(localStorage.getItem(progressKey)||"{}");}catch{return {};}}
let chapterProgress=readProgress();
function chaptersFor(w){const extra=(window.BRAINVERSE_CURRICULUM||{})[w]||[];return [{title:CHAPTERS[0],icon:ICONS[w],questions:BANK[w]},...extra];}
function saveMistakes(){localStorage.setItem("brainverse-mistakes",JSON.stringify(mistakes));$("mistakeCount").textContent=mistakes.length?mistakes.length+" question(s) waiting for another try.":"Your garden is clear. Great work!";}
function renderMissions(){
 document.dispatchEvent(new CustomEvent("brainverse:worldchange",{detail:{world}}));
 $("missionTitle").textContent=world+" missions";
 const chapters=chaptersFor(world),unlocked=Number(chapterProgress[world]||0);
 $("chapterProgress").textContent="Chapter "+Math.min(3,unlocked+1)+" of 3 unlocked";
 $("missionsList").innerHTML=chapters.map((chapter,i)=>{
  const done=i<unlocked,locked=i>unlocked;
  return '<div class="mission"><div class="mission-icon">'+(done?"✅":locked?"🔒":chapter.icon)+'</div><div><h3>'+chapter.title+'</h3><p>'+chapter.questions.length+' questions · '+(done?"Completed · replay anytime":locked?"Pass previous chapter to unlock":"Available now")+'</p></div><button class="start" data-index="'+i+'" '+(locked?"disabled":"")+'>'+(done?"REPLAY":locked?"LOCKED":i===2?"CHALLENGE":"PLAY")+'</button></div>';
 }).join("");
 document.querySelectorAll(".start:not(:disabled)").forEach(b=>b.addEventListener("click",()=>startMission(Number(b.dataset.index))));
}
function startMission(chapterIndex){
 reviewMode=false;activeChapter=chapterIndex;activeDifficulty=$("lessonDifficulty").value;
 const chapter=chaptersFor(world)[chapterIndex];session=chapter.questions.slice();index=0;correct=0;
 $("quiz").dataset.answered="no";$("quiz").classList.add("show");
 $("quizEyebrow").textContent=chapter.title+" · "+DIFFICULTY[activeDifficulty].label;
 showQuestion();$("quiz").scrollIntoView({behavior:"smooth",block:"center"});
}
function showQuestion(){
 const q=session[index];$("quiz").dataset.world=world;$("quiz").dataset.target=q.a[q.c];$("question").textContent=q.q;$("feedback").textContent="";$("answers").innerHTML="";$("nextQuestion").style.display="none";
 q.a.forEach((answer,i)=>{const btn=document.createElement("button");btn.className="answer";btn.textContent=answer;btn.addEventListener("click",()=>answerQuestion(i,btn));$("answers").appendChild(btn);});
 $("quizEyebrow").textContent=(reviewMode?"Mistake Garden":CHAPTERS[activeChapter])+" · Question "+(index+1)+" of "+session.length;
}
function answerQuestion(choice,btn){
 if($("quiz").dataset.answered==="yes")return;$("quiz").dataset.answered="yes";
 const q=session[index];document.querySelectorAll(".answer").forEach((b,i)=>{b.disabled=true;if(i===q.c)b.classList.add("correct");});
 if(choice===q.c){correct++;if(reviewMode){mistakes.shift();localStorage.setItem("brainverse-mistakes",JSON.stringify(mistakes));saveMistakes();}$("feedback").textContent="Correct! "+q.why;}
 else{btn.classList.add("wrong");if(!reviewMode){mistakes.push({world,q:q.q,a:q.a,c:q.c,why:q.why});localStorage.setItem("brainverse-mistakes",JSON.stringify(mistakes));saveMistakes();}$("feedback").textContent="Not quite. "+q.why;}
 document.dispatchEvent(new CustomEvent("brainverse:answer",{detail:{correct:choice===q.c,world}}));\n $("nextQuestion").style.display="inline-block";$("nextQuestion").textContent=index===session.length-1?(reviewMode?"FINISH REVIEW":"FINISH CHAPTER"):"NEXT QUESTION";
}
function nextQuestion(){
 if($("quiz").dataset.answered!=="yes")return;
 if(index<session.length-1){index++;$("quiz").dataset.answered="no";showQuestion();return;}
 if(reviewMode){$("question").textContent="Review complete!";$("answers").innerHTML="";$("feedback").textContent=correct?"Great job — you corrected the mistake.":"Keep practising. You can review this question again."; $("nextQuestion").style.display="none";return;}
 const rule=DIFFICULTY[activeDifficulty],passed=correct>=rule.pass;
 const base=correct*10+(correct===session.length?10:0),earned=Math.round(base*rule.multiplier);
 xp+=earned;localStorage.setItem("brainverse-xp",String(xp));$("xp").textContent=xp;$("level").textContent=Math.floor(xp/100)+1;
 if(passed){chapterProgress[world]=Math.max(Number(chapterProgress[world]||0),activeChapter+1);localStorage.setItem(progressKey,JSON.stringify(chapterProgress));}
 $("question").textContent=passed?"Chapter cleared! 🎉":"Keep practising! 💪";$("answers").innerHTML="";
 $("feedback").textContent=correct+"/"+session.length+" correct · "+rule.label+" · "+(passed?"Chapter unlocked! ":"Need "+rule.pass+" correct to pass. ")+ "You earned "+earned+" XP.";
 document.dispatchEvent(new CustomEvent("brainverse:missioncomplete",{detail:{world,correct,total:session.length,passed,chapter:activeChapter+1,difficulty:activeDifficulty,earnedXp:earned}}));
 $("nextQuestion").style.display="none";$("dailybar").style.width=Math.min(100,Math.max(35,((xp%100)/50)*100))+"%";$("dailytext").textContent="XP total: "+xp+" · Great progress!";
 renderMissions();
}
document.addEventListener("brainverse:mapnode",e=>{world=e.detail.world;document.querySelectorAll(".world").forEach(b=>b.classList.toggle("active",b.dataset.world===world));renderMissions();$("quiz").classList.remove("show");});
document.querySelectorAll(".world").forEach(b=>b.addEventListener("click",()=>{world=b.dataset.world;document.querySelectorAll(".world").forEach(x=>x.classList.toggle("active",x===b));renderMissions();$("quiz").classList.remove("show");}));
$("lessonDifficulty").addEventListener("change",()=>{if($("quiz").classList.contains("show"))$("quiz").classList.remove("show");});
$("nextQuestion").addEventListener("click",nextQuestion);
$("reviewMistakes").addEventListener("click",()=>{
 if(!mistakes.length){$("mistakeCount").textContent="Your garden is empty. Complete a mission first!";return;}
 const m=mistakes[0];world=m.world;reviewMode=true;session=[{q:m.q,a:m.a,c:m.c,why:m.why}];index=0;correct=0;$("quiz").dataset.answered="no";$("quiz").classList.add("show");showQuestion();$("quiz").scrollIntoView({behavior:"smooth",block:"center"});
});
saveMistakes();renderMissions();

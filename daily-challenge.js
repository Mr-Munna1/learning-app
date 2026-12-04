// Brainverse Stage 18: date-based daily Brain Sprint
(() => {
 "use strict";
 const $=id=>document.getElementById(id);
 const ids=["daily2Date","daily2Progress","daily2Score","daily2Reward","daily2Bar","daily2World","daily2Prompt","daily2Options","daily2Feedback","daily2Next","daily2State"];
 if(ids.some(id=>!$(id)))return;
 const KEY="brainverse-daily-challenge-v2";
 const bank=[
  {world:"Word Woods",icon:"🌳",q:"Which word is an adjective?",a:["Quickly","Bright","Run","Happiness"],c:1,why:"Bright describes a person, place or thing, so it is an adjective."},
  {world:"Word Woods",icon:"🌳",q:"Choose the correct sentence.",a:["They is ready.","They are ready.","They am ready.","They be ready."],c:1,why:"Use “are” with the subject “they”."},
  {world:"Word Woods",icon:"🌳",q:"What is a synonym of “brave”?",a:["Courageous","Careless","Quiet","Tired"],c:0,why:"Brave and courageous have similar meanings."},
  {world:"Math Mountain",icon:"⛰️",q:"What is 12 × 6?",a:["62","72","68","82"],c:1,why:"12 groups of 6 equal 72."},
  {world:"Math Mountain",icon:"⛰️",q:"What is 25% of 200?",a:["25","40","50","75"],c:2,why:"25% is one quarter, and one quarter of 200 is 50."},
  {world:"Math Mountain",icon:"⛰️",q:"Solve: x + 7 = 15.",a:["6","7","8","9"],c:2,why:"Subtract 7 from both sides: x = 8."},
  {world:"Science Station",icon:"🧪",q:"Which gas do plants take in for photosynthesis?",a:["Oxygen","Carbon dioxide","Helium","Hydrogen"],c:1,why:"Plants use carbon dioxide, water and light to make sugars."},
  {world:"Science Station",icon:"🧪",q:"What is the centre of an atom called?",a:["Shell","Cell","Nucleus","Core plate"],c:2,why:"The nucleus is the dense centre of an atom."},
  {world:"Science Station",icon:"🧪",q:"Which force pulls objects toward Earth?",a:["Magnetism","Friction","Gravity","Electricity"],c:2,why:"Earth's gravitational force attracts objects toward its centre."},
  {world:"Code City",icon:"🤖",q:"Which language structures a web page?",a:["HTML","CSS","SQL","Python"],c:0,why:"HTML describes the structure and content of a web page."},
  {world:"Code City",icon:"🤖",q:"Which JavaScript keyword declares a block-scoped variable that can be reassigned?",a:["const","let","static","define"],c:1,why:"Use let when the variable's value may be reassigned."},
  {world:"Code City",icon:"🤖",q:"What does CSS control?",a:["Page styling","Internet speed","Battery health","File storage"],c:0,why:"CSS controls presentation such as colours, spacing and layout."},
  {world:"Curious Galaxy",icon:"🪐",q:"Which is the largest ocean?",a:["Indian","Atlantic","Pacific","Arctic"],c:2,why:"The Pacific Ocean is the largest on Earth."},
  {world:"Curious Galaxy",icon:"🪐",q:"How many days are in a leap year?",a:["365","366","364","367"],c:1,why:"A leap year has 366 days."},
  {world:"Curious Galaxy",icon:"🪐",q:"Which instrument measures temperature?",a:["Barometer","Thermometer","Compass","Ruler"],c:1,why:"A thermometer measures temperature."}
 ];
 const pad=n=>String(n).padStart(2,"0");
 function todayKey(){const d=new Date();return d.getFullYear()+"-"+pad(d.getMonth()+1)+"-"+pad(d.getDate());}
 function hash(s){let h=2166136261;for(let i=0;i<s.length;i++){h^=s.charCodeAt(i);h=Math.imul(h,16777619);}return h>>>0;}
 function makeQuestions(date){
  const offset=hash(date)%bank.length,step=7;
  return [0,1,2].map(i=>bank[(offset+i*step)%bank.length]);
 }
 function readState(){
  try{const value=JSON.parse(localStorage.getItem(KEY)||"null");if(value&&value.date===todayKey()&&Array.isArray(value.questions)&&value.questions.length===3&&Array.isArray(value.answers)&&value.answers.length===3)return value;}catch{}
  return {date:todayKey(),questions:makeQuestions(todayKey()),answers:[null,null,null],index:0,score:0,completed:false,reward:0};
 }
 let state=readState();
 function save(){localStorage.setItem(KEY,JSON.stringify(state));}
 function updateSummary(){
  const answered=state.answers.filter(x=>x!==null).length;
  $("daily2Date").textContent="Daily · "+state.date;
  $("daily2Progress").textContent=answered+" / 3";
  $("daily2Score").textContent=state.score;
  $("daily2Reward").textContent=state.completed?"+"+state.reward+" XP earned":"Up to 25 XP";
  $("daily2Bar").style.width=(answered/3*100)+"%";
 }
 function render(){
  updateSummary();
  const q=state.questions[state.index],selected=state.answers[state.index];
  $("daily2World").textContent=q.icon+" "+q.world+" · Question "+(state.index+1)+" of 3";
  $("daily2Prompt").textContent=q.q;
  $("daily2Options").replaceChildren();
  q.a.forEach((choice,i)=>{
   const button=document.createElement("button");button.type="button";button.textContent=choice;
   if(selected!==null){button.disabled=true;if(i===q.c)button.classList.add("correct");else if(i===selected)button.classList.add("wrong");}
   button.addEventListener("click",()=>answer(i));$("daily2Options").appendChild(button);
  });
  if(state.completed){
   $("daily2Feedback").textContent="Challenge complete! You scored "+state.score+"/3 and earned "+state.reward+" XP. Come back tomorrow for a new sprint.";
   $("daily2Next").disabled=true;$("daily2Next").textContent="COMPLETED TODAY";$("daily2State").textContent="Reward claimed";
  }else if(selected!==null){
   $("daily2Feedback").textContent=(selected===q.c?"Correct! ":"Not quite. ")+q.why;
   $("daily2Next").disabled=false;$("daily2Next").textContent=state.index===2?"FINISH CHALLENGE":"NEXT QUESTION";$("daily2State").textContent="Answer saved";
  }else{
   $("daily2Feedback").textContent="Choose the best answer to continue.";
   $("daily2Next").disabled=true;$("daily2Next").textContent=state.index===2?"FINISH CHALLENGE":"NEXT QUESTION";$("daily2State").textContent="Your turn";
  }
 }
 function answer(choice){
  if(state.completed||state.answers[state.index]!==null)return;
  state.answers[state.index]=choice;
  if(choice===state.questions[state.index].c)state.score++;
  save();render();
 }
 function finish(){
  if(state.completed||state.answers.some(x=>x===null))return;
  state.completed=true;state.reward=state.score*5+(state.score===3?10:0);
  const current=Math.max(0,Number(localStorage.getItem("brainverse-xp")||0));
  const total=current+state.reward;localStorage.setItem("brainverse-xp",String(total));
  if($("xp"))$("xp").textContent=total;if($("level"))$("level").textContent=Math.floor(total/100)+1;
  document.dispatchEvent(new CustomEvent("brainverse:dailychallengecomplete",{detail:{score:state.score,reward:state.reward,date:state.date}}));
  save();render();
 }
 $("daily2Next").addEventListener("click",()=>{
  if(state.completed||state.answers[state.index]===null)return;
  if(state.index<2){state.index++;save();render();}else finish();
 });
 // If the final answer is chosen, the explicit Finish button claims the reward.
 save();render();
})();

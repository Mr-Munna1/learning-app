(() => {
  "use strict";
  const questions = [
    {category:"Word Woods",q:"Which word means the opposite of 'ancient'?",a:["Modern","Old","Historic","Past"],correct:0},
    {category:"Math Mountain",q:"What is 9 × 7?",a:["56","63","72","79"],correct:1},
    {category:"Science Station",q:"Which gas do plants absorb from the air?",a:["Oxygen","Nitrogen","Carbon dioxide","Hydrogen"],correct:2},
    {category:"Code City",q:"Which one is commonly used to style web pages?",a:["HTML","CSS","SQL","Python"],correct:1},
    {category:"Curious Galaxy",q:"Which planet is known as the Red Planet?",a:["Venus","Jupiter","Mars","Mercury"],correct:2},
    {category:"Word Woods",q:"Choose the correctly spelled word.",a:["Definately","Definitely","Definatly","Definetely"],correct:1},
    {category:"Math Mountain",q:"What is half of 86?",a:["42","43","44","46"],correct:1},
    {category:"Science Station",q:"What is the centre of an atom called?",a:["Cell","Nucleus","Core shell","Molecule"],correct:1},
    {category:"Code City",q:"What does 'HTML' mainly define?",a:["Web page structure","Internet speed","Image editing","Computer hardware"],correct:0},
    {category:"Curious Galaxy",q:"How many continents are commonly taught on Earth?",a:["5","6","7","8"],correct:2}
  ];
  const $ = id => document.getElementById(id);
  const ids = ["arenaName1","arenaName2","arenaStart","arenaGame","arenaDisplayName1","arenaDisplayName2","arenaScore1","arenaScore2","arenaPlayerCard1","arenaPlayerCard2","arenaRound","arenaTurnCount","arenaCategory","arenaQuestion","arenaAnswers","arenaStatus","arenaNext"];
  if (ids.some(id => !$(id))) return;
  let names = ["Player 1","Player 2"], scores = [0,0], turn = 0, answered = false, running = false;
  function cleanName(value,fallback){const name=String(value||"").trim().slice(0,18);return name||fallback;}
  function render(){
    const player=turn%2, q=questions[turn];
    $("arenaDisplayName1").textContent=names[0];$("arenaDisplayName2").textContent=names[1];
    $("arenaScore1").textContent=scores[0];$("arenaScore2").textContent=scores[1];
    $("arenaPlayerCard1").classList.toggle("active",player===0);$("arenaPlayerCard2").classList.toggle("active",player===1);
    $("arenaRound").textContent="Round "+(Math.floor(turn/2)+1)+" of 5 · "+names[player]+"'s turn";
    $("arenaTurnCount").textContent="Turn "+(turn+1)+" of 10";
    $("arenaCategory").textContent=q.category.toUpperCase();$("arenaQuestion").textContent=q.q;
    $("arenaAnswers").replaceChildren();
    q.a.forEach((answer,index)=>{const button=document.createElement("button");button.type="button";button.textContent=String.fromCharCode(65+index)+". "+answer;button.addEventListener("click",()=>choose(index,button));$("arenaAnswers").append(button);});
    $("arenaStatus").textContent="Pass the device to "+names[player]+", then choose an answer.";
    $("arenaNext").hidden=true;answered=false;
  }
  function choose(index,button){
    if(answered||!running)return;answered=true;
    const q=questions[turn],player=turn%2;
    Array.from($("arenaAnswers").children).forEach((b,i)=>{b.disabled=true;if(i===q.correct)b.classList.add("correct");});
    if(index===q.correct){scores[player]+=10;$("arenaStatus").textContent="Correct! "+names[player]+" earns 10 points. "+q.a[q.correct]+" is right.";}
    else {button.classList.add("wrong");$("arenaStatus").textContent="Not quite. The correct answer is "+q.a[q.correct]+". No points this turn.";}
    $("arenaScore1").textContent=scores[0];$("arenaScore2").textContent=scores[1];
    $("arenaNext").textContent=turn===9?"SEE FINAL RESULT":"NEXT TURN";$("arenaNext").hidden=false;
  }
  $("arenaStart").addEventListener("click",()=>{
    names=[cleanName($("arenaName1").value,"Player 1"),cleanName($("arenaName2").value,"Player 2")];
    if(names[0].toLowerCase()===names[1].toLowerCase()){ $("arenaStatus").textContent="Please give each player a different name.";return;}
    scores=[0,0];turn=0;running=true;$("arenaGame").hidden=false;$("arenaStart").textContent="RESTART DUEL";render();
  });
  $("arenaNext").addEventListener("click",()=>{
    if(!answered)return;
    if(turn===9){running=false;let result=scores[0]===scores[1]?"It's a tie!":names[scores[0]>scores[1]?0:1]+" wins the Brain Battle!";$("arenaCategory").textContent="DUEL COMPLETE";$("arenaQuestion").textContent=result;$("arenaAnswers").replaceChildren();$("arenaStatus").textContent="Final score: "+names[0]+" "+scores[0]+" — "+names[1]+" "+scores[1]+". Start a new duel to play again.";$("arenaNext").hidden=true;return;}
    turn++;render();
  });
})();
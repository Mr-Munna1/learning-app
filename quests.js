// Brainverse Stage 9: daily quest board and weekly solo tournament
(function(){
 const $=id=>document.getElementById(id);
 const pad=n=>String(n).padStart(2,"0");
 function localDay(d=new Date()){return d.getFullYear()+"-"+pad(d.getMonth()+1)+"-"+pad(d.getDate());}
 function weekKey(d=new Date()){
  const x=new Date(d.getFullYear(),d.getMonth(),d.getDate());
  const day=(x.getDay()+6)%7;x.setDate(x.getDate()-day);
  return localDay(x);
 }
 const safeRead=(key,fallback)=>{try{return JSON.parse(localStorage.getItem(key)||JSON.stringify(fallback));}catch{return fallback;}};
 const today=localDay(),week=weekKey();
 let daily=safeRead("brainverse-daily-quests",{date:today,missions:0,correct:0,xp:0,rewardClaimed:false});
 if(daily.date!==today)daily={date:today,missions:0,correct:0,xp:0,rewardClaimed:false};
 let tournament=safeRead("brainverse-weekly-tournament",{week,xp:0,missions:0,best:0});
 if(tournament.week!==week)tournament={week,xp:0,missions:0,best:Number(tournament.best)||0};
 const questDefs=[
  {id:"mission",icon:"🧭",title:"Complete 1 chapter",goal:1,get:s=>s.missions,unit:"chapter"},
  {id:"correct",icon:"🧠",title:"Answer 5 questions correctly",goal:5,get:s=>s.correct,unit:"answers"},
  {id:"xp",icon:"⚡",title:"Earn 40 XP",goal:40,get:s=>s.xp,unit:"XP"}
 ];
 function save(){localStorage.setItem("brainverse-daily-quests",JSON.stringify(daily));localStorage.setItem("brainverse-weekly-tournament",JSON.stringify(tournament));}
 function render(){
  const completed=questDefs.filter(q=>q.get(daily)>=q.goal).length;
  $("questDate").textContent="Daily · "+today;
  $("dailyQuestReward").textContent=daily.rewardClaimed?"30 XP bonus claimed":"Bonus: 30 XP";
  $("dailyQuestList").innerHTML=questDefs.map(q=>{
   const value=Math.min(q.goal,q.get(daily)),done=value>=q.goal;
   return '<div class="mission"><div class="mission-icon">'+(done?"✅":q.icon)+'</div><div style="flex:1"><h3>'+q.title+'</h3><p>'+value+' / '+q.goal+' '+q.unit+'</p><div class="progress" style="margin:7px 0 0"><i style="width:'+(value/q.goal*100)+'%"></i></div></div><span class="badge">'+(done?"DONE":"IN PROGRESS")+'</span></div>';
  }).join("");
  const xp=tournament.xp,league=xp>=500?"Gold League":xp>=250?"Silver League":"Bronze League",next=xp<100?100:xp<250?250:xp<500?500:500;
  $("weeklyLeague").textContent=league;$("tournamentXp").textContent=xp;$("tournamentMissions").textContent=tournament.missions;$("tournamentBest").textContent=tournament.best;
  $("tournamentBar").style.width=Math.min(100,xp/500*100)+"%";
  $("tournamentMessage").textContent=xp>=500?"Gold League reached! Amazing weekly effort.":(next-xp)+" XP to your next milestone · "+(xp<100?"Bronze":xp<250?"Silver":"Gold")+" target: "+next+" XP.";
 }
 document.addEventListener("brainverse:missioncomplete",e=>{
  const d=e.detail||{},earned=Math.max(0,Number(d.earnedXp)||0);
  daily.missions++;daily.correct+=Math.max(0,Number(d.correct)||0);daily.xp+=earned;
  tournament.xp+=earned;tournament.missions++;
  tournament.best=Math.max(Number(tournament.best)||0,tournament.xp);
  if(!daily.rewardClaimed&&questDefs.every(q=>q.get(daily)>=q.goal)){
   daily.rewardClaimed=true;
   const total=Number(localStorage.getItem("brainverse-xp")||0)+30;
   localStorage.setItem("brainverse-xp",String(total));
   const xpEl=$("xp");if(xpEl)xpEl.textContent=total;
   const levelEl=$("level");if(levelEl)levelEl.textContent=Math.floor(total/100)+1;
   document.dispatchEvent(new CustomEvent("brainverse:questbonus",{detail:{xp:30}}));
  }
  save();render();
 });
 save();render();
})();
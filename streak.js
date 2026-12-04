(() => {
 "use strict";
 const $ = id => document.getElementById(id);
 const required = ["streakCurrent","streakBest","streakDays","streakGrid","streakStatus","reminderTime","saveReminder","clearReminder","reminderStatus"];
 if (required.some(id => !$(id))) return;
 const activityKey = "brainverse-active-days";
 const reminderKey = "brainverse-study-reminder";
 const readDays = () => {
  try { const value = JSON.parse(localStorage.getItem(activityKey) || "[]"); return Array.isArray(value) ? [...new Set(value.filter(x => /^\d{4}-\d{2}-\d{2}$/.test(x)))].sort() : []; }
  catch { return []; }
 };
 const dateKey = date => [date.getFullYear(),String(date.getMonth()+1).padStart(2,"0"),String(date.getDate()).padStart(2,"0")].join("-");
 const parseDay = key => { const [y,m,d] = key.split("-").map(Number); return new Date(y,m-1,d); };
 const dayDiff = (a,b) => Math.round((parseDay(b)-parseDay(a))/86400000);
 let days = readDays();
 function calculateStreak(){
  const today = dateKey(new Date());
  const anchor = days.includes(today) ? today : dateKey(new Date(Date.now()-86400000));
  let current = 0, cursor = anchor;
  while (days.includes(cursor)) { current++; const d=parseDay(cursor); d.setDate(d.getDate()-1); cursor=dateKey(d); }
  let best = 0, run = 0, previous = "";
  days.forEach(day => { run = previous && dayDiff(previous,day)===1 ? run+1 : 1; best=Math.max(best,run); previous=day; });
  return {current: days.includes(today) || days.includes(anchor) ? current : 0,best};
 }
 function render(){
  const today=dateKey(new Date()), stats=calculateStreak();
  $("streakCurrent").textContent=stats.current;
  $("streakBest").textContent=stats.best;
  $("streakDays").textContent=days.length;
  $("streakStatus").textContent=stats.current ? "🔥 You're on a roll!" : "Start a new streak today";
  $("streak").textContent=stats.current;
  const labels=["S","M","T","W","T","F","S"];
  const cells=[];
  for(let i=27;i>=0;i--){
   const d=new Date(); d.setHours(12,0,0,0); d.setDate(d.getDate()-i);
   const key=dateKey(d), active=days.includes(key);
   cells.push('<div class="streak-day'+(active?" active":"")+(key===today?" today":"")+'" title="'+key+(active?" · Learning day":" · No lesson recorded")+'"><small>'+labels[d.getDay()]+'</small><b>'+(active?"✓":d.getDate())+'</b></div>');
  }
  $("streakGrid").innerHTML=cells.join("");
 }
 function saveDays(){localStorage.setItem(activityKey,JSON.stringify(days));render();}
 document.addEventListener("brainverse:missioncomplete",()=>{
  const today=dateKey(new Date()); if(!days.includes(today)){days.push(today);days.sort();saveDays();}
 });
 document.addEventListener("brainverse:storycomplete",()=>{
  const today=dateKey(new Date()); if(!days.includes(today)){days.push(today);days.sort();saveDays();}
 });
 function loadReminder(){
  try { const value=JSON.parse(localStorage.getItem(reminderKey)||"null"); if(value&&/^([01]\d|2[0-3]):[0-5]\d$/.test(value.time||"")){ $("reminderTime").value=value.time; $("reminderStatus").textContent="Daily reminder set for "+value.time+". Keep this page open to receive it."; } }
  catch {}
 }
 $("saveReminder").addEventListener("click",()=>{
  const time=$("reminderTime").value;
  if(!/^([01]\d|2[0-3]):[0-5]\d$/.test(time)){ $("reminderStatus").textContent="Please choose a valid reminder time."; return; }
  localStorage.setItem(reminderKey,JSON.stringify({time,lastDate:""}));
  $("reminderStatus").textContent="Reminder saved for "+time+". It will check while this page stays open.";
 });
 $("clearReminder").addEventListener("click",()=>{
  localStorage.removeItem(reminderKey); $("reminderStatus").textContent="Reminder is off.";
 });
 function checkReminder(){
  let reminder;
  try { reminder=JSON.parse(localStorage.getItem(reminderKey)||"null"); } catch { return; }
  if(!reminder||!reminder.time)return;
  const now=new Date(),today=dateKey(now),current=String(now.getHours()).padStart(2,"0")+":"+String(now.getMinutes()).padStart(2,"0");
  if(current!==reminder.time||reminder.lastDate===today)return;
  reminder.lastDate=today;localStorage.setItem(reminderKey,JSON.stringify(reminder));
  const message="Time for a small Brainverse learning mission!";
  if("Notification" in window && Notification.permission==="granted"){
   try { new Notification("Brainverse study reminder",{body:message}); $("reminderStatus").textContent="Reminder sent. See you in your next lesson!"; }
   catch { $("reminderStatus").textContent=message; }
  } else {
   $("reminderStatus").textContent=message+" (Keep this page open; enable browser notifications for a system alert.)";
  }
 }
 render();loadReminder();checkReminder();setInterval(checkReminder,30000);
})();
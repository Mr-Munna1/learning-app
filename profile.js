// Brainverse Stage 5: player profile, learning analytics, goals and history
(function(){
 const worlds=["Word Woods","Math Mountain","Science Station","Code City","Curious Galaxy"];
 const icons={"Word Woods":"🌳","Math Mountain":"⛰️","Science Station":"🧪","Code City":"🤖","Curious Galaxy":"🪐"};
 const read=(key,fallback)=>{try{return JSON.parse(localStorage.getItem(key)||JSON.stringify(fallback));}catch{return fallback;}};
 const today=()=>new Date().toISOString().slice(0,10);
 const key="brainverse-learning-data";
 let data=read(key,{history:[],daily:{},subjects:{}});
 const el=id=>document.getElementById(id);
 function save(){localStorage.setItem(key,JSON.stringify(data));}
 function render(){
  const history=data.history||[],subjects=data.subjects||{},daily=data.daily||{};
  const total=history.length,correct=history.reduce((s,x)=>s+x.correct,0),questions=history.reduce((s,x)=>s+x.total,0);
  const days=Object.keys(daily).filter(d=>daily[d]>0).length;
  el("dashLessons").textContent=total;
  el("dashAccuracy").textContent=(questions?Math.round(correct/questions*100):0)+"%";
  el("dashDays").textContent=days;
  el("dashboardRank").textContent=total>=20?"🚀 Brain Champion":total>=5?"🧠 Knowledge Seeker":"🌱 Beginner Explorer";
  const date=new Date(),labels=["Sun","Mon","Tue","Wed","Thu","Fri","Sat"],week=[];
  for(let i=6;i>=0;i--){const d=new Date(date);d.setDate(date.getDate()-i);const k=d.toISOString().slice(0,10);week.push({day:labels[d.getDay()],xp:Number(daily[k]||0)});}
  const max=Math.max(20,...week.map(x=>x.xp));
  el("weeklyChart").innerHTML=week.map(x=>'<div style="display:flex;flex-direction:column;align-items:center;justify-content:end;height:100%;gap:6px"><small style="font-size:10px;color:var(--muted)">'+x.xp+'</small><div style="height:'+Math.max(5,x.xp/max*82)+'px;width:100%;max-width:32px;border-radius:8px 8px 3px 3px;background:linear-gradient(180deg,var(--cyan),var(--lime))"></div><small style="font-size:10px;color:var(--muted)">'+x.day+'</small></div>').join("");
  el("weeklyTotal").textContent=week.reduce((s,x)=>s+x.xp,0)+" XP this week";
  el("subjectStats").innerHTML=worlds.map(w=>{const s=subjects[w]||{correct:0,total:0};const pct=s.total?Math.round(s.correct/s.total*100):0;return '<div><div style="display:flex;justify-content:space-between;font-size:12px;margin-bottom:5px"><b>'+icons[w]+' '+w+'</b><span style="color:var(--muted)">'+(s.total?pct+"% · "+s.total+" questions":"Not started")+'</span></div><div class="progress" style="margin:0"><i style="width:'+pct+'%;background:linear-gradient(90deg,var(--lime),var(--cyan))"></i></div></div>';}).join("");
  const goal=Number(localStorage.getItem("brainverse-daily-goal")||50),earned=Number(daily[today()]||0);
  el("goalSelect").value=String(goal);el("goalStatus").textContent=earned+" / "+goal+" XP today";el("goalBar").style.width=Math.min(100,earned/goal*100)+"%";
  el("learningHistory").innerHTML=history.length?history.slice(0,6).map(x=>'<div class="mission"><div class="mission-icon">'+(icons[x.world]||"📘")+'</div><div><h3>'+x.world+'</h3><p>'+x.correct+'/'+x.total+' correct · '+new Date(x.time).toLocaleDateString()+'</p></div><span class="badge">+'+x.xp+' XP</span></div>').join(""):'<p style="color:var(--muted);font-size:12px">No missions yet. Complete your first mission to start your history.</p>';
  const names={first:"🌱 First Steps",five:"🔥 Mission Maker",xp250:"⚡ XP Hunter",coin100:"🪙 Coin Collector",perfect:"💎 Perfect Run"};
  const badges=read("brainverse-badges",[]);
  el("badgeCount").textContent=badges.length+" unlocked";
  el("badgeCollection").innerHTML=badges.length?badges.map(b=>'<span class="achievement">'+(names[b]||b)+'</span>').join(""):'<span style="font-size:12px;color:var(--muted)">Your first badge is waiting. Complete a mission!</span>';
 }
 document.addEventListener("brainverse:missioncomplete",e=>{
  const d=e.detail||{},earned=Math.max(0,Number(d.correct)||0)*10+((d.correct===d.total)?10:0),day=today();
  data.history.unshift({world:d.world,correct:Number(d.correct)||0,total:Number(d.total)||0,xp:earned,time:Date.now()});data.history=data.history.slice(0,50);
  data.daily[day]=(Number(data.daily[day])||0)+earned;
  const s=data.subjects[d.world]||(data.subjects[d.world]={correct:0,total:0});
  s.correct+=Number(d.correct)||0;s.total+=Number(d.total)||0;save();render();
 });
 el("goalSelect").addEventListener("change",e=>{localStorage.setItem("brainverse-daily-goal",e.target.value);render();});
 document.addEventListener("brainverse:profile-refresh",render);
 render();
})();
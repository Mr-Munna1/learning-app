// Brainverse Stage 4: explorer identity, coins and achievement badges
(function(){
 const get=(k,d)=>localStorage.getItem(k)??d;
 let coins=Number(get("brainverse-coins","0"));
 let avatar=get("brainverse-avatar","🧑‍🚀");
 let badges=JSON.parse(get("brainverse-badges","[]"));
 const all=[{id:"first",label:"🌱 First Steps",test:s=>s.missions>=1},{id:"five",label:"🔥 Mission Maker",test:s=>s.missions>=5},{id:"xp250",label:"⚡ XP Hunter",test:s=>s.xp>=250},{id:"coin100",label:"🪙 Coin Collector",test:s=>s.coins>=100},{id:"perfect",label:"💎 Perfect Run",test:s=>s.perfect>=1}];
 let stats=JSON.parse(get("brainverse-stats",'{"missions":0,"perfect":0}'));
 function render(){
  document.getElementById("coinCount").textContent="🪙 "+coins+" coins";
  document.getElementById("profileXp").textContent="⚡ "+(Number(localStorage.getItem("brainverse-xp")||120))+" XP";
  document.getElementById("profileLevel").textContent="🏅 Level "+(Math.floor(Number(localStorage.getItem("brainverse-xp")||120)/100)+1);
  document.querySelectorAll(".avatar-choice").forEach(b=>b.classList.toggle("selected",b.dataset.avatar===avatar));
  const list=document.getElementById("achievementList");list.innerHTML="";
  const earned=all.filter(b=>badges.includes(b.id));
  (earned.length?earned:[{label:"🌱 First Steps · Complete a mission"}]).forEach(b=>{const s=document.createElement("span");s.className="achievement";s.textContent=b.label;list.appendChild(s);});
  const sideAvatar=document.querySelector(".side .avatar");if(sideAvatar)sideAvatar.textContent=avatar;
 }
 document.getElementById("avatarGrid").addEventListener("click",e=>{
  const b=e.target.closest("button[data-avatar]");if(!b)return;
  avatar=b.dataset.avatar;localStorage.setItem("brainverse-avatar",avatar);render();
 });
 document.addEventListener("brainverse:missioncomplete",e=>{
  const detail=e.detail||{};const earnedCoins=Math.max(0,Number(detail.correct)||0)*5;
  coins+=earnedCoins;stats.missions++;if(detail.correct===detail.total)stats.perfect++;
  localStorage.setItem("brainverse-coins",String(coins));localStorage.setItem("brainverse-stats",JSON.stringify(stats));
  const xp=Number(localStorage.getItem("brainverse-xp")||120);
  all.forEach(b=>{if(b.test({missions:stats.missions,perfect:stats.perfect,xp,coins})&&!badges.includes(b.id))badges.push(b.id);});
  localStorage.setItem("brainverse-badges",JSON.stringify(badges));render();
 });
 render();
})();
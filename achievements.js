// Brainverse Stage 20: achievement collection, hidden discoveries and one-time coin milestones
(function(){
 'use strict';
 const KEY='brainverse-achievements-v2';
 const definitions=[
  {id:'first-lesson',icon:'🌱',name:'First Footstep',desc:'Complete your first lesson.',test:s=>s.missions>=1,coins:10},
  {id:'mission-five',icon:'🧭',name:'Quest Starter',desc:'Complete 5 lessons.',test:s=>s.missions>=5,coins:15},
  {id:'mission-ten',icon:'🗺️',name:'World Traveller',desc:'Complete 10 lessons.',test:s=>s.missions>=10,coins:20},
  {id:'xp-250',icon:'⚡',name:'Energy Builder',desc:'Earn 250 total XP.',test:s=>s.xp>=250,coins:15},
  {id:'xp-1000',icon:'🚀',name:'XP Voyager',desc:'Earn 1,000 total XP.',test:s=>s.xp>=1000,coins:30},
  {id:'perfect-one',icon:'💎',name:'Flawless Spark',desc:'Finish a lesson with every answer correct.',test:s=>s.perfect>=1,coins:20},
  {id:'perfect-five',icon:'👑',name:'Perfectionist',desc:'Get five perfect lesson runs.',test:s=>s.perfect>=5,coins:35},
  {id:'coin-100',icon:'🪙',name:'Pocket Collector',desc:'Hold 100 coins.',test:s=>s.coins>=100,coins:15},
  {id:'coin-500',icon:'💰',name:'Treasure Keeper',desc:'Hold 500 coins.',test:s=>s.coins>=500,coins:35},
  {id:'story-one',icon:'📖',name:'Story Seeker',desc:'Complete a story in any world.',test:s=>s.stories>=1,coins:15},
  {id:'story-five',icon:'🌌',name:'Legend of Five Worlds',desc:'Complete stories in all five worlds.',test:s=>s.stories>=5,coins:50},
  {id:'chapter-five',icon:'🧩',name:'Checkpoint Climber',desc:'Unlock at least five chapters across the worlds.',test:s=>s.chapters>=5,coins:25},
  {id:'daily-sprint',icon:'🎯',name:'Brain Sprinter',desc:'Finish a Daily Brain Sprint.',test:s=>s.daily>=1,coins:15},
  {id:'secret-night',icon:'🌙',name:'Moonlit Mind',desc:'Secret: complete a lesson between 00:00 and 04:59.',test:s=>s.night,hidden:true,coins:25},
  {id:'secret-comeback',icon:'🔥',name:'Comeback Hero',desc:'Secret: return and complete a lesson after a gap of at least 3 days.',test:s=>s.comeback,hidden:true,coins:30}
 ];
 const read=()=>{try{const x=JSON.parse(localStorage.getItem(KEY)||'{}');return {earned:Array.isArray(x.earned)?x.earned:[],claimed:Array.isArray(x.claimed)?x.claimed:[],lastLesson:Number(x.lastLesson)||0,night:!!x.night,comeback:!!x.comeback};}catch{return {earned:[],claimed:[],lastLesson:0,night:false,comeback:false};}};
 let state=read();const el=id=>document.getElementById(id);
 const safeRead=(key,fallback)=>{try{return JSON.parse(localStorage.getItem(key)||JSON.stringify(fallback));}catch{return fallback;}};
 function stats(){const mission=safeRead('brainverse-stats',{missions:0,perfect:0}),stories=safeRead('brainverse-stories',{}),chapters=safeRead('brainverse-chapter-progress',{}),daily=safeRead('brainverse-daily-challenge-v2',{});return {missions:Number(mission.missions)||0,perfect:Number(mission.perfect)||0,xp:Math.max(0,Number(localStorage.getItem('brainverse-xp')||120)),coins:Math.max(0,Number(localStorage.getItem('brainverse-coins')||0)),stories:Object.keys(stories).length,chapters:Object.values(chapters).reduce((a,n)=>a+Math.max(0,Number(n)||0),0),daily:daily.completed?1:0,night:state.night,comeback:state.comeback};}
 function save(){localStorage.setItem(KEY,JSON.stringify(state));}
 function evaluate(){const s=stats();definitions.forEach(d=>{if(d.test(s)&&!state.earned.includes(d.id))state.earned.push(d.id);});save();render();}
 function render(){const earned=definitions.filter(d=>state.earned.includes(d.id)),claimed=state.claimed.reduce((sum,id)=>sum+(definitions.find(d=>d.id===id)?.coins||0),0),hidden=definitions.filter(d=>d.hidden&&!state.earned.includes(d.id)).length;el('achievementEarned').textContent=earned.length+' / '+definitions.length;el('achievementBonus').textContent=claimed;el('achievementHidden').textContent=hidden;el('achievementProgress').style.width=(earned.length/definitions.length*100)+'%';el('achievementRank').textContent=earned.length>=12?'LEGEND EXPLORER':earned.length>=7?'MASTER EXPLORER':earned.length>=3?'RISING EXPLORER':'ROOKIE EXPLORER';
  el('achievementGrid').innerHTML=definitions.map(d=>{const open=state.earned.includes(d.id),done=state.claimed.includes(d.id),conceal=d.hidden&&!open;return '<article class="achievement-card '+(open?'earned':'')+(conceal?' hidden':'')+'"><div class="medal">'+(conceal?'❔':d.icon)+'</div><strong>'+(conceal?'Hidden Achievement':d.name)+'</strong><small>'+(conceal?'Complete a surprising action to discover this badge.':d.desc)+'</small><small class="reward">'+(open?(done?'✓ Reward claimed':'🪙 '+d.coins+' bonus coins available'):'🔒 Not unlocked')+'</small></article>';}).join('');
  const available=earned.filter(d=>!state.claimed.includes(d.id)).length;el('claimAchievementRewards').disabled=available===0;el('achievementStatus').textContent=available?available+' milestone reward(s) ready to claim':earned.length?'All unlocked rewards claimed':'Keep learning to unlock achievements';}
 el('claimAchievementRewards').addEventListener('click',()=>{const ready=definitions.filter(d=>state.earned.includes(d.id)&&!state.claimed.includes(d.id));if(!ready.length)return;state.claimed.push(...ready.map(d=>d.id));save();const bonus=ready.reduce((n,d)=>n+d.coins,0);const total=Math.max(0,Number(localStorage.getItem('brainverse-coins')||0))+bonus;localStorage.setItem('brainverse-coins',String(total));const coin=el('coinCount');if(coin)coin.textContent='🪙 '+total+' coins';el('achievementStatus').textContent='Claimed '+bonus+' bonus coins!';render();document.dispatchEvent(new CustomEvent('brainverse:profile-refresh'));});
 document.addEventListener('brainverse:missioncomplete',()=>{const now=Date.now(),gap=state.lastLesson?now-state.lastLesson:0;if(gap>=3*24*60*60*1000)state.comeback=true;const hour=new Date().getHours();if(hour>=0&&hour<5)state.night=true;state.lastLesson=now;save();evaluate();});
 document.addEventListener('brainverse:storycomplete',evaluate);document.addEventListener('brainverse:dailychallengecomplete',evaluate);document.addEventListener('brainverse:profile-refresh',evaluate);
 evaluate();
})();

// Brainverse Stage 19: free XP milestone reward track
(function(){
 'use strict';
 const KEY='brainverse-battlepass-v1';
 const tiers=[
  {id:'trail-coins',xp:100,icon:'🪙',name:'Starter Stash',detail:'+30 coins',coins:30},
  {id:'comet-trail',xp:250,icon:'✨',name:'Comet Trail',detail:'Explorer accessory',accessory:'✨ Comet Trail'},
  {id:'builder-coins',xp:450,icon:'🪙',name:'Builder Stash',detail:'+50 coins',coins:50},
  {id:'milestone-badge',xp:700,icon:'🏅',name:'Rising Scholar',detail:'Battle Pass badge',badge:'🏅 Rising Scholar'},
  {id:'star-coins',xp:1000,icon:'🪙',name:'Star Stash',detail:'+80 coins',coins:80},
  {id:'halo',xp:1400,icon:'🌟',name:'Starlight Halo',detail:'Explorer accessory',accessory:'🌟 Starlight Halo'},
  {id:'galaxy-coins',xp:1850,icon:'🪙',name:'Galaxy Stash',detail:'+120 coins',coins:120},
  {id:'galaxy-crown',xp:2400,icon:'👑',name:'Galaxy Crown',detail:'Legendary accessory',accessory:'👑 Galaxy Crown'}
 ];
 const read=()=>{try{const x=JSON.parse(localStorage.getItem(KEY)||'{}');return {claimed:Array.isArray(x.claimed)?x.claimed:[],accessories:Array.isArray(x.accessories)?x.accessories:[],equipped:typeof x.equipped==='string'?x.equipped:''};}catch{return {claimed:[],accessories:[],equipped:''};}};
 let state=read(); const el=id=>document.getElementById(id);
 const xpNow=()=>Math.max(0,Number(localStorage.getItem('brainverse-xp')||120));
 function save(){localStorage.setItem(KEY,JSON.stringify(state));}
 function render(){
  const xp=xpNow(),unlocked=tiers.filter(t=>xp>=t.xp).length,claimed=state.claimed.length;
  el('bpTotalXp').textContent=xp;el('bpUnlocked').textContent=unlocked+' / '+tiers.length;el('bpClaimed').textContent=claimed;
  const next=tiers.find(t=>xp<t.xp);const prior=tiers[tiers.length-1].xp;
  const pct=next?Math.max(0,Math.min(100,(xp/(next.xp))*100)):100;
  el('bpProgress').style.width=pct+'%';
  el('bpTrack').innerHTML=tiers.map((t,i)=>{const open=xp>=t.xp,done=state.claimed.includes(t.id);return '<article class="bp-tier '+(done?'claimed':open?'unlocked':'')+'"><small>LEVEL '+(i+1)+' · '+t.xp.toLocaleString()+' XP</small><strong>'+t.icon+' '+t.name+'</strong><small>'+t.detail+'</small><button type="button" data-claim="'+t.id+'" '+(!open||done?'disabled':'')+'>'+(done?'CLAIMED':open?'CLAIM REWARD':'LOCKED')+'</button></article>';}).join('');
  const select=el('bpAccessory'),current=state.equipped;select.innerHTML='<option value="">No accessory</option>'+state.accessories.map(a=>'<option value="'+a.replace(/&/g,'&amp;').replace(/"/g,'&quot;')+'">'+a+'</option>').join('');select.value=state.accessories.includes(current)?current:'';
  el('bpAccessoryStatus').textContent=select.value?'Equipped: '+select.value:'No accessory equipped';
  const sideAvatar=document.querySelector('.side .avatar');if(sideAvatar){sideAvatar.textContent=localStorage.getItem('brainverse-avatar')||'🧑‍🚀';sideAvatar.title=current||'Explorer';}
  const badge=el('bpAccessoryStatus');badge.setAttribute('aria-label',badge.textContent);
 }
 el('bpTrack').addEventListener('click',e=>{const btn=e.target.closest('[data-claim]');if(!btn)return;const t=tiers.find(x=>x.id===btn.dataset.claim);if(!t||xpNow()<t.xp||state.claimed.includes(t.id))return;
  // Record the claim before applying the one-time reward, preventing repeat payouts.
  state.claimed.push(t.id);if(t.accessory&&!state.accessories.includes(t.accessory))state.accessories.push(t.accessory);save();
  if(t.coins){const coins=Math.max(0,Number(localStorage.getItem('brainverse-coins')||0))+t.coins;localStorage.setItem('brainverse-coins',String(coins));const coin=el('coinCount');if(coin)coin.textContent='🪙 '+coins+' coins';}
  if(t.badge){const badges=(()=>{try{return JSON.parse(localStorage.getItem('brainverse-badges')||'[]')}catch{return []}})();if(!badges.includes('bp-rising-scholar'))badges.push('bp-rising-scholar');localStorage.setItem('brainverse-badges',JSON.stringify(badges));}
  render();document.dispatchEvent(new CustomEvent('brainverse:profile-refresh'));
 });
 el('bpAccessory').addEventListener('change',e=>{state.equipped=e.target.value;save();render();});
 document.addEventListener('brainverse:missioncomplete',render);
 document.addEventListener('brainverse:dailychallengecomplete',render);
 render();
})();

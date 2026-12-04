// Brainverse Stage 21: explorer avatar customization studio
(function(){
 'use strict';
 const KEY='brainverse-avatar-studio-v1';
 const catalog=[
  {id:'comet',cat:'accessory',icon:'✨',name:'Comet Spark',cost:60,addon:'✨'},
  {id:'leaf',cat:'accessory',icon:'🍃',name:'Forest Leaf',cost:45,addon:'🍃'},
  {id:'crown',cat:'accessory',icon:'👑',name:'Mini Crown',cost:120,addon:'👑'},
  {id:'glasses',cat:'accessory',icon:'🕶️',name:'Cool Shades',cost:80,addon:'🕶️'},
  {id:'comet-frame',cat:'frame',icon:'💠',name:'Comet Frame',cost:70,frame:'frame-comet'},
  {id:'royal-frame',cat:'frame',icon:'🏆',name:'Royal Frame',cost:130,frame:'frame-royal'},
  {id:'neon-frame',cat:'frame',icon:'💗',name:'Neon Frame',cost:100,frame:'frame-neon'},
  {id:'ocean',cat:'theme',icon:'🌊',name:'Ocean Pulse',cost:90,colors:['#72e0df','#72a9ff']},
  {id:'sunrise',cat:'theme',icon:'🌅',name:'Sunrise Glow',cost:90,colors:['#ffd36e','#ff8eb7']},
  {id:'forest',cat:'theme',icon:'🌿',name:'Forest Quest',cost:90,colors:['#c9f36a','#72e0a5']}
 ];
 const read=()=>{try{const x=JSON.parse(localStorage.getItem(KEY)||'{}');return {owned:Array.isArray(x.owned)?x.owned:['default'],equipped:x.equipped&&typeof x.equipped==='object'?x.equipped:{accessory:'',frame:'',theme:''}};}catch{return {owned:['default'],equipped:{accessory:'',frame:'',theme:''}};}};
 let state=read(),category='accessory';const el=id=>document.getElementById(id);const coins=()=>Math.max(0,Number(localStorage.getItem('brainverse-coins')||0));
 function save(){localStorage.setItem(KEY,JSON.stringify(state));}
 function applyTheme(){const item=catalog.find(x=>x.id===state.equipped.theme);const root=document.documentElement;if(item&&item.colors){root.style.setProperty('--lime',item.colors[0]);root.style.setProperty('--cyan',item.colors[1]);}else{root.style.setProperty('--lime','#c9f36a');root.style.setProperty('--cyan','#72e0df');}}
 function render(){const avatar=localStorage.getItem('brainverse-avatar')||'🧑‍🚀';const accessory=catalog.find(x=>x.id===state.equipped.accessory);const frame=catalog.find(x=>x.id===state.equipped.frame);const theme=catalog.find(x=>x.id===state.equipped.theme);const preview=el('studioAvatarPreview');preview.childNodes[0].textContent=avatar;preview.className='studio-avatar '+(frame?.frame||'');el('studioAddon').textContent=accessory?.addon||'';el('studioName').textContent=localStorage.getItem('brainverse-player-name')||'Your Explorer';el('studioLook').textContent=[accessory?.name,frame?.name].filter(Boolean).join(' · ')||'Default explorer look';el('studioThemeLabel').textContent='Theme: '+(theme?.name||'Brainverse');el('studioWallet').textContent='🪙 '+coins()+' coins';
  document.querySelectorAll('.studio-tab').forEach(b=>b.classList.toggle('active',b.dataset.category===category));el('studioItems').innerHTML=catalog.filter(x=>x.cat===category).map(x=>{const owned=state.owned.includes(x.id),selected=state.equipped[category]===x.id;return '<article class="studio-item '+(selected?'selected':'')+'"><div class="item-icon">'+x.icon+'</div><strong>'+x.name+'</strong><small>'+(owned?'Owned':x.cost+' coins')+'</small><button type="button" data-item="'+x.id+'" '+(!owned&&coins()<x.cost?'disabled':'')+'>'+(selected?'EQUIPPED':owned?'EQUIP':'BUY & EQUIP')+'</button></article>';}).join('');applyTheme();}
 el('studioTabs').addEventListener('click',e=>{const b=e.target.closest('[data-category]');if(!b)return;category=b.dataset.category;render();});
 el('studioItems').addEventListener('click',e=>{const b=e.target.closest('[data-item]');if(!b)return;const item=catalog.find(x=>x.id===b.dataset.item);if(!item)return;if(!state.owned.includes(item.id)){if(coins()<item.cost){el('studioStatus').textContent='Not enough coins yet. Complete lessons to earn more.';return;}const balance=coins()-item.cost;localStorage.setItem('brainverse-coins',String(balance));state.owned.push(item.id);}state.equipped[category]=item.id;save();const coin=el('coinCount');if(coin)coin.textContent='🪙 '+coins()+' coins';el('studioStatus').textContent=item.name+' is now equipped!';render();});
 document.addEventListener('brainverse:profile-refresh',render);document.addEventListener('brainverse:missioncomplete',render);document.addEventListener('brainverse:storycomplete',render);document.addEventListener('brainverse:dailychallengecomplete',render);document.addEventListener('brainverse:avatarchange',render);
 const avatarGrid=el('avatarGrid');if(avatarGrid)avatarGrid.addEventListener('click',()=>setTimeout(render,0));render();
})();

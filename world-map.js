// Brainverse Stage 3: persistent checkpoint map for each learning world
(function(){
 const worlds={
  "Word Woods":{icon:"🌳",nodes:["First Words","Sentence Path","Grammar Grove","Word Woods Boss"]},
  "Math Mountain":{icon:"⛰️",nodes:["Number Trail","Pattern Bridge","Problem Peak","Mountain Boss"]},
  "Science Station":{icon:"🧪",nodes:["Lab Basics","Living Things","Matter Mission","Science Boss"]},
  "Code City":{icon:"🤖",nodes:["Logic Lane","HTML Avenue","JavaScript Junction","Code City Boss"]},
  "Curious Galaxy":{icon:"🪐",nodes:["Earth Orbit","World Wonders","Space Signals","Galaxy Boss"]}
 };
 const key="brainverse-map-progress";
 let progress=JSON.parse(localStorage.getItem(key)||"{}");
 let current="Word Woods";
 const track=document.getElementById("mapTrack");
 function completed(){return Number(progress[current]||0);}
 function render(){
  const w=worlds[current];if(!track)return;
  document.getElementById("mapWorldTitle").textContent=w.icon+" "+current+" Trail";
  const n=completed();
  document.getElementById("mapProgress").textContent=n>=4?"World completed! You mastered every checkpoint.":(n+1)+" of 4 checkpoints available · "+n+" completed.";
  track.innerHTML="";
  w.nodes.forEach((name,i)=>{
   const done=i<n,open=i===n,btn=document.createElement("button");
   btn.className="map-node"+(done?" completed":open?" unlocked":"");
   btn.disabled=!done&&!open;
   btn.innerHTML='<span class="node-icon">'+(done?"✨":open?"🧭":"🔒")+'</span><strong>'+name+'</strong><small>'+(done?"Completed":open?"Tap to view missions":"Complete previous checkpoint")+'</small>';
   btn.addEventListener("click",()=>{if(!open)return;document.dispatchEvent(new CustomEvent("brainverse:mapnode",{detail:{world:current,checkpoint:i}}));document.getElementById("missionTitle").scrollIntoView({behavior:"smooth",block:"center"});});
   track.appendChild(btn);
   if(i<3){const line=document.createElement("span");line.className="map-line"+(done?" done":"");track.appendChild(line);}
  });
 }
 document.addEventListener("brainverse:worldchange",e=>{if(worlds[e.detail.world]){current=e.detail.world;render();}});
 document.addEventListener("brainverse:missioncomplete",e=>{
  if(!worlds[e.detail.world]||e.detail.passed===false)return;
  progress[e.detail.world]=Math.min(4,(Number(progress[e.detail.world]||0)+1));
  localStorage.setItem(key,JSON.stringify(progress));current=e.detail.world;render();
 });
 render();
})();
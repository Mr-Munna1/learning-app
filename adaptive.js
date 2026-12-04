(() => {
 "use strict";
 const $=id=>document.getElementById(id);
 const ids=["adaptiveLabel","adaptiveTitle","adaptiveReason","adaptiveAccuracy","applyAdaptive","lessonDifficulty"];
 if(ids.some(id=>!$(id)))return;
 const KEY="brainverse-adaptive-history";
 const names={"Word Woods":"English & communication","Math Mountain":"Math & logic","Science Station":"Science","Code City":"Programming","Curious Galaxy":"General knowledge"};
 let world="Word Woods",recommended="normal",history={};
 try{history=JSON.parse(localStorage.getItem(KEY)||"{}");if(!history||typeof history!=="object"||Array.isArray(history))history={};}catch{history={};}
 function chooseLevel(attempts){
  const recent=attempts.slice(-3),answered=recent.reduce((n,x)=>n+x.total,0),right=recent.reduce((n,x)=>n+x.correct,0);
  const accuracy=answered?Math.round(right/answered*100):null;
  if(accuracy===null)return {level:"normal",accuracy:null,reason:"Complete a chapter to help your coach understand your current level."};
  if(accuracy>=85)return {level:"hard",accuracy,reason:"Excellent work in "+names[world]+". Your recent accuracy is strong, so try a tougher challenge."};
  if(accuracy>=60)return {level:"normal",accuracy,reason:"You are building a solid foundation. Keep practising at Normal and aim for a higher score."};
  return {level:"easy",accuracy,reason:"Let's strengthen the basics first. Easy gives you room to practise before moving up."};
 }
 function render(){
  const attempts=Array.isArray(history[world])?history[world]:[],choice=chooseLevel(attempts);
  recommended=choice.level;
  $("adaptiveLabel").textContent=choice.accuracy===null?"Getting to know you":choice.level.toUpperCase()+" recommended";
  $("adaptiveTitle").textContent=choice.accuracy===null?"Your first mission is your baseline":choice.level==="hard"?"Ready for a bigger challenge?":choice.level==="easy"?"Let's build confidence step by step":"Keep your momentum going";
  $("adaptiveReason").textContent=choice.reason;
  $("adaptiveAccuracy").textContent=choice.accuracy===null?"No results yet":choice.accuracy+"% recent accuracy · "+attempts.length+" chapters";
  $("applyAdaptive").textContent="USE "+choice.level.toUpperCase()+" LEVEL";
 }
 $("applyAdaptive").addEventListener("click",()=>{
  $("lessonDifficulty").value=recommended;
  $("adaptiveReason").textContent="Recommended "+recommended+" level selected for "+world+". Start a chapter to practise.";
 });
 document.addEventListener("brainverse:worldchange",e=>{world=e.detail&&e.detail.world||world;render();});
 document.addEventListener("brainverse:missioncomplete",e=>{
  const d=e.detail||{};
  if(!d.world||!Number.isFinite(Number(d.total))||Number(d.total)<=0)return;
  const list=Array.isArray(history[d.world])?history[d.world]:[];
  list.push({correct:Math.max(0,Number(d.correct)||0),total:Number(d.total),time:Date.now(),difficulty:d.difficulty||"normal"});
  history[d.world]=list.slice(-10);
  localStorage.setItem(KEY,JSON.stringify(history));
  if(d.world===world)render();
 });
 render();
})();
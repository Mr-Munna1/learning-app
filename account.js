// Brainverse Stage 6: local learner profile and portable progress backup
(function(){
 const PREFIX="brainverse-";
 const $=id=>document.getElementById(id);
 const nameKey="brainverse-player-name";
 const status=(message,ok=true)=>{ $("backupStatus").textContent=message;$("backupStatus").style.color=ok?"var(--cyan)":"var(--pink)"; };
 $("playerName").value=localStorage.getItem(nameKey)||"";
 $("savePlayerName").addEventListener("click",()=>{
  const name=$("playerName").value.trim();
  if(!name){$("profileSaved").textContent="Please enter a name";return;}
  localStorage.setItem(nameKey,name);
  $("profileSaved").textContent="Saved: "+name;
  document.dispatchEvent(new CustomEvent("brainverse:profile-refresh"));
 });
 if(localStorage.getItem(nameKey))$("profileSaved").textContent="Saved: "+localStorage.getItem(nameKey);
 $("exportBackup").addEventListener("click",()=>{
  const data={app:"BRAINVERSE",backupVersion:1,createdAt:new Date().toISOString(),data:{}};
  for(let i=0;i<localStorage.length;i++){
   const key=localStorage.key(i);
   if(key&&key.startsWith(PREFIX))data.data[key]=localStorage.getItem(key);
  }
  const blob=new Blob([JSON.stringify(data,null,2)],{type:"application/json"});
  const url=URL.createObjectURL(blob),a=document.createElement("a");
  a.href=url;a.download="brainverse-progress-backup.json";document.body.appendChild(a);a.click();a.remove();URL.revokeObjectURL(url);
  status("Backup file created. Keep it safe so you can restore your progress later.");
 });
 $("chooseBackup").addEventListener("click",()=>$("backupFile").click());
 $("backupFile").addEventListener("change",async e=>{
  const file=e.target.files&&e.target.files[0];if(!file)return;
  try{
   if(file.size>2*1024*1024)throw new Error("Backup file is too large.");
   const parsed=JSON.parse(await file.text());
   if(parsed.app!=="BRAINVERSE"||parsed.backupVersion!==1||!parsed.data||typeof parsed.data!=="object"||Array.isArray(parsed.data))throw new Error("This is not a supported BRAINVERSE backup.");
   const entries=Object.entries(parsed.data);
   if(!entries.length||entries.some(([k,v])=>!k.startsWith(PREFIX)||typeof v!=="string"))throw new Error("Backup contents are invalid.");
   if(!confirm("Restore this backup? Your current Brainverse progress on this browser will be replaced."))return;
   for(let i=localStorage.length-1;i>=0;i--){const key=localStorage.key(i);if(key&&key.startsWith(PREFIX))localStorage.removeItem(key);}
   entries.forEach(([k,v])=>localStorage.setItem(k,v));
   status("Backup restored successfully. Reloading your Brainverse profile…");
   setTimeout(()=>location.reload(),500);
  }catch(err){status(err.message||"Could not read this backup file.",false);}
  finally{e.target.value="";}
 });
})();
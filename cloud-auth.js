// Brainverse Stage 7: Supabase email authentication and private progress sync
(function(){
 const $=id=>document.getElementById(id);
 const PREFIX="brainverse-";
 const status=(msg,ok=true)=>{const node=$("cloudStatus");node.textContent=msg;node.style.color=ok?"var(--cyan)":"var(--pink)";};
 const config=window.BRAINVERSE_SUPABASE_CONFIG||{};
 const ready=config.url&&config.anonKey&&!config.url.includes("YOUR_")&&!config.anonKey.includes("YOUR_")&&window.supabase;
 if(!ready){status("Cloud is not connected yet. Add your Supabase Project URL and public anon/publishable key to supabase-config.js, then run supabase-schema.sql. Local learning still works.");return;}
 const client=window.supabase.createClient(config.url,config.anonKey);
 const credentials=()=>({email:$("cloudEmail").value.trim(),password:$("cloudPassword").value});
 async function run(action){
  try{const result=await action();if(result.error)throw result.error;return result.data;}
  catch(error){status(error.message||"Something went wrong. Please try again.",false);return null;}
 }
 $("cloudSignup").addEventListener("click",async()=>{
  const c=credentials();if(!c.email||c.password.length<8){status("Enter a valid email and a password with at least 8 characters.",false);return;}
  const data=await run(()=>client.auth.signUp(c));if(data)status(data.session?"Account created and signed in.":"Account created. Check your email to confirm, then sign in.");
 });
 $("cloudLogin").addEventListener("click",async()=>{
  const c=credentials();if(!c.email||!c.password){status("Enter your email and password.",false);return;}
  const data=await run(()=>client.auth.signInWithPassword(c));if(data)status("Signed in as "+data.user.email+". You can now sync your progress.");
 });
 $("cloudLogout").addEventListener("click",async()=>{const data=await run(()=>client.auth.signOut());if(data!==null)status("Signed out. Your local progress remains on this device.");});
 async function currentUser(){const result=await client.auth.getUser();if(result.error)throw result.error;if(!result.data.user)throw new Error("Please sign in first.");return result.data.user;}
 function localProgress(){const progress={};for(let i=0;i<localStorage.length;i++){const key=localStorage.key(i);if(key&&key.startsWith(PREFIX))progress[key]=localStorage.getItem(key);}return progress;}
 $("cloudUpload").addEventListener("click",async()=>{
  try{const user=await currentUser();const row={id:user.id,progress:localProgress(),updated_at:new Date().toISOString()};
   const result=await client.from("brainverse_profiles").upsert(row,{onConflict:"id"});if(result.error)throw result.error;
   status("Progress synced securely to your account.");
  }catch(error){status(error.message||"Cloud sync failed.",false);}
 });
 $("cloudDownload").addEventListener("click",async()=>{
  try{const user=await currentUser();const result=await client.from("brainverse_profiles").select("progress").eq("id",user.id).maybeSingle();if(result.error)throw result.error;
   if(!result.data){status("No cloud backup found for this account yet.");return;}
   const progress=result.data.progress;if(!progress||typeof progress!=="object"||Array.isArray(progress)||Object.entries(progress).some(([k,v])=>!k.startsWith(PREFIX)||typeof v!=="string"))throw new Error("Cloud progress data is invalid.");
   if(!confirm("Restore cloud progress? Current Brainverse progress in this browser will be replaced."))return;
   for(let i=localStorage.length-1;i>=0;i--){const key=localStorage.key(i);if(key&&key.startsWith(PREFIX))localStorage.removeItem(key);}
   Object.entries(progress).forEach(([k,v])=>localStorage.setItem(k,v));
   status("Cloud progress restored. Reloading…");setTimeout(()=>location.reload(),500);
  }catch(error){status(error.message||"Cloud restore failed.",false);}
 });
 client.auth.getSession().then(({data,error})=>{if(error)status(error.message,false);else if(data.session)status("Signed in as "+data.session.user.email+".");});
 client.auth.onAuthStateChange((_event,session)=>{if(session)status("Signed in as "+session.user.email+".");});
})();

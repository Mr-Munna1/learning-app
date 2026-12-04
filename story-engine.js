// Brainverse Stage 11: branching story missions with learning choices
(() => {
  const $ = id => document.getElementById(id);
  const panel = $("storyAdventure");
  if (!panel) return;

  const stories = {
    "Word Woods": {
      icon:"🌳", title:"The Whispering Library",
      scenes:[
        {title:"A message between the trees",text:"A glowing note is stuck to an ancient tree. It says: “The library gate opens for the most curious explorer.” What does curious mean?",choices:[["Eager to learn or know",true,"The tree glows. Your curiosity has revealed a hidden path."],["Too tired to move",false,"The forest stays quiet. Curious means eager to know, not sleepy."],["Angry with everyone",false,"Not quite. Curious means eager to discover something."]]},
        {title:"The broken sentence bridge",text:"A wooden bridge is missing one plank. A sign reads: “The explorers ___ ready.” Which word completes it?",choices:[["is",false,"The subject is plural, so the sentence needs “are”."],["are",true,"The bridge rebuilds. “The explorers are ready” is correct."],["am",false,"Try again. “Am” goes with “I”, not “the explorers”."]]},
        {title:"The final book",text:"The librarian asks you to choose a synonym for “brave” before handing over the map.",choices:[["Fearless",true,"You found the right word. The map is yours!"],["Careless",false,"Careless means not careful. Brave means showing courage."],["Silent",false,"Silent means quiet. Brave means showing courage."]]}
      ],
      endings:[["The Thoughtful Reader","You rescued the library by observing clues and using language carefully."],["The Curious Wanderer","You reached the library, but some clues remain for another visit."]]
    },
    "Math Mountain": {
      icon:"⛰️", title:"The Mountain of Missing Numbers",
      scenes:[
        {title:"The first stepping stones",text:"A stone path shows 4, 8, 12, __. Which number belongs next?",choices:[["14",false,"The pattern adds 4 each time."],["16",true,"Correct! Each step adds four, and the stones rise."],["18",false,"Look for a constant difference of four."]]},
        {title:"The supply shop",text:"You have 100 coins. A rope costs 35 coins. How many coins remain?",choices:[["65",true,"100 − 35 = 65. You can afford the rope."],["75",false,"Subtract the 35-coin cost from 100."],["135",false,"The cost must be subtracted, not added."]]},
        {title:"The summit lock",text:"The summit lock asks: what is 12 × 6?",choices:[["62",false,"Try twelve groups of six."],["72",true,"12 × 6 = 72. The summit gate opens!"],["82",false,"The product of twelve and six is 72."]]}
      ],
      endings:[["Summit Strategist","You solved the mountain's number trials and reached the summit."],["Brave Climber","You reached the summit trail. Revisit the puzzles to master every calculation."]]
    },
    "Science Station": {
      icon:"🧪", title:"Rescue at Science Station",
      scenes:[
        {title:"The greenhouse alarm",text:"The greenhouse plants are wilting. Which part usually absorbs water from the soil?",choices:[["Roots",true,"Correct! The roots take in water and minerals."],["Flowers",false,"Flowers help with reproduction; roots absorb water."],["Fruits",false,"Fruits hold seeds. Roots absorb water from soil."]]},
        {title:"The power room",text:"The station's solar panels need sunlight. What kind of energy comes from the Sun?",choices:[["Solar energy",true,"The panels are working again. Sunlight is solar energy."],["Sound energy",false,"Sound cannot power the solar panels. Think about sunlight."],["Nuclear energy",false,"The panels collect sunlight: solar energy."]]},
        {title:"The airlock",text:"A warning says plants take in which gas for photosynthesis?",choices:[["Carbon dioxide",true,"You stabilise the greenhouse. Plants use carbon dioxide in photosynthesis."],["Helium",false,"Helium is not the gas plants use for photosynthesis."],["Neon",false,"Plants use carbon dioxide, along with water and light."]]}
      ],
      endings:[["Station Scientist","Your careful observations restored the station's life-support systems."],["Junior Researcher","The station is safe again. Review the science clues to become a lead researcher."]]
    },
    "Code City": {
      icon:"🤖", title:"The Lost Signal of Code City",
      scenes:[
        {title:"Repair the welcome screen",text:"The city's display needs a heading. Which HTML tag creates a main heading?",choices:[["<h1>",true,"Correct! The main heading is restored."],["<img>",false,"An image tag displays an image, not a heading."],["<p>",false,"A paragraph tag creates text paragraphs. Use a heading tag."]]},
        {title:"The style terminal",text:"The robot needs blue text. Which CSS property changes text colour?",choices:[["font-size",false,"That changes text size, not its colour."],["color",true,"Exactly. The CSS color property changes text colour."],["display",false,"Display controls layout behaviour."]]},
        {title:"The final command",text:"The city core needs a reusable value. Which JavaScript keyword can declare a block-scoped variable?",choices:[["let",true,"Signal restored! let declares a block-scoped variable."],["<style>",false,"That is an HTML tag, not a JavaScript variable keyword."],["heading",false,"Use let to declare a block-scoped variable."]]}
      ],
      endings:[["Code City Guardian","You restored the city's signal by solving each coding challenge."],["Rookie Debugger","The signal is back online. Practise the clues again to earn a perfect repair record."]]
    },
    "Curious Galaxy": {
      icon:"🪐", title:"The Mystery of the Missing Star",
      scenes:[
        {title:"A map of the oceans",text:"Your star map is hidden under the largest ocean on Earth. Which ocean should you search?",choices:[["Pacific Ocean",true,"Correct! The Pacific is Earth's largest ocean."],["Arctic Ocean",false,"The Arctic is the smallest of the major oceans."],["Indian Ocean",false,"The Indian Ocean is large, but the Pacific is the largest."]]},
        {title:"The planetarium clue",text:"The telescope points to the star at the centre of our Solar System. What is it?",choices:[["Polaris",false,"Polaris is the North Star. Look for our own star."],["The Sun",true,"Yes! The Sun is the star at the centre of our Solar System."],["Sirius",false,"Sirius is bright, but the Sun is our Solar System's star."]]},
        {title:"The galaxy gate",text:"The final gate asks for the name of our galaxy.",choices:[["Andromeda",false,"Andromeda is a neighbouring galaxy."],["Milky Way",true,"Correct! Earth and our Solar System are in the Milky Way."],["Whirlpool",false,"The Whirlpool is another galaxy. Ours is the Milky Way."]]}
      ],
      endings:[["Galaxy Pathfinder","You connected the clues and uncovered the missing star's location."],["Cosmic Explorer","The mystery is solved. Review the astronomy clues to become a master pathfinder."]]
    }
  };

  let currentWorld = "Word Woods";
  let currentStory = null;
  let sceneIndex = 0;
  let points = 0;
  let answered = false;
  let finished = {};
  try { finished = JSON.parse(localStorage.getItem("brainverse-stories") || "{}") || {}; } catch { finished = {}; }

  function save() { localStorage.setItem("brainverse-stories", JSON.stringify(finished)); }
  function renderIntro() {
    currentStory = stories[currentWorld];
    $("storyWorld").textContent = currentStory.icon + " " + currentWorld;
    $("storyTitle").textContent = currentStory.title;
    const record = finished[currentWorld];
    $("storyIntro").textContent = record
      ? "You have completed this adventure before. Best result: " + record.best + "/3 correct. Replay to improve your story."
      : "A short interactive adventure with three choices. Your decisions shape the ending.";
    $("storyStart").textContent = record ? "REPLAY STORY" : "START STORY";
    $("storyPlay").hidden = true;
    $("storyIntroPanel").hidden = false;
  }
  function renderScene() {
    const scene = currentStory.scenes[sceneIndex];
    answered = false;
    $("storyIntroPanel").hidden = true;
    $("storyPlay").hidden = false;
    $("storyStep").textContent = "DECISION " + (sceneIndex + 1) + " OF " + currentStory.scenes.length;
    $("storySceneTitle").textContent = scene.title;
    $("storySceneText").textContent = scene.text;
    $("storyChoices").replaceChildren();
    $("storyFeedback").textContent = "";
    $("storyContinue").hidden = true;
    scene.choices.forEach((choice, i) => {
      const button = document.createElement("button");
      button.type = "button";
      button.className = "answer story-choice";
      button.textContent = choice[0];
      button.addEventListener("click", () => choose(i, button));
      $("storyChoices").appendChild(button);
    });
  }
  function choose(choiceIndex, button) {
    if (answered) return;
    answered = true;
    const scene = currentStory.scenes[sceneIndex];
    const choice = scene.choices[choiceIndex];
    if (choice[1]) points++;
    Array.from($("storyChoices").children).forEach((node, i) => {
      node.disabled = true;
      if (scene.choices[i][1]) node.classList.add("correct");
    });
    if (!choice[1]) button.classList.add("wrong");
    $("storyFeedback").textContent = choice[2];
    $("storyContinue").hidden = false;
    $("storyContinue").textContent = sceneIndex === 2 ? "REVEAL MY ENDING" : "CONTINUE STORY";
  }
  function finish() {
    const perfect = points === 3;
    const ending = currentStory.endings[perfect ? 0 : 1];
    const previous = finished[currentWorld];
    const best = Math.max(points, previous ? previous.best : 0);
    const firstCompletion = !previous;
    finished[currentWorld] = {best, completed:true, ending:ending[0]};
    save();
    $("storyPlay").hidden = true;
    $("storyIntroPanel").hidden = false;
    $("storyTitle").textContent = "✨ " + ending[0];
    $("storyIntro").textContent = ending[1] + " Your result: " + points + "/3 correct. " +
      (firstCompletion ? "Adventure completed for the first time!" : "Your best result is " + best + "/3.") +
      (firstCompletion ? " You earned 15 XP." : "");
    $("storyStart").textContent = "PLAY AGAIN";
    if (firstCompletion) {
      const xp = Number(localStorage.getItem("brainverse-xp") || 120) + 15;
      localStorage.setItem("brainverse-xp", String(xp));
      if ($("xp")) $("xp").textContent = xp;
      if ($("level")) $("level").textContent = Math.floor(xp / 100) + 1;
      document.dispatchEvent(new CustomEvent("brainverse:storycomplete", {detail:{world:currentWorld,earnedXp:15,score:points}}));
    }
    $("storyProgress").textContent = Object.keys(finished).length + " / 5 worlds completed";
  }
  $("storyStart").addEventListener("click", () => { points=0;sceneIndex=0;currentStory=stories[currentWorld];renderScene(); });
  $("storyContinue").addEventListener("click", () => {
    if (!answered) return;
    if (sceneIndex < 2) { sceneIndex++;renderScene(); }
    else finish();
  });
  document.addEventListener("brainverse:worldchange", event => {
    if (stories[event.detail.world]) { currentWorld=event.detail.world;renderIntro(); }
  });
  $("storyProgress").textContent = Object.keys(finished).length + " / 5 worlds completed";
  renderIntro();
})();

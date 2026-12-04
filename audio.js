// Brainverse Stage 10: accessible audio, pronunciation practice and optional sound effects
(() => {
  const $ = id => document.getElementById(id);
  const quiz = $("quiz");
  if (!quiz) return;

  const status = $("audioStatus");
  const soundButton = $("soundToggle");
  const speakButton = $("speakQuestion");
  const choicesButton = $("speakChoices");
  const practiceButton = $("practiceSpeech");
  const SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition;
  let soundOn = localStorage.getItem("brainverse-sound") !== "off";
  let recognition = null;

  function say(text) {
    if (!("speechSynthesis" in window) || !text) {
      status.textContent = "Voice reading is not supported in this browser.";
      return;
    }
    window.speechSynthesis.cancel();
    const utterance = new SpeechSynthesisUtterance(text);
    utterance.lang = "en-IN";
    utterance.rate = 0.9;
    utterance.onstart = () => { status.textContent = "Playing audio…"; };
    utterance.onend = () => { status.textContent = "Audio finished."; };
    utterance.onerror = () => { status.textContent = "Could not play audio on this device."; };
    window.speechSynthesis.speak(utterance);
  }

  function updateSoundButton() {
    soundButton.textContent = soundOn ? "🔊 Sounds on" : "🔇 Sounds off";
    soundButton.setAttribute("aria-pressed", String(soundOn));
  }

  function normalise(value) {
    return String(value || "").toLowerCase().replace(/[^a-z0-9\s]/g, " ").replace(/\s+/g, " ").trim();
  }

  function similarity(a, b) {
    if (!a || !b) return 0;
    if (a === b || a.includes(b) || b.includes(a)) return 1;
    const row = Array.from({length: b.length + 1}, (_, i) => i);
    for (let i = 1; i <= a.length; i++) {
      let diagonal = row[0];
      row[0] = i;
      for (let j = 1; j <= b.length; j++) {
        const above = row[j];
        row[j] = Math.min(row[j] + 1, row[j - 1] + 1, diagonal + (a[i - 1] === b[j - 1] ? 0 : 1));
        diagonal = above;
      }
    }
    return 1 - row[b.length] / Math.max(a.length, b.length);
  }

  function startSpeakingPractice() {
    if (quiz.dataset.world !== "Word Woods") {
      status.textContent = "Speaking practice is available in Word Woods lessons.";
      return;
    }
    if (!SpeechRecognition) {
      status.textContent = "Microphone practice is not supported here. Use Listen to hear the answer.";
      return;
    }
    if (!navigator.mediaDevices && !window.isSecureContext) {
      status.textContent = "Microphone practice needs a secure HTTPS page.";
      return;
    }
    if (recognition) recognition.abort();
    recognition = new SpeechRecognition();
    recognition.lang = "en-IN";
    recognition.interimResults = false;
    recognition.maxAlternatives = 1;
    practiceButton.disabled = true;
    status.textContent = "Listening… say the correct answer clearly.";
    recognition.onresult = event => {
      const spoken = normalise(event.results[0][0].transcript);
      const expected = normalise(quiz.dataset.target);
      const score = similarity(spoken, expected);
      status.textContent = score >= 0.72
        ? "Great speaking practice! You said: “" + event.results[0][0].transcript + "”"
        : "Heard: “" + event.results[0][0].transcript + "”. Try again. Target: " + quiz.dataset.target;
    };
    recognition.onerror = event => {
      status.textContent = event.error === "not-allowed"
        ? "Microphone permission was blocked. Allow microphone access in your browser."
        : "Speech recognition unavailable (" + event.error + "). Try Listen instead.";
    };
    recognition.onend = () => { practiceButton.disabled = false; };
    try { recognition.start(); }
    catch (error) {
      practiceButton.disabled = false;
      status.textContent = "Could not start microphone practice. Please try again.";
    }
  }

  function playTone(frequency, duration) {
    if (!soundOn) return;
    const AudioContext = window.AudioContext || window.webkitAudioContext;
    if (!AudioContext) return;
    try {
      const context = new AudioContext();
      const oscillator = context.createOscillator();
      const gain = context.createGain();
      oscillator.type = "sine";
      oscillator.frequency.value = frequency;
      gain.gain.setValueAtTime(0.0001, context.currentTime);
      gain.gain.exponentialRampToValueAtTime(0.08, context.currentTime + 0.02);
      gain.gain.exponentialRampToValueAtTime(0.0001, context.currentTime + duration);
      oscillator.connect(gain);
      gain.connect(context.destination);
      oscillator.start();
      oscillator.stop(context.currentTime + duration + 0.02);
      oscillator.onended = () => context.close();
    } catch (error) { /* Audio is an optional enhancement. */ }
  }

  speakButton.addEventListener("click", () => say($("question").textContent));
  choicesButton.addEventListener("click", () => {
    const choices = Array.from(document.querySelectorAll("#answers .answer")).map((button, i) => (i + 1) + ". " + button.textContent);
    say(choices.join(". "));
  });
  practiceButton.addEventListener("click", startSpeakingPractice);
  soundButton.addEventListener("click", () => {
    soundOn = !soundOn;
    localStorage.setItem("brainverse-sound", soundOn ? "on" : "off");
    updateSoundButton();
    status.textContent = soundOn ? "Sound effects enabled." : "Sound effects muted.";
  });
  document.addEventListener("brainverse:answer", event => playTone(event.detail.correct ? 660 : 220, 0.16));
  document.addEventListener("brainverse:missioncomplete", event => {
    if (event.detail.passed) {
      playTone(523, 0.12);
      setTimeout(() => playTone(784, 0.18), 130);
    }
  });
  quiz.addEventListener("click", event => {
    if (event.target.closest(".answer") && window.speechSynthesis) window.speechSynthesis.cancel();
  });
  updateSoundButton();
  if (!SpeechRecognition) practiceButton.title = "Speech recognition is not supported in this browser";
})();

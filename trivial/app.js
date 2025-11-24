document.addEventListener('DOMContentLoaded', () => {
    // --- ELEMENTOS DEL DOM ---
    const quizContainer = document.getElementById('quiz-container');
    const welcomeScreen = document.getElementById('welcome-screen');
    const questionScreen = document.getElementById('question-screen');
    const resultScreen = document.getElementById('result-screen');
    const startBtn = document.getElementById('start-btn');
    const nextBtn = document.getElementById('next-btn');
    const retryBtn = document.getElementById('retry-btn');
    const progressText = document.getElementById('progress-text');
    const progressBar = document.getElementById('progress-bar');
    const questionText = document.getElementById('question-text');
    const choicesList = document.getElementById('choices-list');
    const explanation = document.getElementById('explanation');
    const scoreCount = document.getElementById('score-count');
    const scorePercentage = document.getElementById('score-percentage');
    const bestScoreEl = document.getElementById('best-score');

    // --- DATOS EMBEBIDOS (FALLBACK) ---
    const embeddedQuestions = {
        "topic": "JavaScript",
        "questions": [
            { "id": 1, "question": "¿Qué devuelve `typeof null`?", "choices": ["\"object\"", "\"null\"", "\"undefined\"", "\"number\""], "answerIndex": 0, "explanation": "Por un error histórico en las primeras versiones de JavaScript, `typeof null` devuelve \"object\", lo cual es una peculiaridad del lenguaje." },
            { "id": 2, "question": "¿Cuál es el resultado de `console.log(a)` antes de `var a = 5;`?", "choices": ["5", "null", "ReferenceError", "undefined"], "answerIndex": 3, "explanation": "Debido al 'hoisting', la declaración `var a` se eleva al inicio de su scope, pero no su inicialización. Por lo tanto, la variable existe pero su valor es `undefined` en ese punto." },
            { "id": 3, "question": "¿Qué valor retorna el método `forEach` en un array?", "choices": ["El array modificado", "Un nuevo array con los resultados", "undefined", "El último valor retornado por el callback"], "answerIndex": 2, "explanation": "El método `forEach` ejecuta una función para cada elemento del array pero siempre retorna `undefined`. No está diseñado para encadenar métodos que esperen un array como resultado." },
            { "id": 4, "question": "¿Cuál es el resultado de la expresión `'5' - 3`?", "choices": ["'53'", "2", "NaN", "TypeError"], "answerIndex": 1, "explanation": "JavaScript realiza coerción de tipo. El operador de resta (`-`) convierte los operandos a números si es posible. Por lo tanto, `'5'` se convierte en `5`, y la operación es `5 - 3 = 2`." },
            { "id": 5, "question": "En el 'strict mode' (`'use strict';`), ¿qué sucede si asignas un valor a una variable no declarada?", "choices": ["Crea una variable global", "No pasa nada", "Lanza un ReferenceError", "Lanza un TypeError"], "answerIndex": 2, "explanation": "El modo estricto previene la creación accidental de variables globales. Intentar asignar un valor a una variable no declarada (sin `var`, `let` o `const`) resulta en un `ReferenceError`." }
        ]
    };

    // --- ESTADO DEL QUIZ ---
    let allQuestions = [];
    let shuffledQuestions = [];
    let currentQuestionIndex = 0;
    let score = 0;
    let selectedChoice = null;

    // --- LÓGICA DEL QUIZ ---

    /** Carga las preguntas desde JSON o usa el fallback */
    async function loadQuestions() {
        try {
            const response = await fetch('questions.json');
            if (!response.ok) throw new Error('Network response was not ok.');
            const data = await response.json();
            // Validación básica del esquema
            if (!data.questions || !Array.isArray(data.questions)) {
                throw new Error('Invalid JSON structure');
            }
            allQuestions = data.questions;
        } catch (error) {
            console.warn('Error al cargar questions.json, usando datos embebidos:', error);
            allQuestions = embeddedQuestions.questions;
        }
    }

    /** Baraja un array usando el algoritmo Fisher-Yates */
    function shuffleArray(array) {
        const newArray = [...array];
        for (let i = newArray.length - 1; i > 0; i--) {
            const j = Math.floor(Math.random() * (i + 1));
            [newArray[i], newArray[j]] = [newArray[j], newArray[i]];
        }
        return newArray;
    }

    /** Inicia o reinicia el quiz */
    function startQuiz() {
        currentQuestionIndex = 0;
        score = 0;
        shuffledQuestions = shuffleArray(allQuestions);
        shuffledQuestions.forEach(q => q.choices = shuffleArray(q.choices));

        welcomeScreen.classList.add('hidden');
        resultScreen.classList.add('hidden');
        questionScreen.classList.remove('hidden');
        nextBtn.classList.add('hidden');

        displayQuestion();
    }

    /** Muestra la pregunta actual y sus opciones */
    function displayQuestion() {
        resetState();
        const question = shuffledQuestions[currentQuestionIndex];
        questionText.innerText = question.question;
        
        question.choices.forEach((choice, index) => {
            const li = document.createElement('li');
            li.innerText = JSON.parse(choice); // Para interpretar comillas escapadas
            li.dataset.originalIndex = allQuestions.find(q => q.id === question.id).choices.indexOf(choice);
            li.setAttribute('role', 'option');
            li.setAttribute('tabindex', '0');
            li.addEventListener('click', () => handleChoiceSelection(li));
            li.addEventListener('keydown', (e) => {
                if (e.key === 'Enter') handleChoiceSelection(li);
            });
            choicesList.appendChild(li);
        });

        updateProgress();
    }

    /** Maneja la selección de una opción */
    function handleChoiceSelection(choiceElement) {
        if (selectedChoice) return; // Ya se ha seleccionado una respuesta

        selectedChoice = choiceElement;
        Array.from(choicesList.children).forEach(child => {
            child.classList.add('disabled'); // Deshabilita otras opciones
            child.setAttribute('tabindex', '-1');
        });

        choiceElement.classList.add('selected');
        const question = shuffledQuestions[currentQuestionIndex];
        const originalAnswerIndex = allQuestions.find(q => q.id === question.id).answerIndex;
        const selectedAnswerIndex = parseInt(choiceElement.dataset.originalIndex);

        if (selectedAnswerIndex === originalAnswerIndex) {
            score++;
            choiceElement.classList.add('correct');
        } else {
            choiceElement.classList.add('incorrect');
            // Muestra la respuesta correcta si se falla
            const correctChoice = Array.from(choicesList.children).find(c => parseInt(c.dataset.originalIndex) === originalAnswerIndex);
            if (correctChoice) correctChoice.classList.add('correct');
        }

        explanation.innerText = question.explanation;
        explanation.classList.remove('hidden');
        nextBtn.classList.remove('hidden');
        nextBtn.focus();
    }

    /** Limpia el estado de la pregunta anterior */
    function resetState() {
        selectedChoice = null;
        choicesList.innerHTML = '';
        explanation.classList.add('hidden');
        nextBtn.classList.add('hidden');
    }

    /** Actualiza la barra y el texto de progreso */
    function updateProgress() {
        const progress = ((currentQuestionIndex + 1) / shuffledQuestions.length) * 100;
        progressText.innerText = `Pregunta ${currentQuestionIndex + 1} / ${shuffledQuestions.length}`;
        progressBar.style.width = `${progress}%`;
    }

    /** Muestra la pantalla de resultados finales */
    function showResults() {
        questionScreen.classList.add('hidden');
        resultScreen.classList.remove('hidden');

        const percentage = Math.round((score / shuffledQuestions.length) * 100);
        scoreCount.innerText = score;
        scorePercentage.innerText = `${percentage}%`;

        updateBestScore(percentage);
    }

    /** Actualiza y muestra la mejor puntuación desde localStorage */
    function updateBestScore(currentPercentage) {
        try {
            const bestScore = localStorage.getItem('bestScore_js_trivial') || 0;
            if (currentPercentage > bestScore) {
                localStorage.setItem('bestScore_js_trivial', currentPercentage);
                bestScoreEl.innerText = `${currentPercentage}%`;
            } else {
                bestScoreEl.innerText = `${bestScore}%`;
            }
        } catch (e) {
            console.error('No se pudo acceder a localStorage:', e);
            bestScoreEl.innerText = 'N/A';
        }
    }

    /** Maneja el paso a la siguiente pregunta */
    function handleNextQuestion() {
        currentQuestionIndex++;
        if (currentQuestionIndex < shuffledQuestions.length) {
            displayQuestion();
        } else {
            showResults();
        }
    }

    // --- EVENT LISTENERS ---
    startBtn.addEventListener('click', startQuiz);
    retryBtn.addEventListener('click', startQuiz);
    nextBtn.addEventListener('click', handleNextQuestion);
    
    // Navegación por teclado para las opciones
    choicesList.addEventListener('keydown', (e) => {
        const active = document.activeElement;
        if (e.key === 'ArrowDown' || e.key === 'ArrowRight') {
            const next = active.nextElementSibling;
            if (next) next.focus();
        } else if (e.key === 'ArrowUp' || e.key === 'ArrowLeft') {
            const prev = active.previousElementSibling;
            if (prev) prev.focus();
        }
    });

    // --- INICIALIZACIÓN ---
    loadQuestions();
});

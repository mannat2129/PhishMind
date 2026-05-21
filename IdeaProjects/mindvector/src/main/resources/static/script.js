let questions = [];
let currentIndex = 0;
let answers = [];

const startBtn = document.getElementById("startBtn");
const welcomeCard = document.getElementById("welcomeCard");
const quizCard = document.getElementById("quizCard");

const questionText = document.getElementById("questionText");
const qNumber = document.getElementById("qNumber");
const progressFill = document.getElementById("progressFill");

const nextBtn = document.getElementById("nextBtn");

startBtn.addEventListener("click", startQuiz);

async function startQuiz(){

    welcomeCard.style.display = "none";
    quizCard.style.display = "block";

    const response = await fetch("/questions");
    questions = await response.json();

    showQuestion();
}

function showQuestion(){

    let q = questions[currentIndex];

    questionText.innerText = q.questionText;
    qNumber.innerText = currentIndex + 1;

    progressFill.style.width =
        ((currentIndex) / questions.length) * 100 + "%";

}

nextBtn.addEventListener("click", () => {

    const selected = document.querySelector(
        'input[name="score"]:checked'
    );

    if(!selected){
        alert("Please select an option");
        return;
    }

    answers.push({
        questionId: questions[currentIndex].id,
        score: parseInt(selected.value)
    });

    selected.checked = false;

    currentIndex++;

    if(currentIndex < questions.length){
        showQuestion();
    }else{
        submitAnswers();
    }

});

async function submitAnswers(){

    const response = await fetch("/analyze",{
        method:"POST",
        headers:{
            "Content-Type":"application/json"
        },
        body: JSON.stringify({answers:answers})
    });

    const result = await response.json();

    quizCard.style.display = "none";

    document.getElementById("resultCard").style.display = "block";

    document.getElementById("riskLevel").innerText = result.riskLevel;
    document.getElementById("riskPercent").innerText = result.riskPercent;
    document.getElementById("attackType").innerText = result.attackType;

    document.getElementById("simulatedMessage").innerText =
        result.simulatedMessage;

    const adviceList = document.getElementById("securityAdvice");
    adviceList.innerHTML = "";

    result.securityAdvice.forEach(item => {

        const li = document.createElement("li");
        li.innerText = item;
        adviceList.appendChild(li);

    });

}
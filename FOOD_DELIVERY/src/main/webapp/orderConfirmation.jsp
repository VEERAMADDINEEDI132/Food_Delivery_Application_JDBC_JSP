<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Confirmed</title>

<!-- Font Awesome -->
<link rel="stylesheet"
      href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

<style>
/* ===== GLOBAL ===== */
body {
    margin: 0;
    height: 100vh;
    font-family: 'Segoe UI', Tahoma, sans-serif;
    background: linear-gradient(135deg, #43cea2, #185a9d);
    display: flex;
    align-items: center;
    justify-content: center;
    overflow: hidden;
}

/* ===== SUCCESS BOX ===== */
.success-box {
    background: #ffffff;
    padding: 35px 45px;
    border-radius: 16px;
    text-align: center;
    box-shadow: 0 15px 30px rgba(0,0,0,0.25);
    z-index: 10;
    animation: pop 0.6s ease;
}

/* ===== ICON ===== */
.success-box i {
    font-size: 60px;
    color: #2ecc71;
    margin-bottom: 15px;
}

/* ===== TEXT ===== */
.success-box h2 {
    margin: 10px 0;
    color: #333;
}

.success-box p {
    color: #555;
    font-size: 15px;
}

/* ===== POP ANIMATION ===== */
@keyframes pop {
    0% { transform: scale(0.5); opacity: 0; }
    100% { transform: scale(1); opacity: 1; }
}

/* ===== CONFETTI ===== */
.confetti {
    position: fixed;
    width: 10px;
    height: 10px;
    background-color: red;
    top: -10px;
    animation: fall linear forwards;
}

@keyframes fall {
    to {
        transform: translateY(110vh) rotate(360deg);
        opacity: 0;
    }
}
</style>
</head>

<body>

<div class="success-box">
    <i class="fas fa-check-circle"></i>
    <h2>Order Confirmed!</h2>
    <p>Your order has been confirmed successfully 🎉</p>
</div>

<script>
// 🎉 CONFETTI GENERATOR
const colors = ["#f39c12", "#e74c3c", "#2ecc71", "#3498db", "#9b59b6"];

function createConfetti() {
    const confetti = document.createElement("div");
    confetti.classList.add("confetti");

    confetti.style.left = Math.random() * window.innerWidth + "px";
    confetti.style.backgroundColor =
        colors[Math.floor(Math.random() * colors.length)];

    confetti.style.animationDuration = (Math.random() * 3 + 2) + "s";

    document.body.appendChild(confetti);

    setTimeout(() => confetti.remove(), 5000);
}

// Create multiple confetti 🎊
for (let i = 0; i < 150; i++) {
    setTimeout(createConfetti, i * 20);
}
</script>

</body>
</html>

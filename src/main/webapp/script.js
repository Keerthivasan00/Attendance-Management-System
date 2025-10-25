// Example: get username from sessionStorage or server-side rendering
fetch('Login') // URL mapped to your servlet
  .then(res => res.json())
  .then(data => {
    const username = data.username || 'Guest';
    const hour = new Date().getHours();
    let greeting = "Good Evening";
    if (hour < 12) greeting = "Good Morning";
    else if (hour < 18) greeting = "Good Afternoon";

    document.getElementById("welcomeText").textContent =
      `${greeting}, ${username}`;
  });

let count = 0;
function toggleSidebar() {
  const sidebar = document.getElementById("sidebar");
  const logo = document.getElementById("sideLogo");
  sidebar.classList.toggle("open");
  if (count === 0) {
    logo.src = "assets/logo1.png";
    count = 1;
  } else {
    logo.src = "assets/sideLogo1.png";
    count = 0;
  }
}
const ctxStudentLine = document
  .getElementById("studentLineChart")
  .getContext("2d");
new Chart(ctxStudentLine, {
  type: "line",
  data: {
    labels: ["Mon", "Tue", "Wed", "Thu", "Fri", "Sat"],
    datasets: [
      {
        label: "Student Attendance %",
        data: [60, 70, 75, 80, 90, 85], // replace with DB values
        borderColor: "#6C63FF",
        backgroundColor: "rgba(108,99,255,0.1)",
        tension: 0.3,
        fill: true,
        pointBackgroundColor: "#6C63FF",
      },
    ],
  },
  options: {
    responsive: true,
    maintainAspectRatio: false,
    plugins: { legend: { display: false } },
    scales: { y: { beginAtZero: true, max: 100 } },
  },
});

/* STAFF Line Chart */
const ctxStaffLine = document.getElementById("staffLineChart").getContext("2d");
new Chart(ctxStaffLine, {
  type: "line",
  data: {
    labels: ["Mon", "Tue", "Wed", "Thu", "Fri", "Sat"],
    datasets: [
      {
        label: "Staff Attendance %",
        data: [80, 82, 88, 90, 92, 87], // replace with DB values
        borderColor: "#4cd137",
        backgroundColor: "rgba(76,209,55,0.1)",
        tension: 0.3,
        fill: true,
        pointBackgroundColor: "#4cd137",
      },
    ],
  },
  options: {
    responsive: true,
    maintainAspectRatio: false,
    plugins: { legend: { display: false } },
    scales: { y: { beginAtZero: true, max: 100 } },
  },
});

/* STUDENT Pie Chart */
const ctxStudentPie = document
  .getElementById("studentPieChart")
  .getContext("2d");
new Chart(ctxStudentPie, {
  type: "doughnut",
  data: {
    labels: ["IT", "CSE", "ECE", "EEE"],
    datasets: [
      {
        data: [120, 150, 60, 50], // replace with DB values
        backgroundColor: ["#6C63FF", "#00a8ff", "#fbc531", "#4cd137"],
      },
    ],
  },
  options: {
    responsive: true,
    plugins: { legend: { position: "bottom" } },
  },
});

/* STAFF Pie Chart */
const ctxStaffPie = document.getElementById("staffPieChart").getContext("2d");
new Chart(ctxStaffPie, {
  type: "doughnut",
  data: {
    labels: ["Admin", "Teaching", "Non-Teaching", "Maintenance"],
    datasets: [
      {
        data: [40, 25, 15, 20], // replace with DB values
        backgroundColor: ["#4cd137", "#6C63FF", "#00a8ff", "#fbc531"],
      },
    ],
  },
  options: {
    responsive: true,
    plugins: { legend: { position: "bottom" } },
  },
});
// Highlight active link based on current URL
document.querySelectorAll(".sidebar a").forEach((link) => {
  if (link.href === window.location.href) {
    link.classList.add("active");
  }
});
/**
 * 
 */
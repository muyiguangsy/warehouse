const refreshBtn = document.getElementById("refresh-btn");
const apiGreeting = document.getElementById("api-greeting");

async function loadGreeting() {
    try {
        const response = await fetch("/api/greeting");
        if (!response.ok) {
            throw new Error(`Request failed with status ${response.status}`);
        }
        const text = await response.text();
        apiGreeting.textContent = text;
    } catch (error) {
        apiGreeting.textContent = `Could not load greeting: ${error.message}`;
    }
}

if (refreshBtn) {
    refreshBtn.addEventListener("click", loadGreeting);
    loadGreeting();
}

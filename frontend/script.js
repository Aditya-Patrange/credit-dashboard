const fetchBtn = document.getElementById("fetchBtn");
const loading = document.getElementById("loading");
const errorBox = document.getElementById("errorBox");
const resultCard = document.getElementById("resultCard");

const balanceCredit = document.getElementById("balanceCredit");
const usedCredit = document.getElementById("usedCredit");
const statusText = document.getElementById("status");

fetchBtn.addEventListener("click", fetchCreditBalance);

async function fetchCreditBalance() {

    try {

        // Reset UI
        errorBox.innerText = "";
        resultCard.style.display = "none";
        loading.style.display = "block";

        // Call Backend API
        const response = await fetch(
            "http://localhost:8087/api/credit/balance"
        );

        // Handle HTTP errors
        if (!response.ok) {
            throw new Error("Failed to fetch balance");
        }

        // Convert response to JSON
        const data = await response.json();

        // Update UI
        balanceCredit.innerText = data.balanceCredit;
        usedCredit.innerText = data.usedCredit;
        statusText.innerText = data.type;

        // Show Result Card
        resultCard.style.display = "block";

    } catch (error) {

        console.error(error);

        errorBox.innerText =
            "Something went wrong while fetching balance.";

    } finally {

        // Hide Loading
        loading.style.display = "none";
    }
}
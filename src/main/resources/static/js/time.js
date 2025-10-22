// time.js

document.addEventListener('DOMContentLoaded', () => {
    const timeElement = document.getElementById('time');

    function updateTime() {
        const now = new Date();
        const formattedTime = now.toLocaleTimeString();
        timeElement.textContent = `Current time: ${formattedTime}`;
    }

    updateTime();  // initial call
    setInterval(updateTime, 1000);  // update every second
});

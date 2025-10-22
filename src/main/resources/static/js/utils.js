export function startSearchingAnimation(element) {
    const confirmation = element;
    let dots = '';
    let intervalId = setInterval(() => {
        dots = dots.length < 3 ? dots + '.' : '';
        confirmation.textContent = 'Searching' + dots;
    }, 500);

    return intervalId;
}
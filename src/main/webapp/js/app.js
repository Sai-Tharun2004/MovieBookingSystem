document.querySelectorAll('form[data-confirm]').forEach(form => {
    form.addEventListener('submit', e => {
        if (!window.confirm(form.dataset.confirm)) e.preventDefault();
    });
});
const form = document.getElementById('seatForm');
if (form) {
    const seats = [...form.querySelectorAll('input[name="seats"]')];
    const count = document.getElementById('seatCount');
    const labels = document.getElementById('selectedSeats');
    const total = document.getElementById('totalPrice');
    const button = document.getElementById('confirmBooking');
    const payment = form.querySelector('input[name="payment"]');
    function render() {
        const chosen = seats.filter(s => s.checked);
        count.textContent = chosen.length;
        labels.textContent = chosen.length ? chosen.map(s => s.value).join(', ') : 'Select up to 10 seats.';
        total.textContent = new Intl.NumberFormat('en-IN', {style:'currency',currency:'INR'}).format(chosen.length * Number(form.dataset.price));
        button.disabled = chosen.length === 0 || !payment.checked;
    }
    seats.forEach(s => s.addEventListener('change', () => {
        if (seats.filter(s => s.checked).length > 10) {
            s.checked = false;
            window.alert('You can select up to 10 seats per booking.');
        }
        render();
    }));
    payment.addEventListener('change', render);
    form.addEventListener('submit', e => {
        if (!seats.some(s => s.checked)) {e.preventDefault();window.alert('Select at least one seat.');}
    });
    render();
}
const print = document.getElementById('printTicket');
if (print) print.addEventListener('click', () => window.print());

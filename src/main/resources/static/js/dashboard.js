document.addEventListener("DOMContentLoaded", function () {
    const ctx = document.getElementById('revenuChart').getContext('2d');
    new Chart(ctx, {
        type: 'bar',
        data: {
            labels: ['Jan', 'Fév', 'Mar', 'Avr', 'Mai', 'Juin'],
            datasets: [{
                label: 'Revenus',
                data: [4000, 3000, 5000, 4500, 6000, 5500],
                backgroundColor: '#0d6efd',
                borderRadius: 5
            }]
        },
        options: {
            scales: {
                y: { beginAtZero: true }
            }
        }
    });
});

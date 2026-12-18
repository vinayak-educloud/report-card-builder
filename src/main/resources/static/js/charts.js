/**
 * Playwright Report Charts & PDF Readiness Initialization
 */
window.reportReady = false;

document.addEventListener('DOMContentLoaded', async function () {
    try {
        // Initialize Chart 1: Monthly Revenue Bar Chart
        const barCanvas = document.getElementById('revenueBarChart');
        if (barCanvas) {
            const monthsData = JSON.parse(barCanvas.getAttribute('data-months') || '[]');
            const revenueData = JSON.parse(barCanvas.getAttribute('data-revenue') || '[]');

            new Chart(barCanvas.getContext('2d'), {
                type: 'bar',
                data: {
                    labels: monthsData,
                    datasets: [{
                        label: 'Monthly Revenue (₹)',
                        data: revenueData,
                        backgroundColor: '#2563eb',
                        borderColor: '#1d4ed8',
                        borderWidth: 1,
                        borderRadius: 6
                    }]
                },
                options: {
                    animation: false,
                    responsive: true,
                    maintainAspectRatio: false,
                    plugins: {
                        legend: {
                            display: true,
                            position: 'top',
                            labels: { font: { family: 'NotoSans', size: 11, weight: 'bold' } }
                        },
                        tooltip: { enabled: true }
                    },
                    scales: {
                        x: {
                            grid: { display: false },
                            ticks: { font: { family: 'NotoSans', size: 11 } }
                        },
                        y: {
                            beginAtZero: true,
                            grid: { color: '#e2e8f0' },
                            ticks: {
                                font: { family: 'NotoSans', size: 11 },
                                callback: function (val) { return '₹' + val.toLocaleString('en-IN'); }
                            }
                        }
                    }
                }
            });
        }

        // Initialize Chart 2: Department Performance Stacked Bar Chart
        const stackedCanvas = document.getElementById('deptStackedChart');
        if (stackedCanvas) {
            const categories = JSON.parse(stackedCanvas.getAttribute('data-categories') || '[]');
            const completed = JSON.parse(stackedCanvas.getAttribute('data-completed') || '[]');
            const pending = JSON.parse(stackedCanvas.getAttribute('data-pending') || '[]');
            const inProgress = JSON.parse(stackedCanvas.getAttribute('data-inprogress') || '[]');

            new Chart(stackedCanvas.getContext('2d'), {
                type: 'bar',
                data: {
                    labels: categories,
                    datasets: [
                        {
                            label: 'Completed Tasks',
                            data: completed,
                            backgroundColor: '#16a34a',
                            borderRadius: 4
                        },
                        {
                            label: 'In Progress',
                            data: inProgress,
                            backgroundColor: '#eab308',
                            borderRadius: 4
                        },
                        {
                            label: 'Pending',
                            data: pending,
                            backgroundColor: '#dc2626',
                            borderRadius: 4
                        }
                    ]
                },
                options: {
                    animation: false,
                    responsive: true,
                    maintainAspectRatio: false,
                    plugins: {
                        legend: {
                            display: true,
                            position: 'top',
                            labels: { font: { family: 'NotoSans', size: 11, weight: 'bold' } }
                        },
                        tooltip: { enabled: true }
                    },
                    scales: {
                        x: {
                            stacked: true,
                            grid: { display: false },
                            ticks: { font: { family: 'NotoSans', size: 11 } }
                        },
                        y: {
                            stacked: true,
                            beginAtZero: true,
                            grid: { color: '#e2e8f0' },
                            ticks: { font: { family: 'NotoSans', size: 11 } }
                        }
                    }
                }
            });
        }
    } catch (err) {
        console.error('Error initializing charts:', err);
    }

    // Wait for fonts & images readiness
    try {
        if (document.fonts && document.fonts.ready) {
            await document.fonts.ready;
        }

        const images = Array.from(document.images);
        const imagePromises = images.map(img => {
            if (img.complete) return Promise.resolve();
            return new Promise(resolve => {
                img.onload = resolve;
                img.onerror = resolve;
            });
        });

        await Promise.all(imagePromises);
    } catch (e) {
        console.warn('Font/Image load wait warning:', e);
    } finally {
        // Mark document as ready for Playwright PDF capture
        window.reportReady = true;
        console.log('Report is fully rendered and ready for PDF generation.');
    }
});

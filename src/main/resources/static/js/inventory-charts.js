function initInventoryCharts(config) {
    if (!config || typeof Chart === 'undefined') return;

    Chart.defaults.color = '#8e8e8e';
    Chart.defaults.borderColor = '#2f2f2f';
    Chart.defaults.font.family = 'system-ui, sans-serif';

    const gridColor = 'rgba(47, 47, 47, 0.8)';

    const pieCtx = document.getElementById('statusPieChart');
    if (pieCtx) {
        new Chart(pieCtx, {
            type: 'doughnut',
            data: {
                labels: ['需要补货', '库存正常'],
                datasets: [{
                    data: [config.lowStockCount, config.normalStockCount],
                    backgroundColor: ['#ef4444', '#10a37f'],
                    borderColor: '#212121',
                    borderWidth: 3,
                    hoverOffset: 8
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                cutout: '68%',
                plugins: {
                    legend: {
                        position: 'bottom',
                        labels: { padding: 16, usePointStyle: true, pointStyle: 'circle' }
                    }
                },
                animation: { animateRotate: true, duration: 900 }
            }
        });
    }

    const barCtx = document.getElementById('shelfBarChart');
    if (barCtx && config.labels && config.labels.length) {
        new Chart(barCtx, {
            type: 'bar',
            data: {
                labels: config.labels,
                datasets: [
                    {
                        label: '货架库存',
                        data: config.shelfStocks,
                        backgroundColor: config.shelfStocks.map(v =>
                            v < config.threshold ? 'rgba(239, 68, 68, 0.85)' : 'rgba(16, 163, 127, 0.75)'
                        ),
                        borderRadius: 8,
                        borderSkipped: false
                    },
                    {
                        label: '仓库库存',
                        data: config.warehouseStocks,
                        backgroundColor: 'rgba(99, 102, 241, 0.5)',
                        borderRadius: 8,
                        borderSkipped: false
                    }
                ]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { position: 'top', labels: { usePointStyle: true } }
                },
                scales: {
                    x: { grid: { display: false }, ticks: { maxRotation: 45, minRotation: 0 } },
                    y: {
                        beginAtZero: true,
                        grid: { color: gridColor },
                        ticks: { stepSize: 1 }
                    }
                },
                animation: { duration: 800, easing: 'easeOutQuart' }
            }
        });
    }
}

document.addEventListener('DOMContentLoaded', () => {
    const dropzone = document.getElementById('uploadDropzone');
    const fileInput = document.getElementById('excelFile');
    const fileNameEl = document.getElementById('fileName');

    if (dropzone && fileInput) {
        ['dragenter', 'dragover'].forEach(evt => {
            dropzone.addEventListener(evt, e => {
                e.preventDefault();
                dropzone.classList.add('dragover');
            });
        });
        ['dragleave', 'drop'].forEach(evt => {
            dropzone.addEventListener(evt, e => {
                e.preventDefault();
                dropzone.classList.remove('dragover');
            });
        });
        dropzone.addEventListener('drop', e => {
            if (e.dataTransfer.files.length) {
                fileInput.files = e.dataTransfer.files;
                updateFileName();
            }
        });
        fileInput.addEventListener('change', updateFileName);
    }

    function updateFileName() {
        if (fileNameEl && fileInput?.files?.[0]) {
            fileNameEl.textContent = fileInput.files[0].name;
            fileNameEl.classList.remove('hidden');
        }
    }
});

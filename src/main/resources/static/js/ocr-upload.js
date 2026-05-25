document.addEventListener('DOMContentLoaded', () => {
    const fileInput = document.getElementById('ocrFile');
    const previewWrap = document.getElementById('uploadPreview');
    const previewImg = document.getElementById('previewImage');
    const previewName = document.getElementById('previewFileName');

    if (!fileInput) return;

    fileInput.addEventListener('change', () => {
        const file = fileInput.files?.[0];
        if (!file) {
            previewWrap?.classList.remove('show');
            return;
        }

        if (!['image/jpeg', 'image/png'].includes(file.type)) {
            alert('仅支持 JPG、PNG 格式');
            fileInput.value = '';
            previewWrap?.classList.remove('show');
            return;
        }

        const reader = new FileReader();
        reader.onload = e => {
            if (previewImg) previewImg.src = e.target.result;
            if (previewName) previewName.textContent = file.name;
            previewWrap?.classList.add('show');
        };
        reader.readAsDataURL(file);
    });
});

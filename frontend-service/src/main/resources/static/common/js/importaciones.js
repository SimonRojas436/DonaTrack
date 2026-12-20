function actualizarEstadoArchivo(input) {
    const fileEmpty = document.getElementById('fileEmpty');
    const filePreview = document.getElementById('filePreview');
    const fileName = document.getElementById('fileName');
    const fileSize = document.getElementById('fileSize');
    const dropzone = document.getElementById('dropzone');

    if (input.files && input.files[0]) {
        const file = input.files[0];

        // Carga los datos del archivo en la vista previa
        fileName.textContent = file.name;
        fileSize.textContent = formatearTamano(file.size);

        // Muestra la vista previa y oculta la leyenda vacía
        fileEmpty.classList.add('d-none');
        filePreview.classList.remove('d-none');

        // Cambia el borde a verde de confirmación
        dropzone.style.borderColor = '#198754';
        dropzone.classList.add('bg-success', 'bg-opacity-10');
    }
}

function quitarArchivo(event) {
    event.stopPropagation(); // Evita reabrir el selector de archivos al hacer clic en la X

    const input = document.getElementById('csvFile');
    const fileEmpty = document.getElementById('fileEmpty');
    const filePreview = document.getElementById('filePreview');
    const dropzone = document.getElementById('dropzone');

    // Resetea el input de tipo file
    input.value = '';

    // Vuelve al estado inicial
    filePreview.classList.add('d-none');
    fileEmpty.classList.remove('d-none');

    // Restaura los bordes originales
    dropzone.style.borderColor = '#cbd5e1';
    dropzone.classList.remove('bg-success', 'bg-opacity-10');
}

function formatearTamano(bytes) {
    if (bytes === 0) return '0 Bytes';
    const k = 1024;
    const sizes = ['Bytes', 'KB', 'MB', 'GB'];
    const i = Math.floor(Math.log(bytes) / Math.log(k));
    return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i];
}
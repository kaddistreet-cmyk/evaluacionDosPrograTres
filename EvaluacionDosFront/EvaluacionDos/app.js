const API_EVENTOS = 'http://localhost:8080/api/eventos';
const API_PONENTES = 'http://localhost:8080/api/ponentes';

window.onload = function () {
    cargarPonentes();
    cargarEventos();
};

async function cargarPonentes() {
    const response = await fetch(API_PONENTES);
    const ponentes = await response.json();

    const select = document.getElementById('ponenteId');
    select.innerHTML = '<option value="">Seleccione un ponente</option>';

    ponentes.forEach(p => {
        select.innerHTML += `
            <option value="${p.id}">
                ${p.nombre} - ${p.especialidad}
            </option>
        `;
    });
}

async function cargarEventos() {
    const response = await fetch(API_EVENTOS);
    const eventos = await response.json();

    const tabla = document.getElementById('tabla-eventos');
    tabla.innerHTML = '';

    eventos.forEach(e => {
        tabla.innerHTML += `
            <tr>
                <td>${e.id}</td>
                <td>${e.nombre}</td>
                <td>${e.tipo}</td>
                <td>${e.fecha}</td>
                <td>${e.capacidad}</td>
                <td>${e.ponente ? e.ponente.nombre : 'Sin ponente'}</td>
            </tr>
        `;
    });
}

async function crearEvento() {
    const evento = {
        nombre: document.getElementById('nombre').value,
        tipo: document.getElementById('tipo').value,
        fecha: document.getElementById('fecha').value,
        capacidad: parseInt(document.getElementById('capacidad').value),
        ponente: {
            id: parseInt(document.getElementById('ponenteId').value)
        }
    };

    const response = await fetch(API_EVENTOS, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(evento)
    });

    const datos = await response.json();
    document.getElementById('msg-crear').textContent = JSON.stringify(datos, null, 2);

    cargarEventos();
}

async function eliminarEvento() {
    const id = document.getElementById('eliminar-id').value;

    const response = await fetch(`${API_EVENTOS}/${id}`, {
        method: 'DELETE'
    });

    const datos = await response.json();
    document.getElementById('msg-eliminar').textContent = JSON.stringify(datos, null, 2);

    cargarEventos();
}
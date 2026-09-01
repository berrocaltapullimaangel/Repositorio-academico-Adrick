const clave = 'registro-de-gastos';
const categorias = ['Comida', 'Transporte', 'Estudios', 'Otros'];
const soles = new Intl.NumberFormat('es-PE', { style: 'currency', currency: 'PEN' });
const formulario = document.querySelector('#formulario');
const descripcion = document.querySelector('#descripcion');
const monto = document.querySelector('#monto');
const categoria = document.querySelector('#categoria');
const fecha = document.querySelector('#fecha');
const mes = document.querySelector('#mes');
const guardar = document.querySelector('#guardar');
const cancelar = document.querySelector('#cancelar');
const mensaje = document.querySelector('#mensaje');
let idEnEdicion = null;
let gastos = cargarGastos();

function fechaDeHoy() {
  const hoy = new Date();
  const anio = hoy.getFullYear();
  const mesActual = String(hoy.getMonth() + 1).padStart(2, '0');
  const dia = String(hoy.getDate()).padStart(2, '0');
  return `${anio}-${mesActual}-${dia}`;
}

function cargarGastos() {
  try {
    const guardado = localStorage.getItem(clave);
    if (guardado !== null) {
      const datos = JSON.parse(guardado);
      if (Array.isArray(datos)) return datos;
    }
  } catch {
    mensaje.textContent = 'No se pudieron leer los gastos guardados.';
  }

  const hoy = fechaDeHoy();
  return [
    { id: 1, descripcion: 'Almuerzo', centimos: 1500, categoria: 'Comida', fecha: hoy },
    { id: 2, descripcion: 'Pasaje', centimos: 350, categoria: 'Transporte', fecha: hoy },
    { id: 3, descripcion: 'Cuaderno', centimos: 1250, categoria: 'Estudios', fecha: hoy },
  ];
}

function guardarCambios(nuevosGastos) {
  try {
    localStorage.setItem(clave, JSON.stringify(nuevosGastos));
  } catch {
    mensaje.textContent = 'No se pudieron guardar los cambios en este navegador.';
    return false;
  }

  gastos = nuevosGastos;
  return true;
}

function renderizar() {
  const visibles = gastos
    .filter(gasto => gasto.fecha.slice(0, 7) === mes.value)
    .sort((a, b) => b.fecha.localeCompare(a.fecha) || b.id - a.id);

  const total = visibles.reduce((suma, gasto) => suma + gasto.centimos, 0);
  document.querySelector('#total').textContent = soles.format(total / 100);
  const subtotales = document.querySelector('#subtotales');
  subtotales.replaceChildren();
  for (const nombre of categorias) {
    const subtotal = visibles
      .filter(gasto => gasto.categoria === nombre)
      .reduce((suma, gasto) => suma + gasto.centimos, 0);
    const item = document.createElement('li');
    const valor = document.createElement('strong');
    valor.textContent = soles.format(subtotal / 100);
    item.append(nombre, valor);
    subtotales.append(item);
  }

  const movimientos = document.querySelector('#movimientos');
  movimientos.replaceChildren();
  document.querySelector('#vacio').hidden = visibles.length > 0;
  document.querySelector('#contenedor-tabla').hidden = visibles.length === 0;
  for (const gasto of visibles) {
    const fila = movimientos.insertRow();
    const detalle = fila.insertCell();
    detalle.textContent = gasto.descripcion;
    const etiqueta = document.createElement('small');
    etiqueta.textContent = gasto.categoria;
    detalle.append(etiqueta);
    fila.insertCell().textContent = gasto.fecha.split('-').reverse().join('/');
    fila.insertCell().textContent = soles.format(gasto.centimos / 100);
    const acciones = fila.insertCell();
    acciones.append(
      crearBoton('Editar', gasto.descripcion, () => editarGasto(gasto)),
      crearBoton('Eliminar', gasto.descripcion, () => eliminarGasto(gasto))
    );
  }
}

function crearBoton(texto, detalle, accion) {
  const boton = document.createElement('button');
  boton.type = 'button';
  boton.textContent = texto;
  boton.className = texto === 'Eliminar' ? 'secundario eliminar' : 'secundario';
  boton.setAttribute('aria-label', `${texto} ${detalle}`);
  boton.addEventListener('click', accion);
  return boton;
}

function editarGasto(gasto) {
  idEnEdicion = gasto.id;
  descripcion.value = gasto.descripcion;
  monto.value = (gasto.centimos / 100).toFixed(2);
  categoria.value = gasto.categoria;
  fecha.value = gasto.fecha;
  document.querySelector('#titulo-formulario').textContent = 'Editar gasto';
  guardar.textContent = 'Guardar cambios';
  cancelar.hidden = false;
  mensaje.textContent = '';
  descripcion.setCustomValidity('');
  descripcion.focus();
}

function limpiarFormulario() {
  idEnEdicion = null;
  formulario.reset();
  descripcion.setCustomValidity('');
  fecha.value = fechaDeHoy();
  document.querySelector('#titulo-formulario').textContent = 'Nuevo gasto';
  guardar.textContent = 'Agregar gasto';
  cancelar.hidden = true;
}

function eliminarGasto(gasto) {
  if (!window.confirm(`¿Eliminar el gasto «${gasto.descripcion}»?`)) return;
  if (!guardarCambios(gastos.filter(item => item.id !== gasto.id))) return;
  if (idEnEdicion === gasto.id) limpiarFormulario();
  renderizar();
  mensaje.textContent = 'Gasto eliminado.';
}

formulario.addEventListener('submit', evento => {
  evento.preventDefault();
  const nombre = descripcion.value.trim();
  if (!nombre) {
    descripcion.setCustomValidity('Escribe una descripción.');
    descripcion.reportValidity();
    return;
  }

  const enEdicion = idEnEdicion !== null;
  const gasto = {
    id: idEnEdicion ?? Date.now(),
    descripcion: nombre,
    centimos: Math.round(monto.valueAsNumber * 100),
    categoria: categoria.value,
    fecha: fecha.value,
  };
  const nuevosGastos = enEdicion
    ? gastos.map(item => item.id === idEnEdicion ? gasto : item)
    : [...gastos, gasto];

  if (!guardarCambios(nuevosGastos)) return;
  mes.value = gasto.fecha.slice(0, 7);
  limpiarFormulario();
  renderizar();
  mensaje.textContent = enEdicion ? 'Cambios guardados.' : 'Gasto agregado.';
});

descripcion.addEventListener('input', () => descripcion.setCustomValidity(''));
cancelar.addEventListener('click', () => {
  limpiarFormulario();
  mensaje.textContent = '';
  descripcion.focus();
});
mes.addEventListener('change', () => {
  if (!mes.value) mes.value = fechaDeHoy().slice(0, 7);
  renderizar();
});

limpiarFormulario();
mes.value = fechaDeHoy().slice(0, 7);
renderizar();

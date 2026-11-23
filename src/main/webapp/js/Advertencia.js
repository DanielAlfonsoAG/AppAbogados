document.querySelector('#eliminar button').addEventListener('click', function(event) {
    // Mostrar cuadro de confirmación
    var confirmacion = confirm("IMPORTANTE: Recuerde que debe eliminar los casos relacionados con este entidad \n\
    Si no se crearan fallos al vizualisar los casos \n\
    ¿Estás seguro de que deseas eliminar este registro?");
    
    if (confirmacion) {
      // Si el usuario confirma, se envía el formulario
      document.getElementById('eliminar').submit();
    }
    else {
      // Si el usuario cancela, no pasa nada (se puede añadir lógica aquí si lo deseas)
      event.preventDefault();
      console.log("Eliminación cancelada");
    }
  });



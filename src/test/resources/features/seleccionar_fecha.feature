# language: es
@ui
Característica: Interacciones con jQuery UI Datepicker
  Como candidato SQA
  Quiero seleccionar y validar fechas en el demo de Datepicker
  Para demostrar habilidades con Serenity BDD + Screenplay

  Antecedentes:
    Dado que el usuario abre la página del Datepicker
    Y cambia al iframe donde se encuentra el demo

  @datepicker
  Escenario: Reserva de una cita seleccionando una fecha en el calendario
    Cuando hace clic en el campo de selección de fecha
    Y selecciona el día 15 del mes actual
    Entonces la fecha seleccionada debería mostrarse en el campo de texto

  @datepicker
  Escenario: Selección de una fecha específica en un mes diferente
    Cuando hace clic en el campo de selección de fecha
    Y navega hasta el próximo mes
    Y selecciona el día 10 del próximo mes
    Entonces la fecha seleccionada debería mostrarse en el campo de texto

  @datepicker
  Escenario: Validación de campo bloqueado
    Cuando intenta ingresar manualmente la fecha "01/01/2025" en el campo de texto
    Entonces no se debería permitir la edición manual y solo se debe seleccionar desde el calendario
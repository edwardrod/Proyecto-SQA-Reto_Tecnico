# BUG REPORT — El datepicker permite edición manual (debería ser solo por calendario)

**ID:** UI-DATEPICKER-001  
**Severidad:** Alta (viola regla de negocio y permite datos inconsistentes)  
**Prioridad:** Alta  
**Estado:** Nuevo  
**Componente:** Campo de fecha (input `#datepicker`) / Datepicker  
**Ambiente:** Windows 10/11, Chrome/Edge (últimas versiones), ejecución con Serenity BDD + Cucumber  
**URL de referencia:** Demo Datepicker (jQuery UI) y/o página del proyecto donde se usa el mismo patrón

---

## Descripción

Según el criterio funcional, **no se debe permitir la edición manual** del campo de fecha; la fecha solo puede seleccionarse desde el calendario (datepicker).  
Actualmente, el campo **sí acepta escritura manual** y toma el valor tipeado, por lo que se puede **bypassear** el control de calendario.  
Además, el atributo `readonly` **no está presente**, por lo que la automatización que valida este criterio **falla**.

---

## Precondiciones

- Navegar a la página con el datepicker.
- En el demo de jQuery UI, el input está dentro de un iframe `.demo-frame`.

---

## Pasos para reproducir

1. Abrir la página del Datepicker.
2. (Si aplica) Cambiar al iframe del demo.
3. Enfocar el campo de fecha `#datepicker`.
4. Escribir una fecha válida (ej. `07/15/2025`) o cualquier cadena que el control acepte.
5. Presionar *Tab* o *Enter*.

---

## Resultado esperado

- No se debe poder escribir con el teclado ni pegar valores en el input.
- El valor del campo **solo** cambia al seleccionar una fecha desde el calendario.
- El input debe exponer `readonly` (o mecanismo equivalente) y bloquear *keydown/keypress/paste*.

---

## Resultado observado

- El campo permite escribir y **persiste** el valor ingresado manualmente.
- El atributo `readonly` no está presente.
- La prueba automatizada que valida solo-lectura falla (la *Question* espera `readonly` y/o que el valor no cambie por tecleo).

---

## Evidencia

- En ejecución, `Attribute.of(DatepickerPage.DATE_INPUT).named("readonly")` devuelve `null`/vacío.
- El escenario “no se permite la edición manual y solo es posible seleccionar una fecha desde el calendario” falla porque el sistema acepta la entrada manual.

---

## Sugerencias de corrección (cualquiera de las siguientes o combinación)

1. **Hacer el input de solo lectura** y dejar que el datepicker lo rellene por JS:

   ```html
   <input id="datepicker" readonly>
   ```

2. **Bloquear entrada por teclado y pegado** (además de `readonly`, para robustez):

   ```javascript
   $("#datepicker")
     .prop("readonly", true)
     .on("keydown paste", (e) => e.preventDefault());
   ```
---


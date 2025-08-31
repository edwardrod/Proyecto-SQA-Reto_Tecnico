package stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.es.*;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.annotations.Managed;

import org.openqa.selenium.WebDriver;

import co.sqa.reto.tasks.*;
import co.sqa.reto.questions.InputValue;
import co.sqa.reto.questions.IsReadOnly;

public class DatepickerStepDefinitions {

    @Managed(driver = "chrome")
    WebDriver hisBrowser;

    private Actor usuario;

    @Before
    public void setTheStage() {
        usuario = Actor.named("Eduar");
        usuario.can(BrowseTheWeb.with(hisBrowser));
    }

    @Dado("que el usuario abre la página del Datepicker")
    public void abreLaPagina() {
        usuario.attemptsTo(NavigateToDatepicker.open());
    }

    @Y("cambia al iframe donde se encuentra el demo")
    public void cambiaAlIframe() {
        usuario.attemptsTo(SwitchToDemoIframe.now());
    }

    @Cuando("hace clic en el campo de selección de fecha")
    public void abreElCalendario() {
        usuario.attemptsTo(OpenCalendar.onTheInput());
    }

    @Cuando("selecciona el día {int} del mes actual")
    public void seleccionaDiaMesActual(int dia) {
        usuario.attemptsTo(SelectDay.number(dia));
    }

    @Cuando("navega hasta el próximo mes")
    public void navegaProximoMes() {
        usuario.attemptsTo(GoToNextMonth.click());
    }

    @Cuando("selecciona el día {int} del próximo mes")
    public void seleccionaDiaProximoMes(int dia) {
        usuario.attemptsTo(SelectDay.number(dia));
    }

    @Entonces("la fecha seleccionada debería mostrarse en el campo de texto")
    public void validaFechaEnCampo() {
        usuario.attemptsTo(Ensure.that(InputValue.ofDatepicker()).isNotEmpty());
    }

    @Cuando("intenta ingresar manualmente la fecha {string} en el campo de texto")
    public void intentaIngresarManual(String fecha) {
        usuario.attemptsTo(EnterDate.value(fecha));
    }

    @Entonces("no se debería permitir la edición manual y solo se debe seleccionar desde el calendario")
    public void validaSoloLectura() {
        usuario.attemptsTo(Ensure.that(IsReadOnly.forDatepicker()).isTrue());
    }
}

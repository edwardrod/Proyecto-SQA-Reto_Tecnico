# Reto Técnico – Automatización UI (Serenity BDD + Cucumber + Screenplay)

Automatización de pruebas sobre el demo **jQuery UI Datepicker** usando **Serenity BDD + Cucumber + Screenplay** (Gradle, Java).  
Incluye escenarios de selección de fecha y validaciones sobre el campo del datepicker.

---

## 🧱 Stack
- **Java 11/17** (recomendado 17)
- **Gradle Wrapper** (`./gradlew`)
- **Serenity BDD 4.x** + **Cucumber JUnit**
- **Screenplay Pattern**
- **WebDriver** (Chrome por defecto)

---

## 🗂️ Estructura
```
src
├── main
│   ├── java
│   │   └── co.sqa.reto
│   │       ├── exceptions        # Manejo de excepciones personalizadas
│   │       ├── models            # Modelos y DTOs utilizados en los requests/responses
│   │       ├── questions         # Questions de Screenplay para validar respuestas
│   │       ├── tasks             # Tasks de Screenplay que orquestan
│   │       └── ui                # UserInterface donde se definen los elementos web
│   └── resources                 # Recursos generales (archivos de configuración)
│
└── test
├── java
│   ├── runners               # Clases Runner de Cucumber + Serenity
│   └── stepdefinitions       # Definición de pasos (glue code)
└── resources
├── features              # Archivos .feature escritos en Gherkin
└── serenity.properties   # Configuración de Serenity
```

## ⚙️ Configuración

### `serenity.properties` (en la raíz del proyecto)
> Si no existe, créalo con este contenido base:
```
serenity.project.name=Reto Tecnico - Datepicker
webdriver.driver=chrome
serenity.take.screenshots=FOR_EACH_STEP
serenity.outputDirectory=target/site/serenity
```
Ejecutar Chrome en modo “headless” opcional:
```
chrome.switches=--headless=new,--window-size=1366,768
```

---

## ▶️ Ejecución

### Todo el suite + reporte
```bash
./gradlew clean test aggregate
./gradlew clean test aggregate -Dcucumber.filter.tags="@datepicker"
```
## 📸 Evidencias (screenshots en cada paso)

**Se controlan con serenity.take.screenshots:**
```
FOR_EACH_STEP (recomendado)

AFTER_EACH_STEP

FOR_FAILURES
```
Los pantallazos y reportes se generan dentro de target/site/serenity.

## 🧪 Cómo añadir escenarios

- Crea/edita src/test/resources/features/datepicker.feature.

- Implementa los pasos en src/test/java/.../stepdefinitions.

- Ejecuta ./gradlew test aggregate.

**Asegúrate de que el glue de Cucumber coincide con el paquete de tus step definitions (en tu Runner).**

## 🐞 Reporte de BUGs
```
/docs/bugs/UI-DATEPICKER-001.md
```

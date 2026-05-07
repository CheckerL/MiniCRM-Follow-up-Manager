# MiniCRM Follow-up Manager

## 1. Kurzbeschreibung

MiniCRM Follow-up Manager ist eine kleine Web-App zum Verwalten von Kontakten und Follow-up-Aufgaben. Man kann Kontakte anlegen, suchen, löschen und pro Kontakt Aufgaben mit Fälligkeitsdatum und Status planen.

## 2. Warum das Projekt zu CRM/Business-Software passt

CRM-Systeme helfen Unternehmen dabei, Kundenbeziehungen strukturiert zu pflegen. Dieses Projekt bildet einen kleinen, typischen CRM-Ausschnitt ab: Kontakte werden gesammelt, wichtige Notizen gespeichert und nächste Schritte als Follow-up-Aufgaben geplant.

## 3. Technologien

- Java 17
- Spring Boot
- Maven
- HTML5
- CSS
- Vanilla JavaScript
- REST API mit JSON
- In-Memory-Speicherung mit Java-Listen

## 4. Architektur einfach erklärt

- `ContactController` nimmt HTTP-Anfragen entgegen und gibt JSON-Antworten zurück.
- `ContactService` enthält die Geschäftslogik und speichert Kontakte in einer Liste.
- `Contact` ist eine einfache Datenklasse für Kontakte.
- `FollowUpTask` ist eine einfache Datenklasse für Aufgaben.
- Das Frontend ruft die REST-Endpunkte mit `fetch()` auf und rendert die Kontakte im Browser.

## 5. REST-Endpunkte

| Methode | Pfad | Beschreibung |
| --- | --- | --- |
| GET | `/api/contacts` | Alle Kontakte anzeigen |
| POST | `/api/contacts` | Neuen Kontakt hinzufügen |
| DELETE | `/api/contacts/{contactId}` | Kontakt löschen |
| POST | `/api/contacts/{contactId}/tasks` | Aufgabe zu Kontakt hinzufügen |
| PATCH | `/api/contacts/{contactId}/tasks/{taskId}/done` | Aufgabe als erledigt markieren |

## 6. Startanleitung

### Backend starten

Im Projektordner:

```bash
mvn spring-boot:run
```

Das Backend läuft danach unter:

```text
http://localhost:8080
```

### Frontend öffnen

Die Datei `frontend/index.html` im Browser öffnen.

Alternativ kann man im Ordner `frontend` einen kleinen lokalen Server starten:

```bash
python -m http.server 5500
```

Danach im Browser öffnen:

```text
http://localhost:5500
```

## 7. Was ich im Bewerbungsgespräch dazu sagen kann

- Das Projekt ist bewusst klein gehalten, damit die Architektur klar erklärbar bleibt.
- Der Controller ist nur für HTTP zuständig, der Service für die Logik und Speicherung.
- Die Daten liegen nur im Arbeitsspeicher. Das ist einfach, aber nach einem Neustart sind neue Daten weg.
- Das Frontend kommuniziert per `fetch()` mit der REST API und arbeitet komplett ohne Framework.
- Die App zeigt einen typischen CRM-Prozess: Kontakt erfassen, Follow-up planen und Aufgabe abschließen.

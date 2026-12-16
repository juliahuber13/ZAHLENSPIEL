# Zahlen-Geheimcode

## Projektbeschreibung

Zahlen-Geheimcode ist ein einfaches Java-Konsolenspiel. Der Computer erzeugt
einen zufälligen Geheimcode aus den Ziffern 0 bis 9. Jede Ziffer darf höchstens
zweimal vorkommen und die Ziffer 0 darf an erster Stelle stehen.

Der Spieler wählt zu Beginn jeder Runde eine Schwierigkeitsstufe:

| Stufe | Stellen | Maximale Versuche |
|---|---:|---:|
| 1 - Leicht | 4 | 5 |
| 2 - Mittel | 6 | 7 |
| 3 - Schwer | 8 | 9 |

## Farbsystem

- **Lila:** Richtige Ziffer an der richtigen Stelle.
- **Orange:** Richtige Ziffer an der falschen Stelle.
- **Standardfarbe:** Ziffer kommt nicht im Geheimcode vor oder wurde bereits
  entsprechend ihrer tatsächlichen Häufigkeit berücksichtigt.

Ziffern können höchstens zweimal im Geheimcode vorkommen. Die Auswertung prüft zuerst
alle richtigen Positionen und danach mögliche Treffer an falschen Positionen.
Jede Ziffer des Geheimcodes wird höchstens einmal berücksichtigt.

## Eingaben

Ein Tipp muss genau so viele Ziffern enthalten, wie die gewählte
Schwierigkeitsstufe vorgibt. Es sind nur Ziffern von 0 bis 9 erlaubt. Keine
Buchstaben, Leerzeichen, Sonderzeichen oder leere Eingaben. Ungültige Eingaben
zählen nicht als Versuch.

Mit `X` oder `x` kann eine laufende Runde ohne Versuchsabzug abgebrochen
werden. Anschließend erscheint wieder die Frage nach einer weiteren Runde.

Nach Gewinn oder Niederlage fragt das Programm:
`Möchtest du noch eine Runde spielen? (J/N)`. Mit `J` oder `j` beginnt eine neue
Runde, mit `N` oder `n` wird das Programm beendet.

## Autor

Julia Huber

## Starten

Das Projekt benötigt ein Java Development Kit. In der IDE kann `src/Main.java`
über die main-Methode gestartet werden. Alternativ:

```text
javac src\Main.java
java -cp src Main
```

# Benutzerhandbuch – Zahlen-Geheimcode

## 1. Programm starten

1. Öffne das Projekt in IntelliJ IDEA.
2. Öffne `src/Main.java`.
3. Starte die `main`-Methode mit dem grünen Play- oder Debug-Button.

Alternativ im Projektverzeichnis:

```text
javac src\Main.java
java -cp src Main
```

## 2. Schwierigkeitsstufe wählen

- `1` – leicht: 4 Ziffern | 5 Versuche
- `2` – mittel: 6 Ziffern | 7 Versuche
- `3` – schwer: 8 Ziffern | 9 Versuche

Bei einer ungültigen Auswahl wird die Auswahl erneut abgefragt.

## 3. Tipps eingeben

Gib genau die geforderte Anzahl Ziffern ein. Nur `0` bis `9` sind erlaubt.
Mehrfach vorkommende Ziffern und führende Nullen sind möglich.
Keine Ziffer darf in einem Tipp mehr als zweimal vorkommen.
Bei mehr als zwei gleichen Ziffern erscheint:
`Ungültige Eingabe! Jede Ziffer darf maximal zweimal vorkommen. Bitte versuche es erneut.`

Nicht erlaubt sind:

- Buchstaben und Sonderzeichen
- Leerzeichen
- leere Eingaben
- eine falsche Anzahl Ziffern

Ungültige Tipps werden abgewiesen und kosten keinen Versuch.

## 4. Farbauswertung

- Lila: Richtige Ziffer an der richtigen Stelle.
- Orange: Richtige Ziffer an der falschen Stelle.
- Standardfarbe: Ziffer ist nicht im Code enthalten oder wurde bereits
  entsprechend ihrer Häufigkeit berücksichtigt.

Jede Ziffer wird bei der Farbauswertung nur so oft markiert, wie sie tatsächlich
im Geheimcode enthalten ist.

Nach einem gültigen Tipp werden der aktuelle Versuch, die verbleibenden
Versuche und eine kompakte nummerierte Versuchshistorie angezeigt.

## 5. Runde abbrechen

Gib in der Tippzeile `X` oder `x` ein. Die Runde wird abgebrochen, ohne einen
Versuch zu verbrauchen. Anschließend wird gefragt:
`Möchtest du noch eine Runde spielen? (J/N)`.

## 6. Spielende und neue Runde

Bei einem richtigen Code erscheint eine Glückwunschnachricht und der Code wird
angezeigt. Auch der letzte Versuch kann zum Sieg führen.

Ohne richtigen Code wird nach Aufbrauchen aller Versuche eine Niederlage
angezeigt und der richtige Code wird gezeigt.

Mit `J` oder `j` beginnt eine neue Runde mit neuer Stufenwahl und zurückgesetztem
Spielstand. Mit `N` oder `n` wird das Spiel beendet.

## 7. Debugging in IntelliJ IDEA

1. Setze einen Breakpoint neben `int currentAttempt = 0;` in `playGame`.
2. Starte das Programm mit **Debug**.
3. Untersuche im Fenster **Variables** zum Beispiel `secretCode` und
   `currentAttempt`.
4. Mit **F8** gehst du zur nächsten Zeile, mit **F9** läuft das Programm weiter.

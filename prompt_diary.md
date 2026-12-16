# Prompt Diary – Zahlen-Geheimcode

## Prompt 1 – Erstellung des Spiels

**Datum:** 01.12.2026

**Prompt:**

Erstelle mir ein einfaches Zahlenspiel in Java, bei dem sich der Computer einen vierstelligen Geheimcode ausdenkt und der Spieler diesen erraten muss. Das Spiel soll über die Konsole funktionieren. Verwende einfache Programmierkonzepte, damit ich den Code auch selbst verstehen kann.

**Umsetzung und Ergebnis:**

GitHub Copilot hat die Grundstruktur des Spiels erstellt. Der Geheimcode wird zufällig generiert und der Spieler kann über die Konsole verschiedene Tipps eingeben.

## Prompt 2 – Farbliche Hinweise und Spielregeln

**Datum:** 06.12.2026

**Prompt:**

Ich möchte, dass die Zahlen unterschiedlich eingefärbt werden, je nachdem, ob sie richtig sind oder an der falschen Position stehen. Außerdem soll am Anfang erklärt werden, wie das Spiel funktioniert und was die Farben bedeuten.

**Umsetzung und Ergebnis:**

Die farblichen Rückmeldungen wurden ergänzt. Zusätzlich wurde eine Spielerklärung eingebaut, damit der Spieler die Regeln und die Bedeutung der Farben versteht.

## Prompt 3 – Verschiedene Schwierigkeitsstufen

**Datum:** 10.12.2026

**Prompt:**

Ich möchte drei verschiedene Schwierigkeitsstufen einbauen. Bei der ersten Stufe soll der Code vier Stellen, bei der zweiten sechs Stellen und bei der dritten acht Stellen haben. Die Ziffern sollen von 0 bis 9 gehen und auch mehrfach vorkommen können. Außerdem soll man nach jeder Spielrunde entscheiden können, ob man weiterspielen möchte. Zeige auch die bisherigen Versuche und die verbleibende Versuchsanzahl an.

**Umsetzung und Ergebnis:**

Es wurden drei Schwierigkeitsstufen, eine Versuchshistorie und eine Neustartfunktion eingebaut. Ungültige Eingaben werden abgefangen und kosten keinen Versuch. Außerdem kann eine laufende Spielrunde mit X abgebrochen werden.

## Prompt 4 – Verbesserung des Farbsystems

**Datum:** 14.12.2026

**Prompt:**

Das Farbsystem ist momentan etwas kompliziert, besonders wenn eine Ziffer mehrmals im Geheimcode vorkommt. Ich möchte das Spiel deshalb ähnlich wie Wordle gestalten. Richtige Ziffern an der richtigen Position sollen lila und richtige Ziffern an der falschen Position orange angezeigt werden. Achte darauf, dass mehrfach vorkommende Ziffern richtig ausgewertet werden.

**Umsetzung und Ergebnis:**

Das Farbsystem wurde vereinfacht. Zuerst werden die richtigen Positionen überprüft und anschließend die übrigen Treffer ausgewertet. Dadurch wird verhindert, dass eine Ziffer häufiger farbig markiert wird, als sie tatsächlich im Geheimcode vorkommt.

## Prompt 5 – Anpassung des Schwierigkeitsgrades

**Datum:** 15.12.2026

**Prompt:**

Mir ist beim Spielen aufgefallen, dass man den Geheimcode relativ schnell herausfinden kann, wenn man immer dieselbe Ziffer eingibt. Deshalb möchte ich, dass jede Ziffer sowohl im Geheimcode als auch bei der Eingabe maximal zweimal vorkommen darf. Reduziere außerdem die Versuchsanzahl bei den drei Schwierigkeitsstufen auf 5, 7 und 9 Versuche. Überprüfe das gesamte Spiel auf Fehler und aktualisiere die Dokumentation.

**Umsetzung und Ergebnis:**

Die Anzahl der erlaubten Ziffernwiederholungen wurde begrenzt und die Versuchsanzahlen wurden angepasst. Dadurch muss der Spieler strategischer vorgehen. Die Spielerklärung und die Dokumentationsdateien wurden ebenfalls aktualisiert.

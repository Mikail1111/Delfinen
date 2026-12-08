# Delfinen

Delfinen er et administrationssystem til en svømmeklub.
Programmet er skrevet i Java og bruger en konsolbaseret
brugergrænseflade.

## Gruppe

Gruppenavn: [Mikail]

- [Mikail] - [Mikail1111]

## Scrum Board

[https://github.com/users/Mikail1111/projects/1/views/1]

## Sådan køres programmet

1. Klon projektet fra GitHub.
2. Åbn projektet i IntelliJ IDEA.
3. Vælg projektets Java SDK.
4. Kør Main.java fra src-mappen.

Programmet indlæser automatisk data fra data-mappen.

## Funktioner

- F1-F4: Oprettelse og visning af medlemmer.
- F5-F8: Kontingent, betaling og restance.
- F9-F13: Konkurrencehold, svømmeresultater og Top 5.
- F14: Gemning og indlæsning af data i CSV-filer.

Alle funktionelle krav F1-F14 er implementeret.
Enkelte funktioner mangler afsluttende test.
Status fremgår af user stories og Scrum Board.

Udvidelseskravene U1-U9 er ikke implementeret.

## Test

Projektet bruger JUnit 5.

MemberTest indeholder 8 tests af kontingentberegning,
herunder aldersgrænserne ved 18 og 60 år.

Testene køres fra test-mappen i IntelliJ.

## Dokumentation

Dokumentationen findes i docs-mappen:

- [Team Canvas](docs/team-canvas.md)
- [Domænemodel](docs/domain-model.md)
- [User stories](docs/user-stories.md)
- [Designklassediagram](docs/design-class-diagram.md)

## Data

Programmet indeholder 13 fiktive eksempelmedlemmer
med forskellige medlemskaber, betalingsstatusser
og svømmeresultater.
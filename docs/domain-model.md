```mermaid
classDiagram
    Svømmeklub "1" -- "0..*" Medlem : har
    Medlem "1" -- "1" Medlemskab : har
    Medlem "1" -- "1" Kontingent : betaler

    Medlemskab <|-- AktivtMedlemskab
    Medlemskab <|-- PassivtMedlemskab

    AktivtMedlemskab <|-- Motionsmedlemskab
    AktivtMedlemskab <|-- Konkurrencemedlemskab

    Konkurrencemedlemskab "0..*" -- "1..*" Svømmedisciplin : omfatter
    Konkurrencemedlemskab "0..*" -- "1" Konkurrencehold : tilhører
    Konkurrencemedlemskab "1" -- "0..*" Træningsresultat : har
    Konkurrencemedlemskab "1" -- "0..*" Stævneresultat : har

    Træningsresultat "0..*" -- "1" Svømmedisciplin : vedrører
    Stævneresultat "0..*" -- "1" Svømmedisciplin : vedrører
```

- Medlemmer har enten et aktivt eller passivt medlemskab.
- Aktive medlemmer er enten motions- eller konkurrencesvømmere.
- Medlemmer under 18 år er juniorer.
- Medlemmer fra 18 år er seniorer.
- Konkurrencesvømmere deltager i mindst én svømmedisciplin.
- Konkurrencehold er opdelt i junior- og seniorhold.
- Kontingent afhænger af alder og medlemskab.

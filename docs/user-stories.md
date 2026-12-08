Formanden

F1 – Opret medlem

Som formand vil jeg kunne oprette et medlem, så klubben kan administrere sine medlemmer.

Given: Formanden har et nyt medlem.

When: Navn, fødselsdato og medlemsform indtastes.

Then: Medlemmet oprettes med de korrekte oplysninger. Aktive medlemmer registreres som motionister eller konkurrencesvømmere.

Prioritet: Must have

Estimat: M

Status: Done

F2 – Vælg svømmediscipliner

Som formand vil jeg kunne registrere konkurrencesvømmerens discipliner, så træneren ved, hvilke discipliner medlemmet svømmer.

Given: Et medlem oprettes som konkurrencesvømmer.

When: En eller flere discipliner vælges.

Then: Disciplinerne registreres. Oprettelse uden discipliner afvises.

Prioritet: Must have

Estimat: M

Status: Done

F3 – Unikt medlemsnummer

Som formand vil jeg have, at hvert medlem automatisk får et unikt medlemsnummer, så medlemmerne kan identificeres.

Given: Klubben kan have eksisterende medlemmer.

When: Et nyt medlem oprettes.

Then: Medlemmet får et unikt medlemsnummer, som ikke tidligere har været anvendt.

Prioritet: Must have

Estimat: S

Status: Review

F4 – Medlemsoversigt

Som formand vil jeg kunne se alle medlemmer, så jeg har et overblik over klubbens medlemsbestand.

Given: Klubben har registrerede medlemmer.

When: Formanden vælger medlemsoversigten.

Then: Medlemsnummer, navn, beregnet alder, junior/senior og aktivitetsform vises for hvert medlem.

Prioritet: Must have

Estimat: M

Status: Done

Kassereren

F5 – Beregn kontingent

Som kasserer vil jeg kunne se medlemmernes årlige kontingent, så de bliver opkrævet det korrekte beløb.

Given: Et medlem har en fødselsdato og medlemsform.

When: Kontingentet beregnes.

Then: Beløbet følger nedenstående takster.

Medlemsform

Årligt kontingent

Aktiv junior under 18 år

1000 kr.

Aktiv senior fra 18 til 59 år

1600 kr.

Aktiv senior fra 60 år

1200 kr.

Passivt medlem

500 kr.

Prioritet: Must have

Estimat: M

Status: Done

F6 – Samlet forventet kontingentindtægt

Som kasserer vil jeg kunne se klubbens forventede kontingentindtægt, så jeg kan danne mig et økonomisk overblik.

Given: Klubben har registrerede medlemmer.

When: Den forventede indtægt beregnes.

Then: Alle medlemmers årlige kontingenter summeres, uanset betalingsstatus.

Prioritet: Must have

Estimat: S

Status: Done

F7 – Registrer betaling

Som kasserer vil jeg kunne registrere en kontingentbetaling, så jeg ved, hvilke medlemmer der har betalt.

Given: Et medlem har ikke betalt årets kontingent.

When: Kassereren registrerer betalingen.

Then: Medlemmet registreres som betalt.

Prioritet: Must have

Estimat: S

Status: Review

F8 – Restanceliste

Som kasserer vil jeg kunne se medlemmer i restance, så jeg kan følge op på manglende betalinger.

Given: Klubben har medlemmer med forskellige betalingsstatusser.

When: Kassereren vælger restancelisten.

Then: Kun medlemmer, der ikke har betalt, vises med medlemsnummer, navn og skyldigt beløb.

Prioritet: Must have

Estimat: M

Status: Review

Træneren

F9 – Holdoversigt

Som træner vil jeg kunne se junior- og seniorholdet hver for sig, så jeg har overblik over konkurrencesvømmerne.

Given: Klubben har konkurrencesvømmere.

When: Træneren vælger et hold.

Then: Holdets konkurrencesvømmere og deres discipliner vises efter den korrekte aldersinddeling.

Prioritet: Must have

Estimat: M

Status: Review

F10 – Registrer træningsresultat

Som træner vil jeg kunne registrere træningstider, så jeg kan følge svømmernes bedste resultater.

Given: En konkurrencesvømmer er aktiv i en disciplin.

When: Træneren registrerer en træningstid og dato.

Then: Resultatet gemmes, hvis der ikke findes en tidligere tid, eller den nye tid er hurtigere. Ellers beholdes den tidligere tid, og træneren informeres.

Prioritet: Must have

Estimat: L

Status: Review

F11 – Registrer stævneresultat

Som træner vil jeg kunne registrere stævneresultater, så svømmernes konkurrenceresultater gemmes.

Given: En konkurrencesvømmer har deltaget i et stævne i en registreret disciplin.

When: Stævnets navn, dato, disciplin, placering og tid indtastes.

Then: Stævneresultatet gemmes.

Prioritet: Must have

Estimat: M

Status: Review

F12 – Individuel resultatoversigt

Som træner vil jeg kunne se en konkurrencesvømmers resultater, så jeg kan følge svømmerens præstationer.

Given: En konkurrencesvømmer har registrerede resultater.

When: Træneren vælger svømmeren.

Then: Bedste træningstid med dato i hver disciplin samt alle stævneresultater vises.

Prioritet: Must have

Estimat: M

Status: Review

F13 – Top 5

Som træner vil jeg kunne se de fem hurtigste svømmere i hver aldersgruppe og disciplin, så jeg kan udtage svømmere til konkurrencer.

Given: Konkurrencesvømmere har registrerede træningstider.

When: Træneren vælger en disciplin.

Then: Op til fem juniorer og fem seniorer vises med navn, bedste træningstid og dato, sorteret med hurtigste først. Kun svømmere med en registreret tid i deres aktive disciplin medtages, og hver svømmer vises højst én gang.

Prioritet: Must have

Estimat: L

Status: Done

Alle brugere

F14 – Gem og indlæs data

Som bruger vil jeg have, at systemet gemmer klubbens data, så oplysningerne ikke går tabt, når programmet lukkes.

Given: Der er registreret medlemmer, betalinger og resultater.

When: Programmet lukkes og startes igen.

Then: Alle registrerede oplysninger indlæses fra tekstfiler.

Prioritet: Must have

Estimat: L

Status: Review

Supplerende acceptkriterier

Tomme navne, ugyldige datoer og fødselsdatoer i fremtiden afvises.

Ugyldige medlemsnumre og menuvalg håndteres uden programnedbrud.

Nye medlemmer registreres som ikke-betalt.

Trænings- og stævneresultater i discipliner, som svømmeren ikke er aktiv i, afvises.

Ugyldige svømmetider afvises.

En manglende datafil medfører opstart med en tom klub.

En tom top 5-liste håndteres uden programnedbrud.

Beslutninger og afgrænsninger

Alder beregnes ud fra fødselsdato.

Juniorer er under 18 år.

Seniorer er fra 18 år.

Kontingentrabat gælder aktive medlemmer fra 60 år.

Passive medlemmer er hverken motionister eller konkurrencesvømmere.

Svømmetider gemmes som hele hundrededele af et sekund.

Data gemmes i CSV-tekstfiler.

Udvidelseskravene U1–U9 prioriteres først, når minimumskravene er opfyldt.

Estimering

S: Lille opgave.

M: Mellemstor opgave.

L: Stor opgave.

Alle funktionelle krav F1-F14 er implementeret.

F1, F2, F4, F5, F6 og F13 er markeret some done (De er færdige)

Men de resterende mangler stadig at køre tests på

Der er også lavet 8 JUnit tests og udover det har jeg sat 13 fiktive medlemmere in

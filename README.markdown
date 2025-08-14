# Introduktion

I programmet behandlas registrering och hantering av besökta platser i terminal gentemot användaren. Platserna beskrivs och betygssätts i en uppsättning av attribut för två klasser av besöksplatser (Natur eller Bebyggelse). Programmet erbjuder dessa primära handlingar:
- Visa platser
- Visa detaljerad betygssättning
- Lägga till nya platser
- Ta bort platser
- Uppdatera platser
- Spara platser till en `.csv`-fil och läsa in dem vid nästa programstart

# UML-specifikation

Lösningen består av fem klasser enligt följande:

1. **PlatsMeny** innehåller menykonstruktor och omfattar all konsolinteraktion med användaren. Från användarinput som fångas genom `Scanner`-klassen tillkallas `PlatsMeny`-klassens metoder för att exekvera användarens önskade handlingar; inklusive Visa `Platser`, visa detaljerad betygssättning, lägg till `Plats`, ta bort `Plats`, uppdatera `Plats`, eller spara och avsluta. `PlatsMeny` associeras till `Platser`-klassen.
2. **Platser** innehåller en konstruktor som skapar en `ArrayList` för att lagra `Plats`-objekt. Klassen gör det möjligt att lägga till, ta bort, och uppdatera `Plats`-objekt i arraylistan.
3. **Plats**: Superklass bestående av konstruktor och attribut för platser med tillhörande `set`- och `get`-metoder. Ärvs av subklasserna `Natur` och `Bebyggelse`.
4. **Natur**: Subklass till `Plats` med konstruktor och ytterligare `Natur`-specifika attribut, samt tillhörande `set`- och `get`-metoder.
5. **Bebyggelse**: Subklass till `Plats` med konstruktor och ytterligare `Bebyggelse`-specifika attribut, samt tillhörande `set`- och `get`-metoder.

![UML Diagram](https://github.com/postlundhall/besoksplatser/blob/main/images/UML.png)

# Lösning och bruksanvisning

## Konsolgränssnitt

I konsolen presenterar programmet en meny av möjliga handlingar. Vid uppstart möts användaren av handlingar enligt nedanstående meny. Handling väljs genom att mata in motsvarande siffra och klicka enter.

```
------ Meny ------
1. Visa platser
2. Visa detaljerad betygssättning för en plats
3. Lägg till plats
4. Ta bort plats
5. Uppdatera plats
6. Spara och avsluta
```

I efterföljande menyer guidas användaren med instruktioner om förväntad input och format.

## Platsregistrering

Varje `Plats` som objekt i `Platser`'s `ArrayList`. Vid tillägg av en `Plats` anger användaren allmänna platsattribut, samt specifika attribut för natur- eller bebyggelseplats. Attribut sätts med `set`-metoder innan platsen läggs till i listan. Användaren kan uppdatera en `Plats` genom att ange platsens platsnummer, sedan välja attribut att ändra. Användaren får då tillfälle att ange nytt attributvärde. På motsvarande sätt kan en `Plats` tas bort genom att ange platsnummer, varpå `RemovePlats` använder platsnumret för att radera platsen på motsvarande indexposition i `ArrayList`. 

Exempel på utskrift av platser:

```
#  Plats                    Besöksdatum    Helhetsbetyg
1  Haga                     2013-06-30     4,40
2  Hångstensberget          2021-09-13     4,20
3  Laggarberget             2021-06-12,    3.90
```

## Betygssättning

En detaljerad vy av en `Plats` betygssättning kan visas genom att ange platsens platsnummer. För en `Natur`-plats, som #2 Hångstensberget, visas till exempel:

```
Helhetsbetyget 4.2 för Hångstensberget är genomsnittet av följande betygssättning
där betyg 0.0 ej räknas in:
-----------------------------------------------------------------------------
Växtlighetsbetyg: 4.0
Stigbetyg: 5.0
Bergslighetsbetyg: 3.0
Vattenbetyg: 4.0
Utsiktsbetyg: 5.0
```

## Säkring av användarinput

Programmet validerar användarinput för att säkerställa korrekt format. Vid ogiltiga inputs meddelas användaren och ges ett nytt försök. 
- Om användaren i sin input angett "g" istället för ett platsnummer (t.ex. 2), uppmanas de att ange ett heltal.
- Om ett betyg (t.ex. 8) angivits utanför skalan 1.0–5.0, uppmanas användaren att ange ett giltigt betyg 1.0-5.0.

## Spara och avsluta

Vid val av "Spara och avsluta" sparas alla platser och deras attribut till en `.csv`-fil. Vid nästa programstart läses filen in och platserna återskapas i `ArrayList` med samma attribut. Användaren kan då fortsätta arbeta med de platser som tidigare registrerats. 
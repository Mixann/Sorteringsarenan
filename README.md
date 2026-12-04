# Sorteringsarenan

Power Rangers:
Kevin, Rami, Norali och Alex


### 1. Vad händer när listan dubbleras från 5 000 till 10 000?

| Algoritm       | 5 000      | 10 000     | Ökning |
|----------------|------------|------------|--------|
| Bubble sort    | 12 483 304 | 49 988 214 | 4,0x   |
| Selection sort | 12 497 500 | 49 995 000 | 4,0x   |
| Insertion sort | 6 266 476  | 24 830 110 | 4,0x   |
| Merge sort     | 55 151     | 120 413    | 2,2x   |

Selection sort och Insertion sort fick ungefär 4 gånger fler jämförelser.
Det stämmer med O(n²): när n dubbleras blir n² fyra gånger större.

Merge sort fick ungefär 2,2 gånger fler jämförelser.
Det stämmer med O(n log n): n dubbleras och log n växer bara lite,
så det blir lite drygt dubbelt så många.

### 2. Sorterad och baklänges sorterad lista

Jämförelser vid 10 000 element:

| Algoritm       | Slumpad    | Redan sorterad | Baklänges  |
|----------------|------------|----------------|------------|
| Bubble sort    | 49 991 259 | 9 999          | 49 995 000 |
| Insertion sort | 25 076 735 | 9 999          | 49 994 981 |
| Selection sort | 49 995 000 | 49 995 000     | 49 995 000 |
| Merge sort     | 120 452    | 69 008         | 64 872     |

**Bubble sort och Insertion sort påverkas mest.**

På en redan sorterad lista gör de bara 9 999 jämförelser (n − 1), alltså O(n).
- Bubble sort går igenom listan en gång utan att behöva byta plats på något,
  och då vet den att listan är sorterad och slutar.
- Insertion sort jämför varje tal bara med talet före. Eftersom det redan
  ligger rätt behöver det inte flyttas.

På en baklänges sorterad lista får båda sitt värsta fall, O(n²).
Varje tal ligger så fel som möjligt och måste flyttas hela vägen till rätt plats.

**Selection sort påverkas inte alls.**
Den gör alltid 49 995 000 jämförelser. I varje varv letar den upp det minsta
talet i resten av listan, och för att hitta det måste den titta på alla tal,
oavsett om listan redan är sorterad. Den är därför alltid O(n²).

**Merge sort påverkas lite.**
Den gör ungefär hälften så många jämförelser på sorterade listor. När den
slår ihop två halvor tar den ena halvan slut tidigt, och resten kan då läggas
till utan jämförelser. Den är ändå alltid O(n log n).

### 3. Varför varierar tiden men inte antalet jämförelser?

Antalet jämförelser beror bara på algoritmen och listan. Samma algoritm
på samma lista gör alltid exakt samma steg, så antalet blir alltid detsamma.

Tiden beror däremot på datorn och på Java:
- **Java värmer upp (JIT-kompilering):** De första gångerna en metod körs
  är den långsam. Efter några körningar optimerar Java koden så att den går
  mycket snabbare.
- **Andra program** på datorn tar processorkraft i bakgrunden.
- **Garbage collector:** Java städar minnet ibland, och det kan pausa programmet.
- **Processorns cache och strömsparläge** påverkar också hastigheten.

Exempel från vår körning: Selection sort gjorde 499 500 jämförelser på
1 000 element både på den slumpade och den baklänges listan. Den första
körningen tog 16,2 ms och den andra bara 1,5 ms, eftersom Java hade hunnit
värma upp.

Därför är antalet jämförelser ett mer pålitligt mått än tiden när man
jämför algoritmer.

### 4. Vilken algoritm skulle vi välja för en miljon tal?

Vi skulle välja **Merge sort**, eftersom den är O(n log n) medan de andra är O(n²).

Ungefärligt antal jämförelser för en miljon tal (n = 1 000 000):

| Algoritm          | Big-O      | Jämförelser            |
|-------------------|------------|------------------------|
| Bubble, Selection | O(n²)      | ca 500 000 000 000     |
| Insertion         | O(n²)      | ca 250 000 000 000     |
| Merge sort        | O(n log n) | ca 20 000 000          |

Merge sort gör alltså ungefär **25 000 gånger färre** jämförelser än Selection sort.

Uppskattad tid utifrån våra mätningar vid 10 000 element:
- Listan blir 100 gånger större, så O(n²)-algoritmerna tar ungefär
  100² = 10 000 gånger längre tid. Selection sort (ca 150 ms) skulle då ta
  ungefär **25 minuter** och Bubble sort (ca 300 ms) ungefär **50 minuter**.
- Merge sort skulle bara ta **under en sekund**.

Merge sort är dessutom alltid O(n log n), oavsett om listan är slumpad,
sorterad eller baklänges, så man vet vad man får.

Ett undantag: om listan redan är **nästan sorterad** kan Insertion sort vara
snabbast, eftersom den då närmar sig O(n), som vi såg i fråga 2.
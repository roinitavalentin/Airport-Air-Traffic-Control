Proiectul reprezintă un sistem de gestionare a zborurilor și pistelor de decolare/aterizare, utilizând paradigme de programare orientată pe obiecte și genericitate. Acesta modelează entități precum avioanele, pistele de zbor și managerii aeroportului, oferind o soluție robustă pentru alocarea și gestionarea zborurilor.

Obiective:
Alocarea avioanelor pe pistele disponibile în funcție de priorități.
Gestionarea situațiilor de urgență pentru aterizări rapide.
Monitorizarea stării pistelor (liber/ocupat).
Oferirea de informații detaliate despre zboruri și piste.

Proiectul utilizează clase și ierarhii pentru a modela entitățile relevante:
Airplane: Reprezintă avioanele, având atribute precum modelul, ID-ul zborului, locațiile de plecare și sosire, timpii de decolare/aterizare și starea curentă (ex: “WAITING_FOR_TAKEOFF”).
Runway: Modelează pistele de zbor, utilizând o coadă de priorități pentru avioane.
AirportManager: Centralizează informațiile despre avioane și piste, facilitând interacțiunea între ele.
Clasa Runway folosește tipuri generice pentru a permite alocarea doar a tipurilor specifice de avioane (WideBodyAirplane, NarrowBodyAirplane).
Prioritizarea avioanelor se face folosind comparatori diferiți pentru decolare și aterizare:
Aterizările de urgență au prioritate maximă.
Decolările și aterizările sunt ordonate în funcție de timpii doriți.
Proiectul include clase pentru gestionarea excepțiilor, cum ar fi IncorrectRunwayException și UnavailableRunwayException, pentru a asigura o alocare corectă a resurselor.
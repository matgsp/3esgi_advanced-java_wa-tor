# Wa-Tor

Lancement : `mvn javafx:run`. Touches : **Espace** pause / reprise, **Échap** quitter.

## Classes

**`eductive.model`** (aucun import JavaFX)

- `Sea` : la grille torique ; gère les voisins, les déplacements, la chasse et l'ordre aléatoire des tours.
- `Animal` : classe abstraite ; sa méthode `act` déroule un tour et délègue aux sous-classes ce qui est propre à l'espèce.
- `Tuna` : se déplace vers une case vide voisine et ne meurt jamais de faim.
- `Shark` : mange un thon voisin s'il y en a un, sinon se déplace ; meurt après trois tours sans repas.
- `AnimalVisitor` : permet de distinguer les espèces sans tester leur type.
- `Census` : compte les thons et les requins.
- `PopulationHistory` : garde les effectifs des 300 derniers tours, pour le graphique.
- `WatorRules` : les constantes du sujet.
- `Position` : une case (ligne, colonne).

**`eductive.view`**

- `WatorApp` : point d'entrée ; construit la mer, l'avance à 10 tours par seconde et relaie les touches.
- `SeaView` : dessine la grille sur un `Canvas`.
- `StatsPanel` : affiche les compteurs et le graphique des populations.
- `SpeciesColors` : la couleur de chaque espèce, via `AnimalVisitor`.

## Choix de conception

- **Pas de `instanceof`** : la question « thon ou requin ? » passe par le double dispatch (`Animal.accept`). Il sert à la fois à colorer une case et à compter les populations.
- **`act` est une méthode *template*, finale** : l'ordre d'un tour est écrit une seule fois dans `Animal`. Ajouter une espèce ne touche pas au reste.
- **Chaque animal connaît sa position**, tenue à jour par `Sea`. Si cette position ne correspond plus à sa case, c'est qu'il a été mangé : pas besoin d'un drapeau « vivant ».
- **Les animaux ne passent que par `Sea`** : elle seule modifie la grille, et garantit qu'une case ne contient jamais deux animaux.

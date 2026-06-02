# JeuChess

## Description

Ce projet est une implémentation simple en Java de certaines pièces du jeu d'échecs. L'objectif est de modéliser les déplacements des pièces en utilisant les principes de la programmation orientée objet (POO), notamment l'héritage et le polymorphisme.

Les pièces implémentées sont :

* **Rook (Tour)** : déplacement horizontal et vertical.
* **Bishop (Fou)** : déplacement en diagonale.
* **Queen (Reine)** : combinaison des déplacements de la Tour et du Fou.

---

## Structure du projet

### Position

La classe `Position` représente une case de l'échiquier à l'aide d'une ligne (`row`) et d'une colonne (`column`).


Position position = new Position(1, 5);


---

### Piece

La classe `Piece` est la classe mère de toutes les pièces.

Responsabilités :

* Stocker la position actuelle de la pièce.
* Vérifier qu'une position se trouve à l'intérieur de l'échiquier (8 × 8).

---

### Rook

La classe `Rook` hérite de `Piece`.

Une Tour peut se déplacer :

* sur la même ligne ;
* sur la même colonne.

Exemple :


Rook rook = new Rook();


---

### Bishop

La classe `Bishop` hérite de `Piece`.

Un Fou peut se déplacer uniquement en diagonale.

La condition utilisée est :


Math.abs(newPosition.column - position.column)
==
Math.abs(newPosition.row - position.row)


---

### Queen

La classe `Queen` hérite de `Piece`.

La Reine combine les déplacements :

* de la Tour ;
* du Fou.

Elle peut donc se déplacer :

* horizontalement ;
* verticalement ;
* en diagonale.

Exemple :


Position queenPosition = new Position(1, 5);
Queen queen = new Queen(queenPosition);


---

## Exemple d'utilisation


public class Main {
    public static void main(String[] args) {

        Position queenPosition = new Position(1, 5);
        Queen queen = new Queen(queenPosition);

        Position testPosition = new Position(3, 7);

        if (queen.isValidMove(testPosition)) {
            System.out.println("Yes, I can move there.");
        } else {
            System.out.println("Nope, can't do!");
        }
    }
}


---

## Concepts Java utilisés

* Classes et objets
* Constructeurs
* Héritage (`extends`)
* Redéfinition de méthodes
* Utilisation de `this`
* Valeur absolue avec `Math.abs()`
* Encapsulation des données
* Programmation orientée objet (POO)

---

## Auteur
Yeo Germain
# Tower Defense en Java

Projet universitaire réalisé en équipe dans le cadre de ma formation en informatique.

Le projet consiste à développer un jeu de type Tower Defense en Java. Le joueur doit placer des tours sur un plateau afin d'attaquer des ballons qui se déplacent sur un chemin. Le jeu intègre plusieurs types de plateaux, plusieurs types de ballons, des tours, une gestion de progression et des tests unitaires.

## Fonctionnalités

* Création de plateaux de jeu
* Génération d'un chemin sur le plateau
* Affichage du plateau
* Création de plusieurs types de ballons
* Déplacement des ballons sur le chemin
* Gestion de la vitesse et de la résistance des ballons
* Création de tours
* Attaque des ballons par les tours
* Gestion de l'évolution du jeu
* Tests unitaires avec JUnit
* Compilation et exécution avec Makefile

## Technologies utilisées

* Java
* Programmation orientée objet
* JUnit
* Makefile
* Git / GitHub

## Objectif du projet

Ce projet m'a permis de travailler la programmation orientée objet en Java à travers un projet complet réalisé en équipe.

J'ai notamment travaillé sur la modélisation du plateau, l'organisation des classes, la gestion des entités du jeu, les tests, l'utilisation d'un diagramme UML et la collaboration avec Git.

## Travail réalisé

Le projet a été réalisé en plusieurs étapes :

* création des plateaux
* génération des chemins
* création des ballons
* gestion de leur déplacement
* création des tours
* ajout des interactions entre tours et ballons
* mise en place des tests
* amélioration de l'organisation du code
* préparation des livrables

## Équipe

* Mahi-Mezack Desire Christian
* Noah Mateta Geraldo
* Eric-Junior Assaboussa
* Mirdaas Alfa Kaza Alidou

## Lancer le projet

Compiler le projet :

```bash
make compile
```

Lancer les tests :

```bash
make runtests
```

Générer la documentation :

```bash
make doc
```

Créer les fichiers JAR :

```bash
make jar
```

## Commandes manuelles

Compiler le code source :

```bash
javac -encoding UTF-8 -d classes $(find src -name "*.java")
```

Lancer un livrable :

```bash
java -cp classes Livrable5a 11 11
```

Créer un fichier JAR exécutable :

```bash
jar cfe Livrable5a.jar Livrable5a -C classes .
```

Exécuter le fichier JAR :

```bash
java -jar Livrable5a.jar 11 11
```

## Ce que j'ai appris

Ce projet m'a permis de mieux comprendre l'organisation d'un projet Java en équipe, la programmation orientée objet, la séparation des responsabilités entre les classes, l'utilisation de tests unitaires et la compilation d'un projet avec plusieurs fichiers.

## Démo

Ce projet est une application Java exécutée en local.

Aucune démo web n'est disponible.

## Auteur

Mahi-Mezack Desire Christian

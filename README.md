# l2s4-projet-2026

Vous devez *forker* ce projet dans votre espace de travail Gitlab (bouton `Fork`) et vidéo sur le [portail](https://www.fil.univ-lille.fr/portail/index.php?dipl=L&sem=S4&ue=Projet&label=Documents)
Un unique fork doit être réalisé par équipe.

Une fois cela réalisé, supprimer ces premières lignes et remplir les noms des membres de votre équipe.
N'oubliez pas d'ajouter les autres membres de votre équipe aux membres du projet, ainsi que votre enseignant·e (statut Maintainer).

# Equipe

- desire christian mahi mezack 
- Noah MATETA GERALDO
- Eric-Junior ASSABOUSSA
- mirdaas alfa kaza ALIDOU

# Sujet

[Le sujet 2026](https://www.fil.univ-lille.fr/~varre/portail/l2s4-projet/sujet2026.pdf)

# Livrables

Les paragraphes concernant les livrables doivent être remplis avant la date de rendu du livrable. A chaque fois on décrira l'état du projet par rapport aux objectifs du livrable. Il est attendu un texte de plusieurs lignes qui explique la modélisation choisie, et/ou les algorithmes choisis et/ou les modifications apportées à la modélisation du livrable précédent.

Un lien vers une image de l'UML doit être fourni (une photo d'un diagramme UML fait à la main est suffisant).

## Livrable 1

### Atteinte des objectifs

- Création des deux types de plateaux 
- Calcul d’un chemin entre deux bords du
plateau et chemin horizontal et vertical pour la deuxième version du jeu.

### Difficultés restant à résoudre

La mise en place du chemin sur le plateau.
Affiche des cases chemins verticales et horizontales.

### Traivail realiser par chacun des etudiants
Noah MATETA GERALDO s'est occupé des realiser le diagramme UML qui nous a permis de mieux nous retrouver pour le plateau.

desire christian mahi mezack s'est occupé de reflechir sur le plateau et de coder le plateau et les cases simples.  

mirdaas alfa kaza ALIDOU et Eric-Junior ASSABOUSSA se sont  occuper de reflechir sur les cases qui vont representer le chemin et comment le representer sur le plateau.


Eric-Junior ASSABOUSSA s'est occupé de faire le README 


Noah et Désirée ont terminé avec le calcul des chemins et de l'affichage du chemin aléatoire.
Tandis que Eric et Alpha se sont occupés des tests et la rédaction du livrable 1.


## Livrable 2

### Atteinte des objectifs
- Création des ballons 
- gestion du temps et de leur progression sur le plateau

### Difficultés restant à résoudre

On a eu un peu du mal a trouver comment les ballons vont se deplacer sur le chemin 
Et aussi comment l'adapter a notre deuxieme type de plateau mais on a trouver la solution finalement  

### Traivail realiser par chacun des etudiants
On a crée trois type de ballon : Easyballon,Midballon et Harambllon eux trois qui heritent de la class Ballon et chacun a ses propre caracteristique. 

desire christian mahi mezack un ballon avec sa trajectoire sa position actuelle sa vitesse son temps résistance en trois niveaux et une méthode qui le fait avancer à chaque tic jusqu’à sortir du plateau

Noah MATETA GERALDO s'est occupée de coder la class EasyBallon et de faire les test associé et il a aussi corriger quelques codes qui ne suivaient pas la logique du projet 

Eric-Junior ASSABOUSSA s'est occupée de coder la class MidBallon et de faire les test associé 


mirdaas alfa kaza ALIDOU s'est occupée de coder la class HaramBallon et de faire les test associé et aussi le readme 


chacun de nous quatre a ajouter la class qu'il devait faire dans le diagramme UML.



### Les comandes de compilation

compilation du code source: javac -encoding UTF-8 -d classes $(find src -name "*.java")

compilation des test : javac -d classes -cp "junit-console.jar" src/ballon/*.java src/board/*.java src/cell/*.java  src/*.java test/ballon/*.java test/board/*.java test/cell/*.java

execution de tout les test: java -jar junit-console.jar --classpath classes --scan-classpath

execution des programmes:java -cp classes Livrable2b 11 11 4

Création du jar executable: jar cfe Livrable2b.jar Livrable2b -C classes .

execution du jar:java -jar Livrable2b.jar 11 11 4

## Livrable 3

### Atteinte des objectifs

Créer les tours pour détruire les ballons.

### Difficultés restant à résoudre

gerer les evolutions, gerer le fait que la tour vise le ballon le plus avancé sur le plateau avec un variante board, créer autant de version de tour qui font des choses differentes. Gérer la cadence en plus de celle des ballons  

### Traivail realiser par chacun des etudiants

Eric: Affichage des tours livrable4a, nettoyage de la classe Tour et des tests, mise à jour du MAKEFILE, mise à jour du README,
Noah: refonte des cellules, affichage plateaux sans tours livrable4a
Desire: Diagramme UML et livrable4b
Alfa: refonte des tests 
## Livrable 4

### Atteinte des objectifs
### Compilation : on compile src ET tests vers le dossier classes
   COMMANDE : make compile

### Exécution des tests : 
   COMMANDE : make runtests

### Documentation : 
   COMMANDE : make doc

### Création des JARs
   COMMANDE : make jar
### Difficultés restant à résoudre
   - Affichage des tours (livrable4a) : ERIC-JUNIOR
   - Réaliser tous les tests : ALFA 
   - Méthodes pour gérer les évolutions: NOAH
   - Livrable4b: DESIRE


   
## Livrable 5

### Répartition des tâches : 
   - Livrable5a Désiré et Noah
   - Livrable5b Alfa et Eric
   - Readme Noah et Eric
   - UML Désiré
   - Test Alfa

### Atteinte des objectifs

Lancer une partie 

### Difficultés restant à résoudre

gerer toute les actions du joueur permettre d'informer le joueur de ce quil peut fiare ou ce qu'il fait 
### Commande compilation execution

javac -encoding UTF-8 -d classes $(find src -name "*.java")

java -cp classes Livrable5a 11 11 


## Livrable 6

### Atteinte des objectifs

### Difficultés restant à résoudre

# Journal de bord

Le journal de bord doit être rempli à la fin de chaque séance encadrée, et **avant** de quitter la salle. 

Pour chaque semaine on y trouvera :
- ce qui a été réalisé, les difficultés rencontrées et comment elles ont été surmontées (on attend du contenu, pas uniquement une phrase du type "tous les objectifs ont été atteints")
- la liste des objectifs à réaliser d'ici à la prochaine séance encadrée

## Semaine 1

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 2

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 3

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 4

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 5

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 6

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 7

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 8

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 9

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 10

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 11

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 12

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour finaliser le projet et répartition du travail par membre

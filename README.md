## Captures d'écran

### 1. Vue d'ensemble du Multibranch Pipeline

Cette capture montre le scan du dépôt GitHub et la découverte automatique des branches.
![Scan multibranch](screenshots/01-multibranch-scan.png)

### 2. Branches découvertes

Le pipeline a détecté avec succès les branches `main` et `develop`.
![Branches découvertes](screenshots/02-branches.png)

### 3. Build en cours d'exécution

Exécution du pipeline suite à un push sur la branche.
![Build en cours](screenshots/03-build-running.png)

### 4. Succès du Build

La branche `main` a été construite avec succès (boule verte).
![Build réussi](screenshots/04-build-success.png)

### 5. Console Output

Fin de l'exécution du pipeline affichant `BUILD SUCCESS` et `Finished: SUCCESS`.
![Console Output](screenshots/05-console-output.png)

### 6. Résultats des tests JUnit

Les 7 tests unitaires ont été exécutés et validés par Maven.
![Résultats des tests JUnit](screenshots/06-junit-results.png)

---

## Rapport

### Objectif du TP

L'objectif de ce TP était de mettre en place un pipeline d'intégration continue (CI) avec Jenkins, de l'héberger localement tout en l'exposant sur Internet via **ngrok**, et de le lier à un dépôt GitHub en utilisant un **Multibranch Pipeline**. Le projet devait être un projet Java Maven compilable et testable automatiquement.

### Démarche et Difficultés rencontrées

La première étape a consisté à créer un projet Maven simple avec des tests unitaires JUnit 5, puis à le pousser sur GitHub avec deux branches (`main` et `develop`). Ensuite, j'ai configuré le Multibranch Pipeline dans Jenkins en le connectant au dépôt.

**Difficultés :**

1. **L'erreur `No such DSL method 'pipeline'`** : Au début, Jenkins ne reconnaissait pas la syntaxe déclarative. J'ai dû installer le plugin _Pipeline: Declarative_ et redémarrer Jenkins.
2. **L'erreur `Maven_3 not configured`** : Le `Jenkinsfile` demandait une version de Maven non configurée dans l'interface de Jenkins. J'ai résolu ce problème en ajoutant l'installation de Maven dans _Manage Jenkins > Tools_ et en cochant l'option d'installation automatique.
3. **L'erreur `mvn: not found`** : Le serveur Jenkins (tournant sous Linux) n'avait pas Maven installé nativement. La configuration du point précédent a permis à Jenkins de télécharger et d'utiliser Maven dynamiquement lors du build.

### Conclusion

Ce TP m'a permis de comprendre le fonctionnement de l'intégration continue avec Jenkins. Le Multibranch Pipeline est un outil puissant qui permet de tester automatiquement chaque branche indépendamment. L'utilisation de ngrok a été cruciale pour permettre à GitHub d'envoyer des webhooks à mon instance Jenkins locale, automatisant ainsi totalement le processus de build à chaque `git push`. Le pipeline s'exécute désormais de bout en bout avec succès, de la récupération du code jusqu'à la publication des résultats des tests.

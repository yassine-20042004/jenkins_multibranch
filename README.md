# TP Jenkins MultiBranch Pipeline - {{yassine janane}}

Ce dépôt contient un projet Java 17 géré avec Maven dans le cadre d'un TP sur les pipelines **Jenkins Multibranch**. L'objectif est d'automatiser la compilation, l'empaquetage et l'exécution des tests unitaires JUnit 5 pour chaque branche du dépôt GitHub via un `Jenkinsfile` déclaratif et un webhook.

## Prérequis

- **Java 17** (JDK 17)
- **Apache Maven** (configuré dans Jenkins sous le nom `Maven_3`)
- **Git**
- **Jenkins** (avec les plugins *Pipeline*, *GitHub Branch Source* et *Workspace Cleanup*)
- **ngrok** (pour exposer l'instance Jenkins locale sur Internet)

## Structure du dépôt

```text
.
├── Jenkinsfile
├── pom.xml
├── README.md
└── src
    ├── main
    │   └── java
    │       └── com
    │           └── tp
    │               └── App.java
    └── test
        └── java
            └── com
                └── tp
                    └── AppTest.java
```

## Explication du Jenkinsfile

- **Checkout** : récupère automatiquement le code source de la branche détectée via `checkout scm`.
- **Info** : affiche le nom de la branche (`env.BRANCH_NAME`), le numéro de build (`env.BUILD_NUMBER`) ainsi que le hash court du dernier commit (`git rev-parse --short HEAD`).
- **Build** : compile et génère l'archive JAR avec `mvn -B -DskipTests clean package` en ignorant les tests à cette étape.
- **Test** : lance les tests unitaires JUnit 5 via `mvn test` et publie les rapports XML générés dans `target/surefire-reports/*.xml` grâce au bloc `post { always { junit ... } }`.
- **Post-exécution** : nettoie l'espace de travail (`cleanWs()`) dans tous les cas, et affiche un message de succès ou d'échec incluant le nom de la branche.

## Configuration Jenkins Multibranch

1. Dans Jenkins, cliquer sur **New Item**, saisir un nom de job, sélectionner **Multibranch Pipeline** puis valider.
2. Dans la section **Branch Sources**, cliquer sur **Add source** et choisir **GitHub**.
3. Renseigner les identifiants GitHub (si nécessaire) et l'URL du dépôt (`Repository HTTPS URL`).
4. Vérifier que le **Build Configuration** utilise bien **by Jenkinsfile** avec le **Script Path** défini sur `Jenkinsfile`.
5. Dans **Behaviors**, conserver la découverte des branches (**Discover branches**) afin de détecter automatiquement les branches du dépôt.
6. Cliquer sur **Save** puis lancer un **Scan Repository Now** pour déclencher la découverte et les premiers builds.

## Exposition de Jenkins via ngrok

1. Démarrer le tunnel ngrok vers le port local de Jenkins (par défaut `8080`) :
   ```bash
   ngrok http 8080
   ```
2. Copier l'URL publique HTTPS générée par ngrok (par exemple `https://xxxx-xx-xx-xx-xx.ngrok-free.app`).
3. Dans Jenkins, aller dans **Manage Jenkins > Configure System**, repérer la section **Jenkins Location** et mettre à jour **Jenkins URL** avec cette URL HTTPS, puis enregistrer.

## Webhook GitHub

1. Ouvrir le dépôt sur GitHub puis accéder à **Settings > Webhooks > Add webhook**.
2. Dans **Payload URL**, saisir :
   ```text
   https://<ngrok-url>/github-webhook/
   ```
3. Définir **Content type** sur `application/json`.
4. Dans la section des événements déclencheurs, sélectionner **Just the push event**.
5. Cliquer sur **Add webhook** et vérifier que l'icône de livraison passe au vert.

## Captures d'écran

1. ![Configuration du pipeline Multibranch dans Jenkins](screenshots/01-configuration-multibranch.png)
2. ![Résultat du scan des branches dans Jenkins](screenshots/02-scan-branches.png)
3. ![Exécution du pipeline sur la branche main](screenshots/03-pipeline-main.png)
4. ![Exécution du pipeline sur une branche secondaire](screenshots/04-pipeline-branche.png)
5. ![Exposition de Jenkins avec ngrok](screenshots/05-ngrok-tunnel.png)
6. ![Configuration et livraison du Webhook GitHub](screenshots/06-webhook-github.png)

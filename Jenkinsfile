pipeline {
    // Exécution sur n'importe quel agent disponible (environnement Linux attendu)
    agent any

    //tools {
        // Ce nom doit correspondre exactement à la configuration Maven dans Jenkins (Manage Jenkins > Tools)
        //maven 'Maven_3'
    //}

    stages {
        // Étape 1 : Récupération du code source depuis le dépôt SCM (branche courante)
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        // Étape 2 : Affichage des informations sur la branche, le numéro de build et le commit courant
        stage('Info') {
            steps {
                echo "Branche en cours : ${env.BRANCH_NAME}"
                echo "Numéro de build : ${env.BUILD_NUMBER}"
                sh 'git rev-parse --short HEAD'
            }
        }

        // Étape 3 : Compilation et empaquetage du projet Maven sans exécuter les tests
        stage('Build') {
            steps {
                sh 'mvn -B -DskipTests clean package'
            }
        }

        // Étape 4 : Exécution des tests unitaires et archivage des rapports JUnit
        stage('Test') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    // Publication des résultats des tests pour le suivi dans Jenkins
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
    }

    post {
        // Nettoyage systématique de l'espace de travail en fin d'exécution
        always {
            cleanWs()
        }
        // Message en cas de succès du pipeline sur la branche
        success {
            echo "Pipeline réussi sur la branche : ${env.BRANCH_NAME}"
        }
        // Message en cas d'échec du pipeline sur la branche
        failure {
            echo "Échec du pipeline sur la branche : ${env.BRANCH_NAME}"
        }
    }
}

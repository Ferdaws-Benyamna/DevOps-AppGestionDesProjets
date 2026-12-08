pipeline {
    agent any

    environment {
        DOCKER_IMAGE = 'ferdawsbenyamna/backend-app:latest'
        DOCKER_NETWORK = 'app-network'
    }

    stages {
        stage('Checkout Git') {
            steps {
                checkout scm
            }
        }

        stage('Build Maven') {
            steps {
                dir('backend') {
                    sh 'chmod +x mvnw'
                    sh './mvnw clean package -DskipTests'
                }
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t backend-app:latest .'
                sh 'docker tag backend-app:latest $DOCKER_IMAGE'
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    sh '''
                        echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                        docker push "$DOCKER_IMAGE"
                        docker logout
                    '''
                }
            }
        }

        stage('Deploy MySQL') {
            steps {
                sh '''
                    docker network inspect "$DOCKER_NETWORK" >/dev/null 2>&1 || docker network create "$DOCKER_NETWORK"

                    if ! docker container inspect mysql >/dev/null 2>&1; then
                        docker run -d --name mysql \
                            --network "$DOCKER_NETWORK" \
                            --restart unless-stopped \
                            -e MYSQL_ROOT_PASSWORD=root \
                            -e MYSQL_DATABASE=test_db \
                            -p 3306:3306 \
                            mysql:8.0
                    else
                        docker start mysql || true
                        docker network connect "$DOCKER_NETWORK" mysql 2>/dev/null || true
                    fi

                    for i in $(seq 1 60); do
                        if docker exec mysql mysqladmin ping -h 127.0.0.1 -uroot -proot --silent; then
                            echo "MySQL est prêt"
                            exit 0
                        fi
                        sleep 2
                    done

                    echo "MySQL n'a pas démarré correctement"
                    exit 1
                '''
            }
        }

        stage('Deploy Backend') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    sh '''
                        echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                        docker stop backend-app || true
                        docker rm backend-app || true
                        docker pull "$DOCKER_IMAGE"
                        docker run -d --name backend-app --network "$DOCKER_NETWORK" --restart unless-stopped -p 8081:8080 "$DOCKER_IMAGE"
                        docker logout
                    '''
                }
            }
        }

        stage('Verification') {
            steps {
                sh '''
                    docker ps
                    echo "----- BACKEND LOGS -----"
                    docker logs --tail 100 backend-app
                '''
            }
        }
    }
}

pipeline{
	agent any
	
	tools{
		jdk 'JDK21'
	}
	
	environment{
		APP_NAME = 'servicio-producto-jenkins'
		MAVEN_OPTS = 'Xmx1024m'
	}
	
	stages{
		stage('Checkout'){
			steps{
				echo 'Clonando repositorio desde Github...'
				checkout scm
			}
		}
		
		stage('Validar Maven Wrapper'){
			steps {
				echo 'Validando Maven Wrapper...'
				sh 'chmod +x mvnw'
				sh './mvnw -version'
			}
		}
		
		stage('Limpiar Proyecto'){
			steps{
				echo 'Ejecutando clean...'
				sh './mvnw clean'
			}
		}
		stage('Compilar Aplicacion'){
			steps{
				echo 'Compilando proyecto Spring Boot...'
				sh './mvnw compile'
			}
		}
		stage('Pruebas Unitarias'){
			steps{
				echo 'Ejecutando pruebas unitarias...'
				sh './mvnw test -DskipTests'
			}
		}
		stage('Pruebas de Integracion'){
			steps{
				echo 'Ejecutando pruebas de integracion ...'
				sh './mvnw verify -DskipTests'
			}
			
		}
		stage('Empaquetar JAR'){
			steps{
				echo 'Generar artefacto JAR...'
				sh	'./mvnw package -DskipTests'
			}
		}
		stage("Validar Artefacto"){
			steps{
				echo 'Mostrando archivos generados...'
				sh 'ls -lh target/'
			}
		}
	}
	post{
		
		success{
			echo 'Pipeline ejecutado correctamente.'
		}
		failure{
			echo 'El pipeline fallo.'
		}
		always{
			echo 'Fin de ejecucion Jenkins.'
		}
	}
}
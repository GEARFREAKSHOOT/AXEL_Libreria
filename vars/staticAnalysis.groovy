def call(Map config = [:]) {
    // Parámetros: abortPipeline (ejercicio 3) y lógica de ramas (ejercicio 4)
    boolean abortPipeline = config.get('abortPipeline', false)
    String branchName = env.BRANCH_NAME ?: "develop" 

    echo "--- Iniciando Análisis Estático de Código ---"

    // Timeout de 5 minutos según requerimiento [cite: 50]
    timeout(time: 5, unit: 'MINUTES') {
        script {
            // Reemplazo de SonarQube por eco por ahora [cite: 52]
            sh 'echo "Ejecución de las pruebas de calidad de código"'

            // Heurística de aborto [cite: 70, 71, 72, 73, 74, 75]
            if (abortPipeline == true) {
                error "Pipeline abortado: El parámetro 'abortPipeline' es True."
            } else if (branchName == "master") {
                error "Pipeline abortado: Fallo obligatorio en rama master."
            } else if (branchName.startsWith("hotfix")) {
                error "Pipeline abortado: Fallo obligatorio en rama hotfix."
            } else {
                echo "Análisis superado para la rama ${branchName}."
            }
        }
    }
}
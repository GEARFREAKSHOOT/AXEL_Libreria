def call(Map config = [:]) {
    // Parámetros del ejercicio 3 [cite: 51, 59]
    boolean abortPipeline = config.get('abortPipeline', false)
    String branchName = env.BRANCH_NAME ?: "main"

    echo "--- Iniciando Análisis Estático de Código ---"

    // Timeout de 5 minutos obligatorio 
    timeout(time: 5, unit: 'MINUTES') {
        script {
            // CAMBIO AQUÍ: Usamos 'bat' en lugar de 'sh' para Windows 
            bat 'echo "Ejecución de las pruebas de calidad de código"'

            // Lógica de aborto del ejercicio 4 [cite: 70, 71, 72, 73, 74, 75]
            if (abortPipeline == true) {
                error "Pipeline abortado: El parámetro 'abortPipeline' es True." [cite: 71]
            } else if (branchName == "master") {
                error "Pipeline abortado: Fallo obligatorio en rama master." [cite: 73]
            } else if (branchName.startsWith("hotfix")) {
                error "Pipeline abortado: Fallo obligatorio en rama hotfix." [cite: 74]
            } else {
                echo "Análisis superado para la rama ${branchName}." [cite: 75]
            }
        }
    }
}
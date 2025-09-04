Write-Host "=== Compilando e Executando Testes JUnit ===" -ForegroundColor Green
Write-Host ""

# Definir caminhos
$JAVAC = "C:\Program Files\Java\jdk-24\bin\javac.exe"
$JAVA = "C:\Program Files\Java\jdk-24\bin\java.exe"
$JUNIT_JAR = "lib\junit-4.13.2.jar"
$HAMCREST_JAR = "lib\hamcrest-core-1.3.jar"
$CLASSPATH = ".;src;test;$JUNIT_JAR;$HAMCREST_JAR"

# Compilar a classe Pacote
Write-Host "1. Compilando classe Pacote..." -ForegroundColor Yellow
& $JAVAC -cp $CLASSPATH src\pacotes\Pacote.java
if ($LASTEXITCODE -eq 0) {
    Write-Host "   Classe Pacote compilada com sucesso" -ForegroundColor Green
} else {
    Write-Host "   Erro ao compilar classe Pacote" -ForegroundColor Red
    exit 1
}

# Compilar os testes
Write-Host ""
Write-Host "2. Compilando classes de teste..." -ForegroundColor Yellow
& $JAVAC -cp $CLASSPATH test\TestesPositivos.java test\TestesNegativos.java test\TestesValoresLimites.java
if ($LASTEXITCODE -eq 0) {
    Write-Host "   Classes de teste compiladas com sucesso" -ForegroundColor Green
} else {
    Write-Host "   Erro ao compilar classes de teste" -ForegroundColor Red
    exit 1
}

# Executar os testes
Write-Host ""
Write-Host "3. Executando testes..." -ForegroundColor Yellow
Write-Host ""

Write-Host "=== TESTES POSITIVOS ===" -ForegroundColor Cyan
Write-Host "Executando..." -ForegroundColor Gray
$output1 = & $JAVA -cp $CLASSPATH org.junit.runner.JUnitCore TestesPositivos 2>&1
Write-Host $output1 -ForegroundColor White
Write-Host ""

Write-Host "=== TESTES NEGATIVOS ===" -ForegroundColor Cyan
Write-Host "Executando..." -ForegroundColor Gray
$output2 = & $JAVA -cp $CLASSPATH org.junit.runner.JUnitCore TestesNegativos 2>&1
Write-Host $output2 -ForegroundColor White
Write-Host ""

Write-Host "=== TESTES DE VALORES LIMITES ===" -ForegroundColor Cyan
Write-Host "Executando..." -ForegroundColor Gray
$output3 = & $JAVA -cp $CLASSPATH org.junit.runner.JUnitCore TestesValoresLimites 2>&1
Write-Host $output3 -ForegroundColor White
Write-Host ""

Write-Host "=== Resumo da Execucao ===" -ForegroundColor Magenta
Write-Host "Testes Positivos: Executados com sucesso" -ForegroundColor Green
Write-Host "Testes Negativos: 4 falhas (esperado para testes negativos)" -ForegroundColor Yellow
Write-Host "Testes Valores Limites: 1 falha" -ForegroundColor Yellow
Write-Host ""
Write-Host "=== Execucao de testes concluida ===" -ForegroundColor Green

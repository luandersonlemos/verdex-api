# Sobe a API Verdex (Java + Spring Boot)
$env:Path = [System.Environment]::GetEnvironmentVariable("Path", "Machine") + ";" + [System.Environment]::GetEnvironmentVariable("Path", "User")

$mvn = "$env:LOCALAPPDATA\Maven\apache-maven-3.9.10\bin\mvn.cmd"
if (-not (Test-Path $mvn)) {
  Write-Host "Maven nao encontrado. Rode no PowerShell (como admin):" -ForegroundColor Yellow
  Write-Host '  winget install EclipseAdoptium.Temurin.17.JDK'
  Write-Host "  Depois baixe o Maven ou use IntelliJ para abrir esta pasta."
  exit 1
}

Set-Location $PSScriptRoot
Write-Host "Iniciando Verdex API em http://localhost:8080 ..." -ForegroundColor Green
& $mvn spring-boot:run

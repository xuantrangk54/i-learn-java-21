# file: setenv.ps1
$env:JAVA_HOME = "C:\jdk-21.0.2"
$env:PATH = "$env:JAVA_HOME\bin;" + $env:PATH
Write-Host "Using JAVA_HOME = $env:JAVA_HOME"
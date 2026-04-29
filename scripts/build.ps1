$ErrorActionPreference = "Stop"

$raiz = Split-Path -Parent $PSScriptRoot
$clases = Join-Path $raiz "target\classes"
$jar = Join-Path $raiz "rushhour.jar"

if (Test-Path $clases) {
    Remove-Item -Recurse -Force $clases
}

New-Item -ItemType Directory -Force -Path $clases | Out-Null

$fuentes = Get-ChildItem -Path (Join-Path $raiz "src\main\java") -Recurse -Filter "*.java"
javac --release 11 -encoding UTF-8 -d $clases $fuentes.FullName
jar --create --file $jar --main-class rushhour.RushHour -C $clases .

Write-Host "Generado rushhour.jar"


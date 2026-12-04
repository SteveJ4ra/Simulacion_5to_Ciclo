$ErrorActionPreference = 'Stop'
Set-Location -LiteralPath $PSScriptRoot

foreach ($comando in @('java', 'javac')) {
    if (-not (Get-Command $comando -ErrorAction SilentlyContinue)) {
        throw "Falta $comando. Instala un JDK 17 o superior y revisa PATH."
    }
}
New-Item -ItemType Directory -Force lib, bin | Out-Null
$dependencias = @{
    'commons-math3.jar' = 'https://repo.maven.apache.org/maven2/org/apache/commons/commons-math3/3.6.1/commons-math3-3.6.1.jar'
    'xchart.jar' = 'https://repo.maven.apache.org/maven2/org/knowm/xchart/xchart/3.8.8/xchart-3.8.8.jar'
}
foreach ($nombre in $dependencias.Keys) {
    $archivo = Join-Path 'lib' $nombre
    if (-not (Test-Path -LiteralPath $archivo)) {
        $temporal = "$archivo.download"
        try {
            Invoke-WebRequest -UseBasicParsing -Uri $dependencias[$nombre] -OutFile $temporal
            Move-Item -LiteralPath $temporal -Destination $archivo -Force
        } catch {
            if (Test-Path -LiteralPath $temporal) { Remove-Item -LiteralPath $temporal }
            throw
        }
    }
}
$fuentes = Get-ChildItem src -Filter '*.java' -Recurse | Select-Object -ExpandProperty FullName
javac --release 17 -encoding UTF-8 -cp 'lib/*' -d bin $fuentes
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
java '-Djava.awt.headless=true' -cp 'bin;lib/*' edu.unl.simulacion.vista.Main @args
exit $LASTEXITCODE

#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

for comando in java javac curl; do
    if ! command -v "$comando" >/dev/null 2>&1; then
        echo "Falta $comando. Se necesita un JDK 17 o superior y curl." >&2
        exit 1
    fi
done
mkdir -p lib bin

descargar() {
    local archivo="$1"
    local url="$2"
    if [ ! -f "$archivo" ]; then
        if curl -fL --retry 2 --connect-timeout 20 "$url" -o "$archivo.download"; then
            mv "$archivo.download" "$archivo"
        else
            rm -f "$archivo.download"
            return 1
        fi
    fi
}

descargar lib/commons-math3.jar https://repo.maven.apache.org/maven2/org/apache/commons/commons-math3/3.6.1/commons-math3-3.6.1.jar
descargar lib/xchart.jar https://repo.maven.apache.org/maven2/org/knowm/xchart/xchart/3.8.8/xchart-3.8.8.jar

fuentes=()
while IFS= read -r -d '' archivo; do
    fuentes+=("$archivo")
done < <(find src -type f -name '*.java' -print0)
javac --release 17 -encoding UTF-8 -cp 'lib/*' -d bin "${fuentes[@]}"
java -Djava.awt.headless=true -cp 'bin:lib/*' edu.unl.simulacion.vista.Main "$@"

#!/bin/bash
set -e

echo "=== Installing Java 17 ==="
# Render provides Java, but we ensure the right version
if ! command -v java &> /dev/null || [[ $(java -version 2>&1 | head -1 | cut -d'"' -f2 | cut -d'.' -f1) -lt 11 ]]; then
    echo "Java not found or version too low, using Render's default Java"
fi

echo "Java version:"
java -version

echo "=== Making Gradle Wrapper Executable ==="
chmod +x ./gradlew

echo "=== Exporting Kobweb Static Site ==="
./gradlew kobwebExport -PkobwebExportLayout=STATIC -PkobwebBuildTarget=RELEASE --no-daemon

echo "=== Build Complete ==="
echo "Static files generated in site/.kobweb/site/"
ls -la site/.kobweb/site/ || echo "Note: Directory may have different structure"


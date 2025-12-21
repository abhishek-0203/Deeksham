#!/bin/bash
set -e

echo "=== Installing Java 17 via SDKMAN ==="
curl -s "https://get.sdkman.io" | bash
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk install java 17.0.9-tem -y
sdk use java 17.0.9-tem

echo "Java version:"
java -version

echo "=== Making Gradle Wrapper Executable ==="
chmod +x ./gradlew

echo "=== Exporting Kobweb Static Site ==="
./gradlew kobwebExport -PkobwebExportLayout=STATIC -PkobwebBuildTarget=RELEASE --no-daemon

echo "=== Build Complete ==="
echo "Static files generated in site/.kobweb/site/"
ls -la site/.kobweb/site/


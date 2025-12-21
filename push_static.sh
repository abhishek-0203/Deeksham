#!/bin/bash
# Run this script to push static site to git

cd /Users/ashwani/Kobweb/Deeksham

echo "=== Adding static site files ==="
git add -f site/.kobweb/site/
git add site/.gitignore
git add render.yaml

echo "=== Checking staged files ==="
git diff --cached --name-only

echo "=== Committing ==="
git commit -m "Add pre-built static site with JS bundle for Render.com"

echo "=== Pushing ==="
git push

echo "=== Done! ==="
echo "Now go to Render.com and trigger a manual deploy"


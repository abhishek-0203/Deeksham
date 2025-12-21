# Deploying to Render.com

This guide explains how to deploy the Deeksham website as a static site on Render.com.

## Quick Deploy (Recommended)

### Option 1: Using Render Blueprint

1. Push your code to a Git repository (GitHub, GitLab, or Bitbucket)
2. Go to [Render Dashboard](https://dashboard.render.com)
3. Click **"New"** → **"Blueprint"**
4. Connect your repository
5. Render will automatically detect the `render.yaml` file and configure the deployment

### Option 2: Manual Setup

1. Go to [Render Dashboard](https://dashboard.render.com)
2. Click **"New"** → **"Static Site"**
3. Connect your repository
4. Configure the following settings:

   | Setting | Value |
   |---------|-------|
   | **Name** | deeksham |
   | **Build Command** | `./build.sh` |
   | **Publish Directory** | `site/.kobweb/site` |

5. Under **Environment**, add:
   - `JAVA_VERSION` = `17`

6. Click **"Create Static Site"**

## Build Requirements

- **Java**: 17 (Render provides this by default)
- **Gradle**: Included via wrapper (gradlew)
- **Node.js**: Required for Kotlin/JS compilation

## Build Command

The `build.sh` script runs:
```bash
./gradlew kobwebExport -PkobwebExportLayout=STATIC -PkobwebBuildTarget=RELEASE --no-daemon
```

## Output Directory

Static files are generated in: `site/.kobweb/site/`

## Troubleshooting

### Build Fails
- Ensure `gradlew` has execute permissions: `git update-index --chmod=+x gradlew`
- Check that Java 17 is available in the build environment

### 404 Errors on Routes
- The `render.yaml` includes rewrite rules for SPA routing
- All routes will be redirected to `index.html`

### Slow Builds
- First build may take longer due to Gradle dependency downloads
- Subsequent builds will be faster due to caching

## Local Testing

Test the static export locally before deploying:

```bash
# Export the static site
./gradlew kobwebExport -PkobwebExportLayout=STATIC -PkobwebBuildTarget=RELEASE

# Serve the static files locally (requires a static file server)
cd site/.kobweb/site
npx serve .
```

## Custom Domain

After deployment, you can add a custom domain in Render:
1. Go to your static site's settings
2. Click on **"Custom Domains"**
3. Add your domain and follow the DNS configuration instructions


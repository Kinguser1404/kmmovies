# KmMovies

Cloudstream 3 extension scaffolded and repaired from KmMovies.cs3.

## Add to Cloudstream 3

Open **Cloudstream 3 → Settings → Extensions → Add Repository** and paste:

```
https://raw.githubusercontent.com/Kinguser1404/kmmovies/builds/repo.json
```

## Automated Builds

Push Kotlin source changes to the `main` branch. The included GitHub Actions workflow compiles `.cs3` plugins, regenerates `plugins.json`, and publishes updates to the `builds` branch.

> Ensure **Settings → Actions → General → Workflow permissions** is set to **Read and write permissions**.

# Lab 14 — Pipeline CI/CD avec GitHub Actions et SonarQube

Copie de consultation du [projet publié](https://github.com/KOSYSH/pipeline-ci-cd). Les captures proviennent de la démonstration de ce projet.

## Application et pipeline

**Figure 01 — Application Spring Boot dans VS Code.** Le projet Maven expose la route /hello et contient un test de l’application.

![Application Spring Boot dans VS Code](captures/01-app.png)

**Figure 02 — Dockerfile multi-stage dans VS Code.** Maven construit le JAR et l’image Temurin exécute l’application.

![Dockerfile multi-stage dans VS Code](captures/01b-dockerfile.png)

**Figure 03 — Workflow CI/CD dans VS Code.** Les jobs enchaînent les tests, le contrôle SonarQube et la livraison avec Podman. Le runner démarre une instance SonarQube temporaire et utilise le jeton intégré de GitHub pour GHCR.

![Workflow CI/CD dans VS Code](captures/02-workflow.png)

## Contrôles du pipeline

**Figure 04 — Échec du test sur GitHub Actions.** Le test volontairement en échec bloque l’analyse et la publication.

![Échec du test sur GitHub Actions](captures/03-tests-rouges.png)

**Figure 05 — Échec du seuil SonarQube sur GitHub Actions.** SonarQube bloque la livraison après avoir mesuré une couverture inférieure au seuil de 80 %. Les deux jobs de livraison sont ignorés.

![Échec du seuil SonarQube sur GitHub Actions](captures/04-gate-rouge.png)

**Figure 06 — Exécution complète après correction.** Les tests et le seuil de qualité passent. L’image est construite et publiée.

![Exécution complète après correction](captures/05-succes.png)

**Figure 07 — Publication et test de l’image.** GHCR reçoit les tags latest et du commit. Le conteneur renvoie le message Spring Boot.

![Publication et test de l’image](captures/06-registre.png)

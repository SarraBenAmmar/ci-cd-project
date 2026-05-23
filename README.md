# Projet CI/CD : Jenkins + SonarQube + Nexus

**Mastère CCDAD 1** | **Enseignant : Hedi MAGROUN**

---

## 👥 Équipe

| Membre | Travail réalisé |
|--------|-----------------|
| **Ameni Yousfi** | SonarQube + Nexus (Qualité + Artéfacts) |
| **Sarra Ben Ammar** | Jenkins (Pipeline CI/CD) |


---

## 🎯 Objectif

Créer un pipeline automatisé qui :
1. **Build** le code
2. **Analyse** la qualité (SonarQube)
3. **Publie** l'artéfact (Nexus)
4. **Échoue** si le code n'est pas de qualité

---

## 🏗️ Architecture
Code → Jenkins → SonarQube (Quality Gate) → Nexus (Storage)
↓ ↓ ↓
Build Analyse Publication

## 📦 Notre Stack Technique

| Outil | Port | Géré par |
|-------|------|----------|
| Jenkins | 8080 | Sarra ben ammar |
| SonarQube | 9000 | Ameni Yousfi |
| Nexus | 8081 | Ameni Yousfi |

---

## 🔧 Ce que chacun a fait

### 👨‍💻 Sarra Ben Ammar (Jenkins)
- Installation et configuration Jenkins
- Création du pipeline (Jenkinsfile)
- Configuration des credentials (tokens SonarQube + Nexus)
- Orchestration entre les 3 outils

### 👩‍💻 Ameni Yousfi (SonarQube + Nexus)
- Installation SonarQube et Nexus
- Configuration des Quality Gates SonarQube
- Génération du token d'intégration
- Création des repositories Nexus (hosted, proxy)
- Vérification des artéfacts publiés


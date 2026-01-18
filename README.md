# MAANS LMS

## 📌 Présentation du projet

**MAANS LMS** est une application **mobile (frontend uniquement)** développée avec **Kotlin et Jetpack Compose**, dédiée à la **consultation de cours et de contenus pédagogiques**. Le projet s’inscrit dans une démarche moderne de digitalisation de l’apprentissage, avec une interface fluide, intuitive et entièrement construite avec les composants Compose.

Ce dépôt contient **exclusivement la partie frontend** de l’application. Aucune logique backend ni base de données distante n’est intégrée à ce stade.

---

## 🎯 Objectifs du projet

* Concevoir une interface mobile moderne pour un LMS (Learning Management System)
* Mettre en pratique **Jetpack Compose** pour la création d’UI Android
* Offrir une expérience utilisateur simple, fluide et agréable
* Préparer une base frontend prête à être connectée à un backend ultérieur

---

## 📱 Fonctionnalités actuelles

* Écrans de consultation des cours
* Navigation fluide entre les pages
* Interface responsive adaptée aux écrans Android
* Design moderne basé sur Material Design

---

## 🛠️ Technologies utilisées

### Frontend Mobile

* **Kotlin** – Langage principal
* **Jetpack Compose** – UI déclarative Android
* **Material 3** – Design system
* **Android Studio** – Environnement de développement

### Outils

* **Git & GitHub** – Gestion de versions
* **Gradle** – Gestion du build

---

## 📂 Structure du projet

```text
maans-lms/
├── app/
│   ├── src/main/java/   # Composables & logique UI
│   ├── src/main/res/    # Ressources (icons, thèmes)
│   └── AndroidManifest.xml
├── gradle/
├── build.gradle
├── settings.gradle
└── README.md
```

---

## ⚙️ Prérequis

Avant l’installation, assure-toi d’avoir :

* **Android Studio (Arctic Fox ou +)**
* **JDK 8 ou supérieur**
* **SDK Android configuré**
* Un **émulateur Android** ou un **téléphone physique**

---

## 🚀 Procédure d’installation

### 1️⃣ Cloner le dépôt

```bash
git clone https://github.com/Christianregis/maanslms_android.git
cd maanslms_andoid
```

---

### 2️⃣ Ouvrir le projet dans Android Studio

* Lancer **Android Studio**
* Cliquer sur **Open**
* Sélectionner le dossier `maans-lms`

Android Studio synchronisera automatiquement **Gradle**.

---

### 3️⃣ Vérifier la configuration

* SDK Android correctement installé
* Version de Gradle compatible
* Aucun plugin manquant

---

### 4️⃣ Lancer l’application

* Démarrer un **émulateur Android** ou connecter un téléphone
* Cliquer sur ▶️ **Run**

L’application s’ouvrira automatiquement.

---

## 🧠 Architecture UI (Compose)

* Utilisation de **Composables réutilisables**
* Séparation claire des écrans
* Gestion de l’état avec `remember` et `mutableStateOf`
* Navigation prête à être étendue

---

## 🚧 Limites actuelles

* Pas de backend intégré
* Données statiques ou simulées
* Pas d’authentification

---

## 📈 Évolutions prévues

* Connexion à une API REST (Laravel / Firebase)
* Authentification utilisateurs
* Téléchargement et lecture de contenus
* Notifications
* Mode hors ligne

---

## 👤 Auteur

**Christian Régis CHEUKAP TATOUN**
Développeur d’applications – Web & Mobile

---

## 📄 Licence

Projet à usage pédagogique et démonstratif.
Toute réutilisation doit mentionner l’auteur.

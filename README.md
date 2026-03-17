# Gestion de la CIUP - Projet SAE S2

**Auteurs :** Youcef BOUZID, Yassine RHARRABTI & NAQUAL  
**Technologies :** Java (Swing MVC), JUnit, UML  
**Contexte :** Projet transversal de BUT Informatique de 1ère année (DOO, IHM, Qualité).

## 🎯 Présentation
Cette application bureautique permet la gestion centralisée de la Cité Internationale Universitaire de Paris (CIUP). Elle offre une interface administrateur complète pour superviser les résidences, les étudiants et les services associés.

## ⚙️ Fonctionnalités
* **Gestion des Maisons :** Ajout, consultation et suivi des "Maisons Internationales".
* **Gestion des Étudiants :** Inscription, édition et affectation des résidents.
* **Services de Restauration :** Suivi des prestations et accès à la restauration.
* **Interface Graphique (IHM) :** Navigation fluide réalisée en Java Swing avec gestion des événements.

## 🛠️ Architecture Technique
Le projet a été pensé pour respecter les standards de qualité logicielle :
* **DOO (Développement Orienté Objet) :** Architecture MVC (Modèle-Vue-Contrôleur) stricte, conçue au préalable sur Visual Paradigm (UML).
* **Qualité :** Validation de la logique métier (Modèles) par des tests unitaires automatisés via JUnit.

---

## 🚀 Comment ouvrir notre projet (Guide Eclipse)

**Méthode 1 : Importation directe (Recommandée)**
1. Téléchargez le dossier du projet sur votre ordinateur.
2. Ouvrez **Eclipse** dans le dossier contenant ce projet.
3. Cliquez sur `File` puis `Import...`.
4. Dans la fenêtre qui s'ouvre, cliquez sur `General` puis sur `Existing Projects into Workspace` et faites `Next`.
5. Sélectionnez le dossier `CIUP` et validez.

**Méthode 2 : Glisser-déposer manuel**
1. Créez un nouveau projet Java classique dans Eclipse.
2. Glissez tout simplement les dossiers `src/` et `tests/` dans votre projet via la barre latérale.

**Exécution :**
* **Application :** Lancez la classe principale `src/Application/ApplicationCIUP.java`.
* **Tests :** Pour exécuter les tests métiers, lancez les classes du dossier `tests/CIUPTest/`.
# Rapport — Gestion des formations et étudiants (JavaFX + JDBC)

## 1. Contexte & Objectif
Application JavaFX connectée à une base SQLite via JDBC pour gérer des étudiants par formation. Les identifiants sont VARCHAR. La moyenne doit être ∈ [0,20] (validée côté application et côté BD).

## 2. Architecture (MVC)
- **Model**: `Formation`, `Student`
- **DAO**: `FormationDAO`, `StudentDAO`
- **View**: `main_view.fxml`, `add_student_dialog.fxml`, `application.css`
- **Controller**: `MainController`, `AddStudentController`
- **BD**: SQLite (`app.db`) avec contraintes (CHECK sur moyenne)

## 3. Fonctionnalités clés
- ComboBox des formations → TableView filtrée
- Ajout d’un étudiant via boîte de dialogue
- Validation de la moyenne (alerte si hors [0,20]) + contrainte BD
- Calcul et affichage de la moyenne de la formation

## 4. Contraintes respectées
- Validation moyenne: application + BD (CHECK)
- IDs en VARCHAR
- Navigation dynamique formations ↔ étudiants
- JDBC + gestion erreurs utilisateur

## 5. Captures d’écran (à insérer)
1. Fenêtre principale avec ComboBox & TableView
2. Boîte de dialogue d’ajout
3. Alerte “La moyenne doit être comprise entre 0 et 20.”

## 6. Exécution
- Configurer JavaFX SDK en VM options, ajouter sqlite-jdbc dans `lib/` (Project Structure → Libraries).
- Lancer `com.example.sfapp.MainApp` depuis IntelliJ.

## 7. Améliorations possibles
- Modifier / Supprimer un étudiant
- Validators côté UI (regex, champs requis)
- DAO tests unitaires
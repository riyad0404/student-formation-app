# Student & Formation App (Plain Java Project: JavaFX + SQLite JDBC)

## What this folder is
A ready-to-run **non‑Maven** IntelliJ project scaffold using JavaFX (FXML + Scene Builder) and SQLite via JDBC.
You only need to point IntelliJ to your JavaFX SDK and drop the `sqlite-jdbc` JAR into `lib/`.

### 0) Prereqs
- JDK 17 or 21
- JavaFX SDK installed (you already have it)
- Download `sqlite-jdbc-<version>.jar` (from https://github.com/xerial/sqlite-jdbc/releases) and put it into `lib/`

### 1) Open in IntelliJ (New Project from Existing Sources)
1. **File → New → Project from Existing Sources…** → select this folder (`student-formation-plain`).
2. Project Structure → **Libraries** → `+ Java` → add:
   - Your `JavaFX SDK/lib` directory as a library.
   - The `lib/sqlite-jdbc-*.jar` file.
3. Project Structure → **Modules** → make sure `src/` is marked as *Sources* and `resources/` as *Resources*.
4. Create a run configuration: **Run → Edit Configurations → + Application**
   - **Name**: Run App
   - **Main class**: `com.example.sfapp.MainApp`
   - **Use classpath of module**: select your module
   - **VM options** (point to JavaFX SDK path):
     ```
     --module-path "PATH_TO_FX_SDK/lib" --add-modules javafx.controls,javafx.fxml
     ```

### 2) First run
- Run the configuration. On first start, the app will create `app.db`, apply schema, and seed data.
- Pick a formation in the ComboBox → students table fills. Click **Ajouter étudiant** to insert a new student.
- If moyenne is outside [0..20], the app shows an error and DB also rejects it.

### 3) Folder layout
```
student-formation-plain/
├─ src/com/example/sfapp/...            (Java sources)
├─ resources/views/...                  (FXML + CSS)
├─ resources/db/schema.sql, seed.sql    (schema & sample data)
└─ lib/                                  (add sqlite-jdbc-x.y.z.jar here)
```

### 4) How to export as ZIP
- Close the app. In your file explorer, compress the `student-formation-plain` folder to ZIP.
- Submit the ZIP along with your short report (see REPORT.md).

### Notes
- This app follows the assignment exactly (formations table, students table, moyenne validation both in app and DB, dynamic navigation). See the attached atelier instructions.
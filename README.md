# Smart Campus Management System

> A collaborative Java project by Manish Chahal and Moulik

A Java console-based campus management project.

## Requirements
- JDK 17 or newer (JDK 21 recommended)
- Visual Studio Code
- VS Code extension: **Extension Pack for Java**
- MySQL is optional. Without MySQL, the Java application uses its local CSV persistence mode where supported.

## Open in VS Code
1. Extract this ZIP file.
2. In VS Code, choose **File → Open Folder** and select the extracted `SmartCampusManagementSystem` folder (the folder containing this README).
3. Install the recommended **Extension Pack for Java** if VS Code asks.
4. Open the integrated terminal (**Terminal → New Terminal**).
5. Run the command for your operating system:

### macOS / Linux
```bash
chmod +x run-java.sh
./run-java.sh
```

### Windows
```bat
run-java.bat
```

The script compiles all Java source files into `out/` and starts the console application through `Main.java`. You can also use the VS Code build task with **Terminal → Run Build Task**.

## Optional MySQL setup
The Java application checks for MySQL at `localhost:3306` using the settings in:
`src/com/smartcampus/util/DatabaseConnection.java`

Current defaults:
- Database: `smart_campus_db`
- Username: `root`
- Password: `password`

If your MySQL username/password differ, update those constants before running. Execute `database/smart_campus.sql` in MySQL Workbench first. Download MySQL Connector/J 9.4.0 and place its JAR in `lib/`. The run scripts now add `lib/*` to the compile and runtime classpaths. See `JDBC_SETUP.txt` for the exact steps. If MySQL or its driver is unavailable, the app reports CSV local file mode.

## Project structure
- `src/` — Java source code
- `database/` — MySQL schema and seed SQL
- `data/` — sample CSV data
- `web/` — unused static HTML/CSS/JavaScript demo files; the Java app does not serve them
- `.vscode/` — VS Code task and recommended extensions
- `run-java.sh`, `run-java.bat` — compile and run scripts

## Notes
`Main.java` is the single Java entry point and always starts the console application. The `web/` demo files are not part of the terminal workflow.

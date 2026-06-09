# Android-Automation-Termux-Shizuku-Rish

A Java application to automate Android UI using adb commands via Shizuku (`rish`) directly from Termux.

## Prerequisites

Before running the automation, ensure you have the following set up on your Android device:

1. **Install Termux:** Get the latest version of [Termux](https://termux.dev/) from F-Droid.
2. **Install Shizuku:** Install the [Shizuku](https://shizuku.rikka.app/) app and start it (via Wireless Debugging or ADB).
3. **Export Shizuku to Termux (`rish`):**
   - Open the Shizuku app.
   - Scroll down to **Use Shizuku in terminal apps**.
   - Tap **Export and edit files** (this will export `rish` and `rish_shizuku.dex` to `/data/local/tmp/shizuku`).
   - Open Termux and run the following commands to install the `rish` executable:
     ```bash
     cp /data/local/tmp/shizuku/rish* $PREFIX/bin/
     chmod +x $PREFIX/bin/rish
     ```
4. **Configuration:** 
   Ensure `automation.properties` has the correct path to the `rish` executable (e.g., `rish.adb.path=rish`).

## Example Ascript Usage

`Ascript` (`.ascript`) is a custom scripting language built for this project to define automation workflows. It supports variables, conditionals, loops, and UI interactions.

Here is a simple example showing how to open an app and click a button conditionally:

```ascript
// Disable stopping on failure
STOP_ON_FAIL FALSE

// Set variables
SET $package "com.example.app"
SET $activity "com.example.app.MainActivity"

LOG "Starting automation for $package"
OPEN_ACTIVITY $package $activity
WAIT 3000

// Dump the current screen UI to check for elements
DUMP_UI

// Conditional logic based on UI text
IF FOUND_TEXT "Login" {
    LOG "Login screen detected, tapping Login..."
    CLICK_BY_TEXT "Login"
    WAIT 2000
} ELSE {
    LOG "Already logged in, skipping login step"
}
```

## Running the Automation

Build the project using Maven and run the resulting jar, passing your `.ascript` file as an argument:

```bash
mvn clean package
java -jar target/Shizuku_rish_adb_automation-1.0-SNAPSHOT.jar src/main/resources/sample.ascript
```

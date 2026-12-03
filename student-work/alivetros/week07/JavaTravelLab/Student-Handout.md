# Java Travel Lab

Student handout | OpenMeteoDemo.java | Setup and first run

Goal: run a Java application that collects a destination, requests weather and nearby venues, and uses Gemini to produce a travel report. Use Visual Studio Code (VS Code) to edit the code and its integrated terminal to run it.

## 1. Install or check your tools

Install VS Code from https://code.visualstudio.com/ and a Java Development Kit (JDK). JDK 21 or newer is recommended for VS Code; the application itself uses Java 11+ features. A JDK includes both java and javac. A Java runtime alone is not enough.

In VS Code, open Extensions (the blocks icon), search for Extension Pack for Java by Microsoft, and install it. If you install Java while VS Code is open, close and reopen VS Code.

## 2. Download and open the project

Download JavaTravelLab.zip from Blackboard. Extract the ZIP first: on Windows, right-click it and choose Extract All. Keep the extracted folder somewhere you can write files, such as Documents. Do not open the source inside the ZIP.

In VS Code choose File > Open Folder and select JavaTravelLab, the folder that directly contains OpenMeteoDemo.java and lib. If prompted about workspace trust, trust this instructor-provided folder. Open OpenMeteoDemo.java in the editor.

```text
JavaTravelLab/
  OpenMeteoDemo.java
  Student-Handout.pdf
  Student-Handout.md
  .vscode/settings.json
  lib/
    gson-2.13.2.jar
    commonmark-0.24.0.jar
    commonmark-ext-gfm-tables-0.24.0.jar
```

The JARs are packaged Java libraries. Leave them in lib; do not unzip them. Gson handles JSON; CommonMark formats the reports. The included VS Code settings tell the Java extension where to find them.

## 3. Check Java in the integrated terminal

Choose Terminal > New Terminal. The terminal should start in JavaTravelLab. Enter these commands one at a time:

```text
java -version
javac -version
```

Both commands should print a version number. If either is not recognized, install a JDK and reopen VS Code. If the versions are older than 21, use the newer JDK for VS Code. Download option: https://adoptium.net/temurin/releases/

# Configure, compile, and run

Keep this page beside your VS Code terminal

## 4. Add your Gemini API key

Follow your instructor's key instructions. For your own account, obtain a Gemini key at https://aistudio.google.com/apikey. Account access and quota can vary.

Near the top of OpenMeteoDemo.java, replace the placeholder between the quotes, then save the file (Ctrl+S on Windows, Cmd+S on macOS):

```text
static final String API_KEY = "PASTE-YOUR-KEY-HERE";
```

Keep the quotation marks and semicolon. This version reads the key from the Java constant; a .env file will not configure it. Keep your key private. Before sharing or submitting source, restore the placeholder and save.

Leave MODEL at the instructor-provided value initially. If the model is unavailable for your account, ask the instructor which model name to use.

## 5. Run the program (easiest option)

In VS Code choose Terminal > New Terminal. From the extracted folder containing the source and lib, enter this one-step command. It compiles and runs on Windows, macOS, and Linux:

```text
java --class-path "lib/*" OpenMeteoDemo.java
```

Use the command exactly as shown: no backslash before *. Save your source changes before running it again. Use the integrated terminal so you can type input.

Alternative for studying compilation: on Windows / PowerShell, compile and run separately:

```text
javac -cp "lib/*" OpenMeteoDemo.java
java -cp ".;lib/*" OpenMeteoDemo
```

Successful compilation prints nothing and creates .class files. Recompile after edits when using this alternative.

macOS / Linux terminal: compile with the same javac command, then use a colon in the run classpath:

```text
java -cp ".:lib/*" OpenMeteoDemo
```

-cp means classpath: where Java looks for your compiled code and libraries. The dot means the current folder, and lib/* includes the JARs. Keep the classpath in quotes.

## 6. Try a first destination

```text
Location (city, state/province, country): Boston, Massachusetts, USA
Forecast days (1-16; Enter for 5): 3
```

Type your answers after the prompts, not as terminal commands. Include the country and region to avoid ambiguous names. Choose a numbered location if asked. Verify the resolved place; Gemini estimates coordinates. Press Enter at the day prompt to use five days.

A successful normal run prints paths to new .html and .docx reports in the project folder. Open HTML in a browser or DOCX in Word. Word is not needed to create reports. Forecasts begin today in the destination's timezone.

# Investigate and troubleshoot

Use evidence from the program to explain its behavior

## 7. Inspect the data before the AI summary

After compiling, use these diagnostic commands on Windows:

```text
java -cp ".;lib/*" OpenMeteoDemo --weather-only
java -cp ".;lib/*" OpenMeteoDemo --data-only
```

On macOS / Linux replace .;lib/* with .:lib/*. Both modes still use Gemini to resolve coordinates and therefore still need the key. --weather-only prints weather JSON. --data-only also prints venue data and status. These modes skip the final AI summary and do not create reports.

## 8. Trace the program and discuss

Flow: terminal input > Gemini coordinates > Open-Meteo weather + OpenStreetMap/Overpass venues > Gemini summary > HTML and Word reports.

Find main, readForecastDays, resolveLocation, fetchForecast, TravelData.fetch, buildGeminiPayload, and TravelData.report. Trace which method supplies the next method's input.

1. Enter 0, 17, and abc at the day prompt. What validation keeps the program running? Find the loop and exception handling responsible.

2. In weather JSON, explain how daily.time, temperature_2m_max, temperature_2m_min, and precipitation_probability_max align by index. Where do you find units?

3. Compare a report recommendation with its supplied venue record and source link. Which facts came from an API, and which sentences are AI interpretation?

4. Change INSTRUCTIONS to request a shorter answer, save, compile, and rerun. Explain why the words can change even when Java's overall flow stays the same.

Limits: AI coordinates can be wrong. Map coverage and opening hours may be incomplete or outdated. Nearby venues are a small sample, not review rankings. This app has no web-search tool and does not retrieve dated shows or ticket availability. Check claims against the input data.

## Quick fixes

**java / javac not recognized:** install a JDK, reopen VS Code, and check both version commands. **File not found:** open the extracted project folder; confirm the terminal is in that folder.

**Gson or CommonMark package missing:** confirm all three JARs are in lib and compile with -cp "lib/*". **Main class not found:** compile first, then use the correct operating-system classpath separator.

**Key placeholder or authentication error:** check API_KEY, save, and recompile. **Gemini 404:** confirm the model with your instructor. **429:** quota/rate limit; avoid repeated runs and check account limits. **Network error:** check internet access and campus restrictions.

**Venue data unavailable:** Overpass may be busy; the program can continue using weather. **Wrong city:** rerun with region and country. **Stop a running program:** press Ctrl+C in the terminal.

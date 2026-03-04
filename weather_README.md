# Weather Info Dashboard ⛅

A desktop weather app I built using Java and JavaFX. You type in any city name and it fetches the current temperature, humidity, and weather condition in real time — no paid API key needed.

---

## What it does

- Enter any city name and click **Get Weather**
- Displays current **temperature** (°C) and **humidity** (%)
- Shows a **weather icon** based on conditions (sunny, cloudy, rainy)
- **Background colour changes** depending on the weather
- Uses completely free, open-source weather APIs

---

## Demo

| Sunny | Cloudy | Rainy |
|-------|--------|-------|
| Yellow background + sun icon | Gray background + cloud icon | Blue background + rain icon |

---

## Tech Stack

| Tool | What I used it for |
|------|--------------------|
| Java | Main language |
| JavaFX | Desktop GUI (buttons, labels, layout) |
| Open-Meteo API | Free weather data (no API key needed) |
| Open-Meteo Geocoding API | Converting city name → coordinates |
| org.json | Parsing the JSON responses |

---

## How it works

1. User types a city name and clicks **Get Weather**
2. The app calls the **Open-Meteo Geocoding API** to get the city's latitude and longitude
3. Those coordinates are passed to the **Open-Meteo Forecast API** to fetch current weather
4. The weather code returned determines which icon and background colour to show
5. Temperature and humidity are displayed on screen

---

## How to run it

**Prerequisites:**
- Java JDK 11 or higher
- JavaFX SDK
- `json-20230227.jar` (included in repo)

**Steps:**

1. Clone the repo
```bash
git clone https://github.com/yourusername/weather-dashboard.git
cd weather-dashboard
```

2. Compile
```bash
javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls -cp json-20230227.jar Main.java
```

3. Run
```bash
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls -cp .:json-20230227.jar Main
```

> On Windows replace `:` with `;` in the classpath

---

## Weather conditions

| Code | Condition | Background |
|------|-----------|------------|
| 0 | Clear sky | Light yellow |
| 1–49 | Partly cloudy | Light gray |
| 50+ | Rain / storms | Light blue |

---

## Things I learned

- How to make HTTP requests in Java using `HttpURLConnection`
- How to parse JSON responses using `org.json`
- How JavaFX handles UI layout with `VBox` and event listeners
- How to chain two API calls together (geocoding → weather)
- That you don't always need a paid API key to build real projects

---

## Possible improvements

- Add a 7-day forecast view
- Show wind speed and feels-like temperature
- Add a search history dropdown
- Support for dark mode
- Show the city name and country in the results

---

## Files to upload to GitHub

```
weather-dashboard/
├── Main.java
├── json-20230227.jar
└── README.md
```

> Skip `.gitignore`, `.iml`, `.xml` and `.class` files — those are IDE-generated and not needed.

---

*Built as a learning project to practice Java, APIs, and desktop UI development.*

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Main extends Application {

    private Label tempLabel;
    private Label humidityLabel;
    private ImageView weatherIcon;
    private VBox root;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Weather Info Dashboard");

        Label cityLabel = new Label("Enter City:");
        TextField cityField = new TextField();
        Button fetchButton = new Button("Get Weather");

        tempLabel = new Label("Temperature: ");
        humidityLabel = new Label("Humidity: ");
        weatherIcon = new ImageView();
        weatherIcon.setFitWidth(100);
        weatherIcon.setFitHeight(100);

        root = new VBox(10, cityLabel, cityField, fetchButton, tempLabel, humidityLabel, weatherIcon);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        fetchButton.setOnAction(e -> {
            String city = cityField.getText().trim();
            if (!city.isEmpty()) {
                fetchWeather(city);
            }
        });

        Scene scene = new Scene(root, 400, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void fetchWeather(String city) {
        try {

            String geoUrl = "https://geocoding-api.open-meteo.com/v1/search?name=" + city;
            String geoResponse = readUrl(geoUrl);
            JSONObject geoJson = new JSONObject(geoResponse);
            JSONObject location = geoJson.getJSONArray("results").getJSONObject(0);

            double lat = location.getDouble("latitude");
            double lon = location.getDouble("longitude");


            String apiUrl = "https://api.open-meteo.com/v1/forecast?latitude=" + lat +
                    "&longitude=" + lon +
                    "&current=temperature_2m,relative_humidity_2m,weather_code";

            String response = readUrl(apiUrl);
            JSONObject json = new JSONObject(response).getJSONObject("current");

            double temperature = json.getDouble("temperature_2m");
            double humidity = json.getDouble("relative_humidity_2m");
            int code = json.getInt("weather_code");

            tempLabel.setText(String.format("Temperature: %.1f °C", temperature));
            humidityLabel.setText(String.format("Humidity: %.0f%%", humidity));
            updateBackground(code);

        } catch (Exception ex) {
            tempLabel.setText("Error fetching data");
            humidityLabel.setText("");
            ex.printStackTrace();
        }
    }

    private void updateBackground(int code) {
        Color color;
        String iconUrl;

        if (code == 0) {
            color = Color.LIGHTYELLOW;
            iconUrl = "https://cdn-icons-png.flaticon.com/512/869/869869.png";//vot
        } else if (code < 50) {
            color = Color.LIGHTGRAY;
            iconUrl = "https://cdn-icons-png.flaticon.com/512/1163/1163624.png";//damat
        } else {
            color = Color.LIGHTBLUE;
            iconUrl = "https://cdn-icons-png.flaticon.com/512/4151/4151022.png";//pavsalo
        }

        root.setStyle("-fx-background-color: " + toRgbString(color) + ";");
        weatherIcon.setImage(new Image(iconUrl));
    }

    private String toRgbString(Color c) {
        return String.format("rgb(%d, %d, %d)",
                (int) (c.getRed() * 255),
                (int) (c.getGreen() * 255),
                (int) (c.getBlue() * 255));
    }

    private String readUrl(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) sb.append(line);
        br.close();
        return sb.toString();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


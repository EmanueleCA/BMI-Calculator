import javafx.application.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.*;

public class BMICalculator extends Application {
	
	@Override
	public void start(Stage stage){
		Label weightLabel = new Label("Weight");
		Label heightLabel = new Label("Height");

		TextField fieldWeight = new TextField();
		fieldWeight.setPromptText("Weight in Kg");

		TextField fieldHeight = new TextField();
		fieldHeight.setPromptText("Height in meters");

		Label result = new Label();
		Button calculate = new Button("Calculate BMI");

		calculate.setOnAction(e -> {
			try{
				double weightValue = Double.parseDouble(fieldWeight.getText().replace("," , "."));
    			double heightValue = Double.parseDouble(fieldHeight.getText().replace("," , "."));

    			double bmi = weightValue / (heightValue * heightValue);

    			result.setText(String.format("Your BMI is: %.2f", bmi));
			} catch (NumberFormatException ex) {
				result.setText("Enter valid numbers for weight and height.");
			}
		});

		VBox layout = new VBox(10, weightLabel, fieldWeight, heightLabel, fieldHeight, calculate, result);

		layout.setPadding(new Insets(10));
		layout.setAlignment(Pos.CENTER);

		Scene scene = new Scene(layout, 300, 250);
		stage.setTitle("BMI Calculator");
		stage.setScene(scene);
		stage.show();
	}

	public static void main(String[] args){
		launch(args);
	}
}
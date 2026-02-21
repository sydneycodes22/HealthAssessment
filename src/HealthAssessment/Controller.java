package HealthAssessment;

import java.io.File;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import java.io.File;
import jakarta.xml.bind.JAXBException;

public class Controller {
    @FXML
    private TextField bloodPressureField;
    @FXML
    private TextField bmiField;
    @FXML
    private TextField cholesterolField;
    @FXML
    private TextField ldlField;
    @FXML
    private TextField hdlField;
    @FXML
    private TextField glucoseField;
    @FXML
    private TextField tryglyceridesField;
    @FXML
    private Label bloodPressureStatusLabel;
    @FXML
    private Label bmiStatusLabel;
    @FXML
    private Label cholesterolStatusLabel;
    @FXML
    private Label ldlStatusLabel;
    @FXML
    private Label hdlStatusLabel;
    @FXML
    private Label glucoseStatusLabel;
    @FXML
    private Label tryglyceridesStatusLabel;
    @FXML
    private TextField filePathField;

    HealthAssessment healthAssessment = new HealthAssessment();

    public void initialize() {}

    @FXML
    public void handleCalculateWellness() {
        try {

            double bloodPressure = Double.parseDouble(bloodPressureField.getText());
            double bmi = Double.parseDouble(bmiField.getText());
            double cholesterol = Double.parseDouble(cholesterolField.getText());
            double ldl = Double.parseDouble(ldlField.getText());
            double hdl = Double.parseDouble(hdlField.getText());
            double glucose = Double.parseDouble(glucoseField.getText());
            double tryglycerides = Double.parseDouble(tryglyceridesField.getText());

            String bloodPressureStatus = healthAssessment.classifyBloodPressure(bloodPressure);
            String bmiStatus = healthAssessment.classifyBMI(bmi);
            String cholesterolStatus = healthAssessment.classifyCholesterol(cholesterol);
            String ldlStatus = healthAssessment.classifyLDL(ldl);
            String hdlStatus = healthAssessment.classifyHDL(hdl);
            String glucoseStatus = healthAssessment.classifyGlucose(glucose);
            String tryglyceridesStatus = healthAssessment.classifyTriglycerides(tryglycerides);

            bloodPressureStatusLabel.setText(bloodPressureStatus);
            bmiStatusLabel.setText(bmiStatus);
            cholesterolStatusLabel.setText(cholesterolStatus);
            ldlStatusLabel.setText(ldlStatus);
            hdlStatusLabel.setText(hdlStatus);
            glucoseStatusLabel.setText(glucoseStatus);
            tryglyceridesStatusLabel.setText(tryglyceridesStatus);

            handleAlert();

        } catch (NumberFormatException e) {
            showAlert("Please enter valid numeric values for all fields.");
        }
    }

    @FXML
private void handleFileSave() {
    try {
        String path = requiredPath();

        // Ensure statuses are current
        handleCalculateWellness();

        PatientReport report = new PatientReport();

        report.setBloodPressure(Double.parseDouble(bloodPressureField.getText().trim()));
        report.setBloodPressureStatus(bloodPressureStatusLabel.getText());

        report.setBmi(Double.parseDouble(bmiField.getText().trim()));
        report.setBmiStatus(bmiStatusLabel.getText());

        report.setCholesterol(Double.parseDouble(cholesterolField.getText().trim()));
        report.setCholesterolStatus(cholesterolStatusLabel.getText());

        report.setLdl(Double.parseDouble(ldlField.getText().trim()));
        report.setLdlStatus(ldlStatusLabel.getText());

        report.setHdl(Double.parseDouble(hdlField.getText().trim()));
        report.setHdlStatus(hdlStatusLabel.getText());

        report.setGlucose(Double.parseDouble(glucoseField.getText().trim()));
        report.setGlucoseStatus(glucoseStatusLabel.getText());

        report.setTriglycerides(Double.parseDouble(tryglyceridesField.getText().trim()));
        report.setTriglyceridesStatus(tryglyceridesStatusLabel.getText());

        JaxbUtil.save(report, new File(path));
        showAlert("Saved report to:\n" + path);

    } catch (JAXBException ex) {
        showAlert("XML Save Error:\n" + ex.getMessage());
    } catch (Exception ex) {
        showAlert("Save failed:\n" + ex.getMessage());
    }
}

    @FXML
    private void handleFileLoad() {
        try {
            String path = requiredPath();

            PatientReport report = JaxbUtil.load(new File(path));

            bloodPressureField.setText(String.valueOf(report.getBloodPressure()));
            bloodPressureStatusLabel.setText(report.getBloodPressureStatus());
            
            bmiField.setText(String.valueOf(report.getBmi()));
            bmiStatusLabel.setText(report.getBmiStatus());
            
            cholesterolField.setText(String.valueOf(report.getCholesterol()));
            cholesterolStatusLabel.setText(report.getCholesterolStatus());
            
            glucoseField.setText(String.valueOf(report.getGlucose()));
            glucoseStatusLabel.setText(report.getGlucoseStatus());
            
            tryglyceridesField.setText(String.valueOf(report.getTriglycerides()));
            tryglyceridesStatusLabel.setText(report.getTriglyceridesStatus());

            handleCalculateWellness();

            showAlert("Loaded report from:\n" + path);

        } catch (JAXBException ex) {
            showAlert("XML Load Error:\n" + ex.getMessage());
        } catch (Exception ex) {
            showAlert("Load failed:\n" + ex.getMessage());
        }
    }

    private String requiredPath() {
        String path = filePathField.getText();
        if (path == null || path.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter a file path in the File Path box \n(example: C:\\temp\\report.xml).");
        }
        return path.trim();
    }

    public void handleAlert() {
        StringBuilder warnings = new StringBuilder();

        if (healthAssessment.getBloodPressureAlert()) {
            warnings.append("- Blood Pressure is in a concerning range.\n");
        }
        if (healthAssessment.getBmiAlert()) {
            warnings.append("- BMI is in a concerning range.\n");
        }
        if (healthAssessment.getGlucoseAlert()) {
            warnings.append("- Glucose is in a concerning range.\n");
        }
        if (healthAssessment.getTryglyceridesAlert()) {
            warnings.append("- Triglycerides are in a concerning range.\n");
        }
        if (healthAssessment.getCholesterolAlert()) {
            warnings.append("- Cholesterol is in a concerning range.\n");
        }
        if (healthAssessment.getldlAlert()) {
            warnings.append("- LDL is in a concerning range.\n");
        }
        if (healthAssessment.gethdlAlert()) {
            warnings.append("- HDL is in a concerning range.\n");
        }

        if (warnings.length() > 0) {
            showAlert("Warning:\n" + warnings + "\nPlease consult a healthcare professional.");
        } else {
            showAlert("All health indicators are within normal ranges. Keep up the good work!");
        }
    }

    @FXML
    private void handleReset() {
        bloodPressureField.clear();
        bmiField.clear();
        cholesterolField.clear();
        glucoseField.clear();
        tryglyceridesField.clear();
        filePathField.clear();

        bloodPressureStatusLabel.setText("...");
        bmiStatusLabel.setText("...");
        cholesterolStatusLabel.setText("...");
        glucoseStatusLabel.setText("...");
        tryglyceridesStatusLabel.setText("...");
    }

    @FXML
    private void handleExit() {
        System.exit(0);
    }

    private void showAlert(String message) {
        // Show an alert with the given message
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Individual Health Assessment Program");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


}

package HealthAssessment;

public class HealthAssessment {
    public boolean bloodPressureAlert = false;
    public boolean bmiAlert = false;
    public boolean cholesterolAlert = false;
    public boolean glucoseAlert = false;
    public boolean tryglyceridesAlert = false;
    public boolean ldlAlert = false;
    public boolean hdlAlert = false;

    public String classifyBloodPressure(double bloodPressure) {
        if (bloodPressure < 50) {
            bloodPressureAlert = true;
            return "Deadly Low";
        } else if (bloodPressure < 90) {
            return "Low";
        } else if (bloodPressure < 140) {
            return "Normal";
        } else if (bloodPressure < 160) {
            return "Mild";
        } else  if (bloodPressure < 180) {
            return "Moderate";
        } else if (bloodPressure < 210) {
            return "Severe";
        } else {
            bloodPressureAlert = true;
            return "Very Severe";
        }
    }

    public String classifyBMI(double bmi) {
        if (bmi < 18.5) {
            bmiAlert = true;
            return "Underweight";
        } else if (bmi < 24.9) {
            return "Normal";
        } else if (bmi < 29.9) {
            return "Overweight";
        }else {
            bmiAlert = true;
            return "Obese";
        }
    }

    public String classifyCholesterol(double cholesterol) {
        if (cholesterol < 200) {
            return "Excellent";
        } else if (cholesterol < 240) {
            return "Borderline High";
        } else {
            cholesterolAlert = true;
            return "High";
        }
    }

    public String classifyLDL(double ldl) {
        if (ldl < 100) {
            return "Optimal";
        } else if (ldl < 160) {
            return "Borderline High";
        } else if (ldl < 190) {
            return "High";
        } else {
            ldlAlert = true;
            return "Very High";
        }
    }

    public String classifyHDL(double hdl) {
        if (hdl < 40) {
            hdlAlert = true;
            return "Low";
        } else if (hdl < 60) {
            return "Normal";
        } else {
            hdlAlert = true;
            return "High";
        }
    }

    public String classifyGlucose(double glucose) {
        if (glucose < 80) {
            glucoseAlert = true;
            return "Hypoglycemia";
        } else if (glucose < 120) {
            return "Excellent";
        } else if (glucose < 180) {
            return "Good";
        } else if (glucose < 240) {
            return "Marginal";
        } else if (glucose < 310) {
            return "Poor";
        } else {
            glucoseAlert = true;
            return "Out of Control";
        }
    }

    public String classifyTriglycerides(double tryglycerides) {
        if (tryglycerides < 250) {
            return "Optimal";
        } else {
            tryglyceridesAlert = true;
            return "High";
        }
    }

    public boolean getBloodPressureAlert() {
        return bloodPressureAlert;
    }

    public boolean getBmiAlert() {
        return bmiAlert;
    }

    public boolean getCholesterolAlert() {
        return cholesterolAlert;
    }

    public boolean getGlucoseAlert() {
        return glucoseAlert;
    }

    public boolean getTryglyceridesAlert() {
        return tryglyceridesAlert;
    }

    public boolean getldlAlert() {
        return ldlAlert;
    }

    public boolean gethdlAlert() {
        return hdlAlert;
    }
}


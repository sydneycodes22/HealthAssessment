package HealthAssessment;

import jakarta.xml.bind.annotation.*;

@XmlRootElement(name = "patientReport")
@XmlAccessorType(XmlAccessType.FIELD)
public class PatientReport {

    // Inputs
    private double bloodPressure;
    private double bmi;
    private double cholesterol;
    private double ldl;
    private double hdl;
    private double glucose;
    private double triglycerides;

    private String bloodPressureStatus;
    private String bmiStatus;
    private String cholesterolStatus;
    private String ldlStatus;
    private String hdlStatus;
    private String glucoseStatus;
    private String triglyceridesStatus;

    public PatientReport() {}

    public double getBloodPressure() { return bloodPressure; }
    public void setBloodPressure(double bloodPressure) { this.bloodPressure = bloodPressure; }

    public double getBmi() { return bmi; }
    public void setBmi(double bmi) { this.bmi = bmi; }

    public double getCholesterol() { return cholesterol; }
    public void setCholesterol(double cholesterol) { this.cholesterol = cholesterol; }

    public double getLdl() { return ldl; }
    public void setLdl(double ldl) { this.ldl = ldl; }

    public double getHdl() { return hdl; }
    public void setHdl(double hdl) { this.hdl = hdl; }

    public double getGlucose() { return glucose; }
    public void setGlucose(double glucose) { this.glucose = glucose; }

    public double getTriglycerides() { return triglycerides; }
    public void setTriglycerides(double triglycerides) { this.triglycerides = triglycerides; }

    public String getBloodPressureStatus() { return bloodPressureStatus; }
    public void setBloodPressureStatus(String bloodPressureStatus) { this.bloodPressureStatus = bloodPressureStatus; }

    public String getBmiStatus() { return bmiStatus; }
    public void setBmiStatus(String bmiStatus) { this.bmiStatus = bmiStatus; }

    public String getCholesterolStatus() { return cholesterolStatus; }
    public void setCholesterolStatus(String cholesterolStatus) { this.cholesterolStatus = cholesterolStatus; }

    public String getLdlStatus() { return ldlStatus; }
    public void setLdlStatus(String ldlStatus) { this.ldlStatus = ldlStatus; }

    public String getHdlStatus() { return hdlStatus; }
    public void setHdlStatus(String hdlStatus) { this.hdlStatus = hdlStatus; }

    public String getGlucoseStatus() { return glucoseStatus; }
    public void setGlucoseStatus(String glucoseStatus) { this.glucoseStatus = glucoseStatus; }

    public String getTriglyceridesStatus() { return triglyceridesStatus; }
    public void setTriglyceridesStatus(String triglyceridesStatus) { this.triglyceridesStatus = triglyceridesStatus; }
}

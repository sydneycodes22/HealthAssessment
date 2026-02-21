package HealthAssessment;

import jakarta.xml.bind.*;
import java.io.File;

public class JaxbUtil {

    private static JAXBContext CTX;

    static {
        try {
            CTX = JAXBContext.newInstance(PatientReport.class);
        } catch (JAXBException e) {
            throw new RuntimeException("Failed to initialize JAXBContext", e);
        }
    }

    public static void save(PatientReport report, File file) throws JAXBException {
        Marshaller marsh = CTX.createMarshaller();
        marsh.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        marsh.marshal(report, file);
    }

    public static PatientReport load(File file) throws JAXBException {
        Unmarshaller unmarsh = CTX.createUnmarshaller();
        return (PatientReport) unmarsh.unmarshal(file);
    }
}
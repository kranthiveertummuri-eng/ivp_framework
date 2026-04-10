package domain.web.featuresimpl.caseintake.patient;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyAvailablePatientGenderIdentificationOptions implements Feature {

    private final List<String> expectedGenderIdentificationOptions;

    public VerifyAvailablePatientGenderIdentificationOptions(List<String> expectedGenderIdentificationOptions) {
        this.expectedGenderIdentificationOptions = expectedGenderIdentificationOptions;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewPatient()
                .verifyGenderIdentificationOptions(expectedGenderIdentificationOptions)
                .cancel();



    }
}

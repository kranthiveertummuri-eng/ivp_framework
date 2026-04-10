package domain.web.featuresimpl.caseintake.patient;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;


public class NavigateToPatientDetailsAndVerifyProductHistoryEncodingFeature implements Feature {
    private final String patientInitials;
    private final String productNameAsReported;
    private final Boolean shouldBeEncoded;

    public NavigateToPatientDetailsAndVerifyProductHistoryEncodingFeature(String patientInitials,
                                                                          String productNameAsReported, Boolean shouldBeEncoded) {
        this.patientInitials = patientInitials;
        this.productNameAsReported = productNameAsReported;
        this.shouldBeEncoded = shouldBeEncoded;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnPatientInGrid(patientInitials)
                .verifyThatPatientsProductHistoryIsEncoded(productNameAsReported, shouldBeEncoded);
    }
}

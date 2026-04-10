package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class EncodeStudyAndSaveFeature implements Feature {

    private final String studyProtocolId;
    private final String studyArmName;
    private final String studyProductName;

    public EncodeStudyAndSaveFeature(String studyProtocolId, String studyArmName, String studyProductName) {
        this.studyProtocolId = studyProtocolId;
        this.studyArmName = studyArmName;
        this.studyProductName = studyProductName;
    }
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .encodeStudyAndSave(studyProtocolId, studyArmName, studyProductName);
    }
}

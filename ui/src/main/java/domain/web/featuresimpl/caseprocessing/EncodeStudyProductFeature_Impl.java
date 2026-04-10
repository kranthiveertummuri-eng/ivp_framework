package domain.web.featuresimpl.caseprocessing;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
public class EncodeStudyProductFeature_Impl extends IntakeRecordBaseFeature implements Feature {
    public EncodeStudyProductFeature_Impl(String studyArmStage, String studyArmName) {
        this.protocolId = studyArmStage;
        this.studyArmName = studyArmName;
    }
    private final String protocolId;
    private final String studyArmName;
    @Override
    public void init() {
    }
    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewStudy()
                .clickStudyBrowser()
                .enterProtocolInBrowser(protocolId)
                .clickInactiveStudiesToggleOn()
                .clickSearchButton()
                .selectStudyProduct(protocolId,studyArmName)
                .clickStudyBrowserSelectionBtn()
                .addProduct()
                .clickSaveButton();
    }
}
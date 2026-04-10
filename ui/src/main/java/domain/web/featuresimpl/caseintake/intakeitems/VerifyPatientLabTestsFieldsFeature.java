package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.itemcomponents.IPatientLabTestComponent;
import domain.web.pageobjects.overlays.caseintake.IPatientLabTestOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.patient.IPatientLabTestFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientLabTestComponentModel;

import java.util.List;
import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyPatientLabTestsFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private final List<PatientLabTestComponentModel> labTestModels;
    private IPatientLabTestOverlay labTestOverlay;
    private final boolean isCloseSection;

    public VerifyPatientLabTestsFieldsFeature(InboxComponentModel model, List<PatientLabTestComponentModel> labTestModels, boolean isCloseSection) {
        this.model = model;
        this.labTestModels = labTestModels;
        this.isCloseSection = isCloseSection;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        IPatientLabTestComponent patientLabTestComponent = page.getPatientLabTestComponent();
        if (labTestModels.size() > 5) {
            labTestOverlay = patientLabTestComponent.clickViewAll();
        } else labTestOverlay = CaseIntakePageFactory.getPatientLabTestOverlay();
        labTestModels.forEach(model -> {
            IPatientLabTestFullView iPatientLabTestFullView = labTestOverlay.clickOnRecord(model.getResult(), model.getLabTestAsReported());
            if (Objects.nonNull(model.getLabTestAsReported()))
                iPatientLabTestFullView.verifyLabTestReported(model.getLabTestAsReported());
            if (Objects.nonNull(model.getResult()))
                iPatientLabTestFullView.verifyResult(model.getResult());
            if (Objects.nonNull(model.getLabTestUnit()))
                iPatientLabTestFullView.verifyLabTestUnit(model.getLabTestUnit());
            if (Objects.nonNull(model.getNormalRangeLow()))
                iPatientLabTestFullView.verifyNormalRangeLow(model.getNormalRangeLow());
                    if (Objects.nonNull(model.getNormalRangeHigh()))
                        iPatientLabTestFullView.verifyNormalRangeHigh(model.getNormalRangeHigh());
                    if (Objects.nonNull(model.getLabTestDate()))
                        iPatientLabTestFullView.verifyLabTestDate(model.getLabTestDate());
                    labTestOverlay.closeSection();
                }
        );
        closePatientLabTests(isCloseSection);
    }

    public void closePatientLabTests(boolean isCloseSection) {
        if (isCloseSection) {
            labTestOverlay.closePatientLabTests();
        }
    }
}

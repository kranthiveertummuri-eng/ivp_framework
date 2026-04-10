package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.itemcomponents.ICSParentComponent;
import domain.web.pageobjects.components.caseintake.itemcomponents.ICSPatientComponent;
import domain.web.pageobjects.components.caseintake.itemcomponents.ICSStudyComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyCsrFormEditableFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final boolean isEditable;
    private IIntakeItemRecordPage page;

    public VerifyCsrFormEditableFeature(InboxComponentModel model, boolean isEditable) {
        this.model = model;
        this.isEditable = isEditable;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        ICSStudyComponent studyComponent = page.getStudyComponent();
        ICSPatientComponent patientComponent = page.getPatientComponent();
        ICSParentComponent parentComponent = page.getParentComponent();

        page.getInitialFollowUpComponent().verifyEditBtnDisplayed(isEditable);

        if (isEditable && studyComponent.isStudyRecordExist()) {
            studyComponent.verifyNewButtonDisplayed(false);
        } else {
            studyComponent.verifyNewButtonDisplayed(isEditable);
        }
        studyComponent.verifyEditBtnDisplayed(isEditable)
                .verifyDeleteBtnDisplayed(isEditable);

        page.getLiteratureComponent()
                .verifyNewButtonDisplayed(isEditable)
                .verifyEditBtnDisplayed(isEditable)
                .verifyDeleteBtnDisplayed(isEditable);

        page.getReporterComponent()
                .verifyNewButtonDisplayed(isEditable)
                .verifyEditBtnDisplayed(isEditable)
                .verifyDeleteBtnDisplayed(isEditable);

        if (isEditable && patientComponent.isPatientRecordExist()) {
            patientComponent.verifyNewButtonDisplayed(false);
        } else {
            patientComponent.verifyNewButtonDisplayed(isEditable);
        }
        patientComponent.verifyEditBtnDisplayed(isEditable)
                .verifyDeleteBtnDisplayed(isEditable);

        if (isEditable && parentComponent.isParentRecordExist()) {
            parentComponent.verifyNewButtonDisplayed(false);
        } else {
            parentComponent.verifyNewButtonDisplayed(isEditable);
        }
        parentComponent.verifyEditBtnDisplayed(isEditable)
                .verifyDeleteBtnDisplayed(isEditable);

        page.getProductComponent()
                .verifyNewButtonDisplayed(isEditable)
                .verifyEditBtnDisplayed(isEditable)
                .verifyDeleteBtnDisplayed(isEditable);

        page.getCaseEventComponent()
                .verifyNewButtonDisplayed(isEditable)
                .verifyEditBtnDisplayed(isEditable)
                .verifyDeleteBtnDisplayed(isEditable);

        page.getCaseReferenceComponent()
                .verifyAddCaseLinkButtonDisplayed(isEditable)
                .verifyEditBtnDisplayed(isEditable)
                .verifyDeleteBtnDisplayed(isEditable);

        page.getAttachmentComponent()
                .verifyEditBtnDisplayed(isEditable);
    }
}

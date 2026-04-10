package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyInitialFollowUpPatientErrorFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final InitialFollowUpComponentModel initialFollowUpModel;
    private IIntakeItemRecordPage page;

    public VerifyInitialFollowUpPatientErrorFeature(InboxComponentModel model, InitialFollowUpComponentModel initialFollowUpModel) {
        this.model = model;
        this.initialFollowUpModel = initialFollowUpModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        page.getInitialFollowUpComponent().editRow()
                .fillManufacturerReceiptDate(initialFollowUpModel.getManufacturerReceiptDate())
                .verifyMRDPatientErrorDisplayed();
    }
}
package domain.web.featuresimpl.caseintake.intakeitems.pii;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyProductFieldsEnabled extends IntakeRecordBaseFeature implements Feature {

    private IIntakeItemRecordPage page;
    private InboxComponentModel model;

    public VerifyProductFieldsEnabled(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getProductComponent()
                .openProductOverlay()
                .verifyTextareaFieldsEnabled()
                .cancel();
    }
}
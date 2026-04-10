package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyIntakeACKStatusFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private String ackStatus;

    public VerifyIntakeACKStatusFeature(InboxComponentModel model, String ackStatus) {
        this.model = model;
        this.ackStatus = ackStatus;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader().refreshActiveTab();
        page.recordPageHeader().verifyIntakeACKStatus(ackStatus).verifyACKImage(ackStatus);
    }
}
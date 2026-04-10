package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class CloseSection extends IntakeRecordBaseFeature implements Feature {
    private IIntakeItemRecordPage page;
    private final InboxComponentModel model;
    public CloseSection(InboxComponentModel model) {
        this.model = model;
    }
    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader().closeSection();
    }
}

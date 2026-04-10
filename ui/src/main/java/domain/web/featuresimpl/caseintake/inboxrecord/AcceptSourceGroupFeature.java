package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import utils.TestContext;

import static utils.JavaScriptFunction.waitForHTML;


public class AcceptSourceGroupFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SourceGroup group;
    private IInboxItemRecordPage page;

    public AcceptSourceGroupFeature(InboxComponentModel model, SourceGroup group) {
        this.model = model;
        this.group = group;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        if(page.getSourceGroupsComponent().isSourceGroupAccepted(group)){
            saveIntakeId();
            return;
        }
        waitForHTML();
        page.getSourceGroupsComponent()
                .expandSourceGroup(group)
                .verifyIsGroupExpanded()
                .accept(group);
        page.getSourceGroupsComponent()
                .verifyGroupColorGreen(group);
        saveIntakeId();
    }

    private void saveIntakeId() {
        String intakeId = APIPageFactory.getIntakeQuery().getIntakeIdByInboxId(model.getId());
        TestContext.setIntakeId(intakeId);
    }
}

package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import org.assertj.core.api.Assertions;

public class AddNewSourceGroupFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;

    public AddNewSourceGroupFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        int initialGroupNumber = page.getSourceGroupsComponent()
                .getSourceGroupNumber();
        page.getSourceGroupsComponent()
                .addNewGroup();
        int groupNumberAfterAddingNewGroup = page.getSourceGroupsComponent()
                .getSourceGroupNumber();
        Assertions.assertThat(groupNumberAfterAddingNewGroup).isEqualTo(initialGroupNumber + 1);
    }
}

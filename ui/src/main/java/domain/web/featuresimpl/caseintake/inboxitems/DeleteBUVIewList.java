package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

import java.util.List;

public class DeleteBUVIewList extends InboxItemBaseFeature implements Feature {
    private IInboxItemsPage page;

    @Override
    public void init() {
        page = openInboxItemsPage(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        List<String> bu = page.pageHeader().getBuCategory();
        bu.forEach(b -> page.pageHeader()
                .openCategory(b)
                .pageHeader()
                .deleteCategory()
                .delete());
    }
}

package domain.web.featuresimpl.caseintake.inboxitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class CreateWorklistFeature extends InboxItemBaseFeature implements Feature {


    private final String worklistName;

    public CreateWorklistFeature(String worklistName) {
        this.worklistName = worklistName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedPageHeader()
                .createCategory()
                .create(worklistName);
    }
}

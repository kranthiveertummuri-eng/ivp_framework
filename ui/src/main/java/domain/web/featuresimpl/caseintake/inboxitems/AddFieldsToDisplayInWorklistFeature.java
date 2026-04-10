package domain.web.featuresimpl.caseintake.inboxitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class AddFieldsToDisplayInWorklistFeature extends InboxItemBaseFeature implements Feature {

    private List<String> fieldsToAddToDisplay;

    public AddFieldsToDisplayInWorklistFeature(List<String> fieldsToAddToDisplay) {
        this.fieldsToAddToDisplay = fieldsToAddToDisplay;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedPageHeader()
                .openSelectedFieldsOverlay()
                .addFieldsToDisplay(fieldsToAddToDisplay)
                .save();
    }
}

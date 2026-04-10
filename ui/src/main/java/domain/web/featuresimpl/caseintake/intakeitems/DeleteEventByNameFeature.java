package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public class DeleteEventByNameFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private boolean isDelete;
    private String eventName;

    public DeleteEventByNameFeature(InboxComponentModel model, boolean isDelete, String eventNameToDelete) {
        this.model = model;
        this.isDelete = isDelete;
        this.eventName = eventNameToDelete;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {



        UnifiedPageFactory.getCaseDetailsPage()
                .clickEventDeleteIcon(eventName)
                .clickContinue();

        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridTextNotPresent(UIStrings.EVENT_AS_REPORTED,eventName,RelatedList.EVENTS.getText());

    }
}
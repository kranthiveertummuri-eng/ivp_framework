package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

public class CaseMergeFeature extends CaseItemRecordBasePage implements Feature {
    private IIntakeItemRecordPage page = UnifiedPageFactory.getWrappedIntakeItemRecord();
    private InboxComponentModel model;
    public CaseMergeFeature(InboxComponentModel model) {
        this.model = model;
    }
    public CaseMergeFeature() {
    }
    @Override
    public void init() {
        if(Objects.nonNull(model)) {
            page = openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
        }
    }

    @Override
    public void execute() {
        page.getCaseCompareComponent()
                .clickOnFollowUpReceivedNotification()
                .openCaseComparison()
                .expandAllSections()
                .selectRelationship("Proceed to merge")
                .clickOnSaveButton()
                .selectJustification("Incoming file contains followup information to existing case selected")
                .clickOkButton()
                .clickOnCreateFollowUp()
                .clickOnFollowUpPopUpOk();

    }
}

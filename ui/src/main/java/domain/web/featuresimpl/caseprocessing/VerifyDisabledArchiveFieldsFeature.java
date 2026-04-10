package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import helpers.SOQLHelpers;
import data.models.caseintake.InboxComponentModel;

import static org.testng.Assert.*;

public class VerifyDisabledArchiveFieldsFeature extends CaseItemRecordBasePage implements Feature {

    private IIntakeItemRecordPage page;
    private InboxComponentModel model;
    private boolean isArchived;

    public VerifyDisabledArchiveFieldsFeature(InboxComponentModel model, boolean isArchived) {
        this.model = model;
        this.isArchived = isArchived;
    }

    @Override
    public void init() {
        page = openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
    }

    @Override
    public void execute() {
        page.getCaseOverviewComponent()
                .edit()
                .verifyDisabledArchiveFields();
        if (isArchived) {
            assertTrue(SOQLHelpers.getArchiveJustificationOtherCP(model.getId()).length() > 0,
                    "Archived justification Other field is blank!");
            assertTrue(SOQLHelpers.getArchiveJustificationCP(model.getId()).length() > 0,
                    "Archived justification field is blank!");
            assertTrue(SOQLHelpers.getArchivedDateCP(model.getId()).length() > 0,
                    "Archived justification date is  blank!");
        } else {
            assertEquals(SOQLHelpers.getArchiveJustificationOtherCP(model.getId()), null,
                    "Archived justification Other field is not blank!");
            assertEquals(SOQLHelpers.getArchiveJustificationCP(model.getId()), null,
                    "Archived justification field is not blank!");
            assertEquals(SOQLHelpers.getArchivedDateCP(model.getId()), null,
                    "Archived justification date is not blank!");
            assertFalse(SOQLHelpers.isCaseArchived(model.getId()),
                    "Case is archived!");

            page.recordPageHeader().verifyArchiveMultifunctionalCPBtn();
        }


    }
}
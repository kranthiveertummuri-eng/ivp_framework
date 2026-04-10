package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseprocessing.ArchiveCPJustification;
import data.picklists.ArchiveJustificationSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.overlays.caseprocessing.IArchiveCPWorklistOverlay;
import domain.web.pageobjects.pages.caseprocessing.caseitems.CaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import helpers.SOQLHelpers;
import data.models.caseintake.InboxComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;

import static data.enums.caseprocessing.ArchiveCPJustification.CASE_COMPLETE;
import static utils.JavaScriptFunction.waitForHTML;

public class VerifyArchiveErrorWorklistFeature extends CaseItemRecordBasePage implements Feature {

    private ICaseItemsPage page = new CaseItemsPage();
    private InboxComponentModel model;

    public VerifyArchiveErrorWorklistFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.ALL_CASES);
    }

    @Override
    public void execute() {
        TableFeature tableFeature = new TableFeature(model);
        tableFeature.searchRecord(model.getCaseItem());
        tableFeature.isItemPresent();
        tableFeature.selectRow();
        IArchiveCPWorklistOverlay archiveWorklistOverlay = page.pageHeader()
                .clickArchiveBtn();
        waitForHTML();

        if (SOQLHelpers.getArchiveJustificationCP(model.getId()).equals(ArchiveJustificationSnowflake.OTHER.getLabelLocalized())) {
            archiveWorklistOverlay.selectJustification(CASE_COMPLETE)
                    .save()
                    .verifyArchiveError("Archive Justification Other should be provided only if 'Other' justification is selected\n");
        } else {
            archiveWorklistOverlay.selectJustification(CASE_COMPLETE)
                    .typeJustification(RandomString.make(5))
                    .save()
                    .verifyArchiveError("");
        }
        archiveWorklistOverlay.selectJustification(ArchiveCPJustification.OTHER)
                .typeJustification("")
                .save()
                .verifyArchiveError("Archive Justification Other should be provided\n");

        archiveWorklistOverlay.selectJustification(ArchiveCPJustification.NONE)
                .save()
                .verifyArchiveError("Archive Justification has to be provided")
                .cancel();
    }
}
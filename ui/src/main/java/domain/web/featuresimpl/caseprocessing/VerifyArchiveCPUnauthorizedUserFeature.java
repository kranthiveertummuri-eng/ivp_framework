package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.overlays.caseprocessing.IArchiveCPWorklistOverlay;
import domain.web.pageobjects.pages.caseprocessing.caseitems.CaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;

import static data.enums.caseprocessing.ArchiveCPJustification.CASE_COMPLETE;
import static data.enums.caseprocessing.ArchiveCPJustification.OTHER;
import static utils.JavaScriptFunction.waitForHTML;

public class VerifyArchiveCPUnauthorizedUserFeature extends CaseItemRecordBasePage implements Feature {

    private final ICaseItemsPage page = new CaseItemsPage();
    private final InboxComponentModel model;

    public VerifyArchiveCPUnauthorizedUserFeature(InboxComponentModel model) {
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

        archiveWorklistOverlay.selectJustification(CASE_COMPLETE)
                .save()
                .verifyArchiveError(String.format("Case #%s cannot be archived due to open milestones/tasks.", model.getCaseNumber()))
                .selectJustification(OTHER)
                .typeJustification(RandomString.make(5))
                .save()
                .verifyArchiveError(String.format("Case #%s cannot be archived due to open milestones/tasks.", model.getCaseNumber()))
                .cancel();
    }
}
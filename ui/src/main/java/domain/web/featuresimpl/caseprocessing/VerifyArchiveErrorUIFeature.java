package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseprocessing.ArchiveCPJustification;
import data.picklists.ArchiveJustificationSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import helpers.SOQLHelpers;
import data.models.caseintake.InboxComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;

import static data.enums.caseprocessing.ArchiveCPJustification.CASE_COMPLETE;
import static utils.JavaScriptFunction.waitForHTML;

public class VerifyArchiveErrorUIFeature extends CaseItemRecordBasePage implements Feature {

    private IIntakeItemRecordPage page;
    private InboxComponentModel model;
    private ICaseOverviewComponent caseOverview;

    public VerifyArchiveErrorUIFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
    }

    @Override
    public void execute() {
        caseOverview = page.getCaseOverviewComponent().edit();
        waitForHTML();
        if (SOQLHelpers.getArchiveJustificationCP(model.getId()).equals(ArchiveJustificationSnowflake.OTHER.getLabelLocalized())) {
            caseOverview.selectCaseArchive(CASE_COMPLETE).save();
            caseOverview.verifyArchiveError();
        } else {
            caseOverview.fillCaseArchiveJustificationOther(RandomString.make(5)).save();
            caseOverview.verifyArchiveError();
        }
        caseOverview.selectCaseArchive(ArchiveCPJustification.OTHER)
                .fillCaseArchiveJustificationOther("").save();
        caseOverview.verifyArchiveError();
        caseOverview.selectCaseArchive(ArchiveCPJustification.NONE).save();
        caseOverview.verifyArchiveError().cancel();
    }
}
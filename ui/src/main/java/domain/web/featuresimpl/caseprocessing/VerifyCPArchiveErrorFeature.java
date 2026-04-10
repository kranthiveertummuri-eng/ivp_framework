package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;

import static data.enums.caseprocessing.ArchiveCPJustification.CASE_COMPLETE;
import static data.enums.caseprocessing.ArchiveCPJustification.OTHER;

public class VerifyCPArchiveErrorFeature extends CaseItemRecordBasePage implements Feature {

    private IIntakeItemRecordPage page;
    private InboxComponentModel model;

    public VerifyCPArchiveErrorFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
    }

    @Override
    public void execute() {
       page.recordPageHeader()
                .clickCPArchiveMultifunctionalBtn()
                .confirmArchiveBtn()
                .verifyPopupOpen()
                .save()
                .verifyNotificationAlert("Archive Justification has to be provided")
                .selectJustification(CASE_COMPLETE)
                .typeJustification(RandomString.make(5))
                .save()
                .verifyNotificationAlert("Archive Justification Other should be provided only if 'Other' justification is selected")
                .selectJustification(OTHER)
                .typeJustification("")
                .save()
                .verifyErrorMessage("Please fill 'Archive Justification Other' field for archiving the Case record.");
    }
}
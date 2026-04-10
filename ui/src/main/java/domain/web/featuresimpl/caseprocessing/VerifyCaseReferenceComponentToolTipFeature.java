package domain.web.featuresimpl.caseprocessing;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseReferenceTestOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyCaseReferenceComponentToolTipFeature extends CaseItemRecordBasePage implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private ICaseReferenceTestOverlay reference;


    public VerifyCaseReferenceComponentToolTipFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
    }

    @Override
    public void execute() {
        reference = page.getReferenceTestComponent().clickNewButton();
        reference.verifyPopUp(true);
        Selenide.sleep(10000);
        reference.verifyReferenceIDToolTip().verifyNotesToolTip();
        reference.cancel();
        waitForHTML();
        page.getReferenceTestComponent().clickEditButton();
        Selenide.sleep(10000);
        reference.verifyPopUp(true);
        reference.verifyReferenceIDToolTip().verifyNotesToolTip();
    }
}
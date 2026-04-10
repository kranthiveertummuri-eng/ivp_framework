package domain.web.featuresimpl.caseprocessing;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseprocessing.ICasePrintOverlay;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import helpers.SOQLHelpers;

import java.util.Objects;

public class GenerateCasePrintFeature extends CaseItemRecordBasePage implements Feature {

    private InboxComponentModel model;
    private boolean selectPII;
    private boolean selectUnblinded;
    private String caseNumber;

    public GenerateCasePrintFeature(InboxComponentModel model, boolean selectPII, boolean selectUnblinded) {
        this.model = model;
        this.caseNumber = model.getCaseNumber();
        this.selectPII = selectPII;
        this.selectUnblinded = selectUnblinded;
    }

    public GenerateCasePrintFeature(String caseNumber, boolean selectPII, boolean selectUnblinded) {
        this.caseNumber = caseNumber;
        this.selectPII = selectPII;
        this.selectUnblinded = selectUnblinded;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
        }
    }

    @Override
    public void execute() {
        ICasePrintOverlay casePrintOverlay = UnifiedPageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .clickCasePrintMultifunctionalBtn()
                .verifyPopupOpen(true);
        if (!selectPII) {
            casePrintOverlay.selectPIICheckbox();
        }
        if (!selectUnblinded) {
            casePrintOverlay.selectUnblindedCheckbox();
        }
        int reportIdBaseCount = SOQLHelpers.gePrintReportIdCount(caseNumber, false);

        casePrintOverlay.generate();
        verifyToasterTitle("Success");
        verifyToasterMessage(String.format("Print Job for Case - %s is Successfully Submitted", caseNumber));

        int count = 0;
        while ((SOQLHelpers.gePrintReportIdCount(caseNumber, false) <= reportIdBaseCount) & count < 10) {
            count++;
            Selenide.sleep(2000);
        }
    }
}
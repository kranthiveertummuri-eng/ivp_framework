package domain.web.featuresimpl.caseprocessing;

import data.constans.UIStrings;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.BulkPrintWarningOverlay;
import domain.web.pageobjects.overlays.caseprocessing.CasePrintOverlay;
import domain.web.pageobjects.overlays.caseprocessing.ICasePrintOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyBlindedTextForBatchInformationFields  implements Feature {

    @Override
    public void init() {

    }

    @Override
    public void execute() {


        UnifiedPageFactory.getProdDosageFullViewPage()
                .verifyExpDateInBatchInformationGrid(UIStrings.BLINDED, UIStrings.BLINDED)
                .clickOnBatchInformationInGrid(UIStrings.BLINDED)
                .verifyBatchLotNumber(UIStrings.BLINDED)
                .verifyExpirationDate(UIStrings.BLINDED);

    }
}
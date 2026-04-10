package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.BatchInformationTooltips;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM158416_Impl implements Feature {
    private final String incorrectFormatExpDate = "14-111-2024";

    private final String fullDate = "12-JAN-2024";
    private final String batchLotNumber = "ABC123";

    private final String batchLotNumberNF2 = "Unknown";
    private final String partialDateMonthYearInput = "##-JAN-2023";
    private final String partialDateMonthYearExpected = "JAN-2023";

    private final String batchLotNumberNF3 = "Asked But Unknown";
    private final String partialDateYearInput = "##-###-2023";
    private final String partialDateYearExpected = "2023";

    private final String batchLotNumber4 = "delete123";
    private final String fullDateFuture = "12-JAN-2030";
    private final int batchInfoRecordCountAfterDeletion = 2;

    public ELEM158416_Impl() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getProdDosageFullViewPage()
                .clickNewBatchInformation()
                .clickBatchInformationSaveButton();

        UnifiedPageFactory.getProdDosageFullViewPage()
                .clickNewBatchInformation()
                .verifyBatchLotNumberFieldIsVisible()
                .verifyExpirationDateFieldIsVisible()
                .verifyExpirationDateFieldMaxLength("11")
                .verifyBatchLotNumberFieldMaxLength("35")
                .enterExpDate(incorrectFormatExpDate)
                .verifyExpDateErrorMessage(UIStrings.YOUR_ENTRY_DOES_NOT_MATCH_THE_ALLOWED_FORMAT_DD_MMM_YYYY)
                .enterExpDate(fullDate)
                .enterBatchLotNumber(batchLotNumber)
                .clickBatchInformationSaveButton();

        UnifiedPageFactory.getProdDosageFullViewPage()
                .clickOnBatchInformationInGrid(batchLotNumber)
                .verifyBatchLotNumber(batchLotNumber)
                .verifyBatchLotNumberToolTipValue(BatchInformationTooltips.BATCH_LOT_NUMBER.getTootTip());

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();

        UnifiedPageFactory.getProdDosageFullViewPage()
                .verifyExpDateInBatchInformationGrid(batchLotNumber, fullDate)
                .clickBatchInformationEditIcon(batchLotNumber)
                .clickToggleButton()
                .selectBatchLotNumberNullFlavour(batchLotNumberNF2)
                .enterExpDate(partialDateMonthYearInput)
                .verifyBatchLotNumberNullFlavorFieldIsVisible()
                .clickBatchInformationSaveButton();
        UnifiedPageFactory.getProdDosageFullViewPage()
                .verifyExpDateInBatchInformationGrid(batchLotNumberNF2, partialDateMonthYearExpected)
                .clickNewBatchInformation()
                .clickToggleButton()
                .selectBatchLotNumberNullFlavour(batchLotNumberNF3)
                .enterExpDate(partialDateYearInput)
                .clickBatchInformationSaveButton();
        UnifiedPageFactory.getProdDosageFullViewPage()
                .verifyExpDateInBatchInformationGrid(batchLotNumberNF3, partialDateYearExpected)
                .clickOnBatchInformationInGrid(batchLotNumberNF3)
                .verifyBatchLotNumberNullFlavor(batchLotNumberNF3)
                .verifyExpirationDate(partialDateYearExpected)
                .clickOnEditButtonFullView()
                .enterExpDate(fullDateFuture)
                .clickToggleButton()
                .enterBatchLotNumber(batchLotNumber4)
                .clickBatchInformationSaveButton();
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
        UnifiedPageFactory.getProdDosageFullViewPage()
                .verifyExpDateInBatchInformationGrid(batchLotNumber4, fullDateFuture)
                .clickBatchInformationDeleteButton(batchLotNumber4)
                .clickContinue();
        UnifiedPageFactory.getProdDosageFullViewPage()
                .verifyBatchInfoRecordCount(batchInfoRecordCountAfterDeletion);

    }
}

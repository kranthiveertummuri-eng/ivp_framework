package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.BatchInformationTooltips;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM158372_Impl implements Feature {
    private final String incorrectFormatExpDate = "14-111-2024";

    private final String fullDate = "12-JAN-2024";
    private final String batchLotNumber = "ABC123";

    private final String batchLotNumber2 = "Unknown";
    private final String partialDateMonthYearInput = "##-JAN-2023";
    private final String partialDateMonthYearExpected = "JAN-2023";

    private final String batchLotNumber3 = "Asked But Unknown";
    private final String partialDateYearInput = "##-###-2023";
    private final String partialDateYearExpected = "2023";

    private final String batchLotNumber4 = "delete123";
    private final String fullDateFuture = "12-JAN-2030";
    private final int batchInfoRecordCountAfterDeletion = 1;

    public ELEM158372_Impl() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getProdDosageFullViewPage()
                .clickNewBatchInformation()
                .clickBatchInformationSaveButton();

    }
}

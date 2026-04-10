package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;

public class ELEM134781_Impl implements Feature {

    final String fullDate = "2024-01-30";
    final String expectedFullDate = "2024-01-30";
    final String partialDate_1 = "202401##";
    final String expectedPartialDate_1 = "2024-01";
    final String partialDate_2 = "2024####";
    final String expectedPartialDate_2 = "2024";
    final String errorDate = "2024-13-13";
    final String errorMessage = LocalizationUtils.translate(UIStrings.YOUR_ENTRY_DOES_NOT_MATCH_THE_ALLOWED_FORMAT_DD_MMM_YYYY);

    @Override
    public void init() {

    }

    @Override
    public void execute() {


        // Verifying error message and full date in Device product section
        UnifiedPageFactory.getCaseDetailsPage().clickNewProduct()
                .selectProductIndicator(LocalizationUtils.translate("Device"))
                .setProductNameAsReported("Test")
                .setExpirationDate(errorDate).verifyDATEErrorMessage(errorMessage).setExpirationDate("20240130")
                .setImplantationDate(errorDate).verifyDATEErrorMessage(errorMessage).setImplantationDate(fullDate)
                .setExplantationDate(errorDate).verifyDATEErrorMessage(errorMessage).setExplantationDate(fullDate)
                .selectDeviceAvailableForEvaluation(LocalizationUtils.translate(UIStrings.RETURNED_TO_MANUFACTURER))
                .setDateReturnedToManufacturingDate(errorDate).verifyDATEErrorMessage(errorMessage).setDateReturnedToManufacturingDate(fullDate)
                .setDeviceManufacturedDate(errorDate).verifyDATEErrorMessage(errorMessage).setDeviceManufacturedDate("20240130")
                .setDatereceivedbyManufacturer(errorDate).verifyDATEErrorMessage(errorMessage).setDatereceivedbyManufacturer(fullDate)
                .clickSave()

                .clickOnProductInGrid("Test")
                .verifyExpirationDate(expectedFullDate)
                .verifyImplantationDate(expectedFullDate)
                .verifyExplantationDate(expectedFullDate)
                .verifyDateReturnedToManufacturing(expectedFullDate)
                .verifyDeviceManufacturingDate(expectedFullDate)
                .verifyDateReceivedByManufacture(expectedFullDate);

        UnifiedPageFactory.getCaseProcessingComponents().closeAllCaseTabs();

        // Verifying partial date DAY in Device product section
        UnifiedPageFactory.getCaseDetailsPage().clickProductEditIcon("Test")
                .setExpirationDate(partialDate_1).clickSave().clickOnProductInGrid("Test")
                .verifyExpirationDate(expectedPartialDate_1);

        UnifiedPageFactory.getCaseProcessingComponents().closeAllCaseTabs();

        // Verifying partial date MONTH DAY in Device product section
        UnifiedPageFactory.getCaseDetailsPage().clickProductEditIcon("Test")
                .setExpirationDate(partialDate_2).clickSave().clickOnProductInGrid("Test")
                .verifyExpirationDate(expectedPartialDate_2);

        // Verifying error message and full date in Therapy Dates
        UnifiedPageFactory.getTherapyDateFullViewEditPage().clickOnNewButton()
                .setTherapyStartDate("20241313").verifyDATEErrorMessage(errorMessage).setTherapyStartDate("20240130")
                .setTherapyEndDate("20241313").verifyDATEErrorMessage(errorMessage).setTherapyEndDate("20240130")
                .clickSave();

        UnifiedPageFactory.getCaseProcessingComponents().clickGridLink(LocalizationUtils.translate(UIStrings.THERAPY_START_DATE),expectedFullDate);
        UnifiedPageFactory.getTherapyDateFullViewPage()
                .verifyStartDate(expectedFullDate)
                .verifyEndDate(expectedFullDate);
        UnifiedPageFactory.getCaseProcessingComponents().closeAllCaseTabs();

        UnifiedPageFactory.getCaseDetailsPage().clickOnProductInGrid("Test");
        CaseIntakePageFactory.getCasePreocessingItemScreen().expandSection(LocalizationUtils.translate("Therapy Dates"));
        UnifiedPageFactory.getCaseProcessingComponents().clickGridEditIcon(LocalizationUtils.translate(UIStrings.THERAPY_START_DATE),expectedFullDate);
        UnifiedPageFactory.getTherapyDateFullViewEditPage()
                .setTherapyStartDate(partialDate_1)
                .setTherapyEndDate(partialDate_2).clickSave();

        UnifiedPageFactory.getCaseProcessingComponents().clickGridLink(LocalizationUtils.translate(UIStrings.THERAPY_START_DATE),expectedPartialDate_1);
        UnifiedPageFactory.getTherapyDateFullViewPage()
                .verifyStartDate(expectedPartialDate_1)
                .verifyEndDate(expectedPartialDate_2);

    }
}

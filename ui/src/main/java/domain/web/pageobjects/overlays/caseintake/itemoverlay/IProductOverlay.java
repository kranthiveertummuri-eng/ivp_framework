package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import data.picklists.ProductIndicatorSnowflake;
import data.picklists.ProductTypeSnowflake;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface IProductOverlay {
    IProductOverlay verifyInputFieldsDisabled();

    IProductOverlay verifyInputFieldsEnabled();

    IProductOverlay verifyCheckBoxFieldsDisabled();

    IProductOverlay verifyCheckBoxFieldsEnabled();

    IProductOverlay verifyTextareaFieldsDisabled();

    IProductOverlay verifyTextareaFieldsEnabled();

    IIntakeItemRecordPage cancel();

    IProductOverlay selectProductIndicator(ProductIndicatorSnowflake value);

    IProductOverlay selectProductType(ProductTypeSnowflake value);

    IProductOverlay fillProductNameAsReported(String value);

    IProductOverlay verifyProductIndicator(ProductIndicatorSnowflake expectedValue);

    IProductOverlay verifyProductIdentifier(String expectedValue);

    IProductOverlay verifyProductType(ProductTypeSnowflake expectedValue);

    IProductOverlay verifyProductNameAsReported(String expectedValue);

    IProductOverlay verifyProductName(String expectedValue);

    IProductOverlay verifyGenericName(String expectedValue);

    IProductOverlay verifyProductWarningDisplayed(String warningText, boolean isDisplayed);

    IIntakeItemRecordPage save();

    IWhoDrugBrowserOverlay openWhoDrugBrowser();

    ICPDBrowserOverlay openCPDBrowser();

    IProductOverlay verifyWDBrowserCoded(boolean isCoded);

    IProductOverlay verifyCPDBrowserCoded(boolean isCoded);

    IProductOverlay verifyPopupOpened();

    IProductOverlay verifyWarningMessage(String field, String errorMessage, boolean isDisplayed);
    IProductOverlay fillResponsiblePhysician(String expectedValue);

    IProductOverlay verifyFirstDose(String firstDose);
}

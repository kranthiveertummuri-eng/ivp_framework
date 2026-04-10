package domain.web.page_objects_unified.overlays;

import domain.web.page_objects_unified.pages.IProductDeviceCodesFullViewEdit;

public interface IProductDeviceCodeOverlay {

    IProductDeviceCodeOverlay deviceCodingType(String codingType);

    IProductDeviceCodeOverlay codingValue();


    IProductDeviceCodeOverlay SelectVerbatimTermFieldValue(String verbatimTerm);

    IProductDeviceCodeOverlay setFDACode(String fdaCode);

    IProductDeviceCodeOverlay SelectNCltFieldValue(String nClt);

    IProductDeviceCodeOverlay SelectIMDRFFieldValue(String iMDRF);

    IProductDeviceCodeOverlay SelectCodeDefinitionFieldValue(String codeDefinition);

    IProductDeviceCodeOverlay SelectCodeTermFieldValue(String codeTerm);

    IProductDeviceCodeOverlay selectItemOne();

    IProductDeviceCodeOverlay clickResultPanelSelectBtn();

    IProductDeviceCodeOverlay clickSearchBtn();

    IProductDeviceCodeOverlay clickCancelBtn();

    IProductDeviceCodesFullViewEdit clickConfirmBtn();

    IProductDeviceCodeOverlay verifyCodingValue(String expectedCodingValue);

    IProductDeviceCodeOverlay clickSaveBtn();

    IProductDeviceCodeOverlay clickSaveBtnOnDCBBrowserPage();

    IProductDeviceCodeOverlay verifyDeviceEncodeSuccessMessage();

    IProductDeviceCodeOverlay verifyFieldIsPresent(String label, boolean shouldBeEnabled);

    IProductDeviceCodeOverlay verifyBrowserHeaderIsDisplayed(String label, boolean shouldBeDisplayed);
}

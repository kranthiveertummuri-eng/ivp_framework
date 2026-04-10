package domain.web.page_objects_unified.pages;


public interface IBatchInformationFullViewEdit {


    IBatchInformationFullViewEdit clickBatchInformationSaveButton();

    IBatchInformationFullViewEdit enterBatchLotNumber(String lotNumber);


    IBatchInformationFullViewEdit selectBatchLotNumber(String lotNumber);

    IBatchInformationFullViewEdit selectBatchLotNumberNullFlavour(String lotNumber);

    IBatchInformationFullViewEdit enterExpDate(String lotNumber);
    IBatchInformationFullViewEdit verifyBatchLotNumberFieldIsVisible();

    IBatchInformationFullViewEdit verifyBatchLotNumberFieldMaxLength(String value);

    IBatchInformationFullViewEdit verifyBatchLotNumberNullFlavorFieldIsVisible();

    IBatchInformationFullViewEdit verifyExpirationDateFieldIsVisible();

    IBatchInformationFullViewEdit verifyExpirationDateFieldMaxLength(String value);

    IBatchInformationFullViewEdit verifyExpDateErrorMessage(String expectedErrorMessage);

    IBatchInformationFullViewEdit clickToggleButton();
    IBatchInformationFullViewEdit verifyBatchLotNumberToolTipValue(String expValue);
}

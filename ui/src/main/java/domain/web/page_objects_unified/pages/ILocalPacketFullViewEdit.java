package domain.web.page_objects_unified.pages;


import data.dto.LocalPackageFieldsBooleanDto;

public interface ILocalPacketFullViewEdit {

    ILocalPacketFullViewEdit verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled);

    ILocalPacketFullViewEdit verifyFieldsAreEnabled(LocalPackageFieldsBooleanDto fieldsDto);

    ILocalPacketView clickCancelButton();
}

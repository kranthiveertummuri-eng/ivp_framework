package domain.web.page_objects_unified.pages;


import data.dto.LocalProductFieldsBooleanDto;

public interface ILocalPacketProdFullViewEdit {

    ILocalPacketProdFullViewEdit verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled);

    ILocalPacketProdFullViewEdit verifyIfFieldsAreEnabled(LocalProductFieldsBooleanDto fieldsDto);

    ILocalPacketView clickCancelButton();

    ILocalPacketProdFullViewEdit verifyIfFieldIsEnabledNew(String fieldLabel, boolean shouldBeEnabled);
}

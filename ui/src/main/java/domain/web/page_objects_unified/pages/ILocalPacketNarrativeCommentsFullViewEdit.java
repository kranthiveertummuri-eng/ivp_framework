package domain.web.page_objects_unified.pages;


import data.dto.LocalNarrativeAndCaseCommentsFieldsBooleanDto;

public interface ILocalPacketNarrativeCommentsFullViewEdit {

    ILocalPacketEventProdAssessmentFullViewEdit verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled);

    ILocalPacketEventProdAssessmentFullViewEdit verifyIfFieldsAreEnabled(LocalNarrativeAndCaseCommentsFieldsBooleanDto fieldsDto);

    ILocalPacketView clickCancelButton();

    ILocalPacketEventProdAssessmentFullViewEdit verifyIfFieldIsEnabledNew(String fieldLabel, boolean shouldBeEnabled);
}

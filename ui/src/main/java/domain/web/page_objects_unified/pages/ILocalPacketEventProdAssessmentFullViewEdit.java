package domain.web.page_objects_unified.pages;


import data.dto.LocalEventProductAssessmentsFieldsBooleanDto;

public interface ILocalPacketEventProdAssessmentFullViewEdit {

    ILocalPacketEventProdAssessmentFullViewEdit verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled);

    ILocalPacketEventProdAssessmentFullViewEdit verifyIfLocalPacketEventProdAssessmentFullViewEditFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled);

    ILocalPacketEventProdAssessmentFullViewEdit verifyFieldsAreEnabled(LocalEventProductAssessmentsFieldsBooleanDto fieldsDto);

    ILocalPacketView clickCancelButton();
}

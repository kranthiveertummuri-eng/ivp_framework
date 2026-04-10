package domain.web.page_objects_unified.pages;

public interface IParentMedicalHistoryFullViewEdit {
    IParentMedicalHistoryFullViewEdit setConditionAsReportedAndPressEnter(String conditionAsReported);

    IParentMedicalHistoryFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose();

    IParentMedicalHistoryFullViewEdit verifyConditionAsReported(String conditionAsReported);

    IParentMedicalHistoryFullViewEdit verifyConditionMedDraLLT(String conditionMedDraLLT);

    IParentMedicalHistoryFullViewEdit verifyConditionMedDraPT(String conditionMedDraPT);
}

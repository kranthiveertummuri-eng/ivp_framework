package domain.web.page_objects_unified.pages;

public interface ICauseOfDeathAutopsyFullViewEdit {

    ICauseOfDeathAutopsyFullViewEdit clickCauseOfDeathAutopsyNewButton();

    ICauseOfDeathAutopsyFullViewEdit clickCauseOfDeathAutopsyGridLink(String gridLink);

    ICauseOfDeathAutopsyFullViewEdit clickCauseOfDeathAutopsyGridEditIcon(String gridLink);

    ICauseOfDeathAutopsyFullViewEdit clickCauseOfDeathAutopsyGridDeleteIcon(String gridLink);


    ICauseOfDeathAutopsyFullViewEdit selectCauseOfDeathAutopsyResult(String deathAutopsyResultValue);

    ICauseOfDeathAutopsyFullViewEdit setDescriptionAsReported(String descriptionValue);

    ICauseOfDeathAutopsyFullViewEdit setDescriptionAsReportedAndPressEnter(String descriptionAsReported);

    ICauseOfDeathAutopsyFullViewEdit checkMedDRALLTFieldDisabled();

    ICauseOfDeathAutopsyFullViewEdit checkMedDRAPTFieldDisabled();


    ICauseOfDeathAutopsyFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose();

    IPatientFullView clickSave();
}

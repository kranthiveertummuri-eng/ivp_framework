package domain.web.page_objects_unified.pages;

public interface IEventProductAssessmentFullViewEdit {

    IEventProductAssessmentFullViewEdit selectDechallenge(String dechallenge);

    IEventProductAssessmentFullViewEdit selectRechallenge(String rechallenge);

    IEventProductAssessmentFullView clickSave();

    ICaseDetails clickClose();

    IEventProductAssessmentFullViewEdit selectListednessAssessmentListednessPicklist(String dataSheet, String listednessValue);

    IEventProductAssessmentFullViewEdit selectListednessAssessmentJustificationPicklist( String justificationValue);

    IEventProductAssessmentFullViewEdit setjustificationText(String dataSheet, String text);
}

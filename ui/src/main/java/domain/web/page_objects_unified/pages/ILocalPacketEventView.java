package domain.web.page_objects_unified.pages;


import data.models.caseprocessing.LocalEventComponentModel;

public interface ILocalPacketEventView {

    ILocalPacketEventView clickOnEditButtonFullView();

    ILocalPacketEventView verifyEventReported(String value);

    ILocalPacketEventView verifyEventReportedLanguage(String value);

    ILocalPacketEventView verifyAllFields(LocalEventComponentModel localEventComponentModel);
}

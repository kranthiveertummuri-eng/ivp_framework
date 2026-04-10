package domain.web.page_objects_unified.pages;


public interface IIntermediaryReportersFullView {
    IIntermediaryReportersFullView verifyFullViewFormOpen();

    IIntermediaryReportersFullView verifyFullViewFormClose();

    ICaseDetails navigateToCentralCsrTab(String recordNumber);

    IIntermediaryReportersFullView verifyTitle(String value);
}

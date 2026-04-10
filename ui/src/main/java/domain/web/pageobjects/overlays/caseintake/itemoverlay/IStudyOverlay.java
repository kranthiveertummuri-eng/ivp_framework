package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface IStudyOverlay {
    IStudyOverlay verifyInputFieldsDisabled();

    IStudyOverlay verifyInputFieldsEnabled();

    IStudyOverlay verifyTextareaFieldsDisabled();

    IStudyOverlay verifyTextareaFieldsEnabled();

    IIntakeItemRecordPage cancel();

    IIntakeItemRecordPage save();

    IStudyOverlay fillStudyType(String studyType);

    IStudyOverlay fillStudyDescription(String studyDescription);

    IStudyOverlay fillProjectId(String projectId);

    IStudyOverlay fillProtocolId(String protocolId);

    IStudyOverlay fillStudySite(String studySite);

    IStudyOverlay fillStudyPhase(String studyPhase);

    IStudyOverlay fillStudyTitle(String studyTitle);

    IStudyBrowserOverlay openStudyBrowser();

    IStudyBrowserOverlay addStudyProduct();

    IStudyOverlay deleteProduct();
}

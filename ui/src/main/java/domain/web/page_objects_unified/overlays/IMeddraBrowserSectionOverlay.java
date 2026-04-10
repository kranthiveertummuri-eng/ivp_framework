package domain.web.page_objects_unified.overlays;


public interface IMeddraBrowserSectionOverlay {

    IMeddraBrowserSectionOverlay clickOnSearchHistory();

    IMeddraBrowserSectionOverlay selectSMQ(String selectSMQ);

    IMeddraBrowserSectionOverlay fillSearchTerm(String searchTerm);

    IMeddraBrowserSectionOverlay selectHierarchyName(String hierarchyName);

    IMeddraBrowserSectionOverlay selectVersion(String version);

    IMeddraBrowserSectionOverlay selectLanguage(String language);

    IMeddraBrowserSectionOverlay toggleOnFullSearch();

    IMeddraBrowserSectionOverlay toggleOffFullSearch();

    IMeddraBrowserSectionOverlay toggleOnNonCurrent();

    IMeddraBrowserSectionOverlay toggleOffNonCurrent();

    IMeddraBrowserSectionOverlay clickOnSearchButton();

    IMeddraBrowserSectionOverlay selectPTValue();

    IMeddraBrowserSectionOverlay selectLLTValue();

    IMeddraBrowserSectionOverlay selectSynonymsValue();

    IMeddraBrowserSectionOverlay selectSecondarySynonymsValue();

    IMeddraBrowserSectionOverlay clickMedDRASearchButton();

    //IMeddraBrowserSectionOverlay selectSecondarySynonymsValue();
    IMeddraBrowserSectionOverlay verifyEventasReported(String eventMedDraSOC);

    IMeddraBrowserSectionOverlay verifyEventMedDRASOC(String eventMedDraSOC);

    IMeddraBrowserSectionOverlay verifyEventMedDRAHLGT(String eventMedDraHLGT);

    IMeddraBrowserSectionOverlay verifyEventMedDRAHLT(String eventMedDraHLT);

    IMeddraBrowserSectionOverlay verifyEventMedDRAPT(String eventMedDraPT);

    IMeddraBrowserSectionOverlay verifyEventMedDRALLT(String eventMedDraLLT);

    IMeddraBrowserSectionOverlay verifySelectedHierarchyTerm(String expectedHierarchyTerm);
    IMeddraBrowserSectionOverlay clickOnCloseThisWindowButton();

    IMeddraBrowserSectionOverlay clickOnSelectButton();

    IMeddraBrowserSectionOverlay verifyMedDRAHierarchyValuesbyFieldName(String field, String value);
}

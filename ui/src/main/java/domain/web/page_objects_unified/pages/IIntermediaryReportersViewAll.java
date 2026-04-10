package domain.web.page_objects_unified.pages;

public interface IIntermediaryReportersViewAll {
    IIntermediaryReportersViewAll verifyIntermediaryReporterGridIsDisplayed();

    IIntermediaryReportersFullView clickOnIntermediaryReporterInGridByIntermediaryReporterParty(String intermediaryReporterParty);
}

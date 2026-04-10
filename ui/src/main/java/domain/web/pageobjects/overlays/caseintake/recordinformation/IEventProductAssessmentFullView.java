package domain.web.pageobjects.overlays.caseintake.recordinformation;

import domain.web.pageobjects.pages.IntakeItem.IIntakeItemPage;

public interface IEventProductAssessmentFullView {

    IEventProductAssessmentFullView verifyProductInformationFormulation(String expectedFormulation);

    IEventProductAssessmentFullView verifyProductInformationConcentration(String expectedConcentration);

    IEventProductAssessmentFullView verifyProductInformationConcentrationUnit(String expectedConcentrationUnit);

    IEventProductAssessmentFullView verifyProductInformationLicenseNumber(String expectedLicenseNumber);

    IEventProductAssessmentFullView verifyProductInformationLicenseCodeType(String expectedLicenseCodeType);

    IEventProductAssessmentFullView verifyProductInformationLicenseCountry(String expectedLicenseCountry);

    IIntakeItemPage closeRecordTab();
}

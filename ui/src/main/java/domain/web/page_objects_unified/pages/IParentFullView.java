package domain.web.page_objects_unified.pages;


import java.util.List;

public interface IParentFullView {

    IParentFullViewEdit clickOnEditButtonFullView();

    IParentFullView clickOnCancelButtonFullView();

    IParentFullView clickOnSaveButtonFullView();

    IParentFullView verifyInitialNFValue(String nfValue);

    IParentFullView verifyInitial(String initial);

    IParentFullView verifyDateOfBirth(String dateOfBirth);

    IParentFullView verifyDateOfBirthNFValue(String nfValue);

    IParentFullView verifyAge(String age, String ageUnit);


    IParentFullView verifyAgeGroup(String ageGroup);

    IParentFullView verifyGender(String gender);

    IParentFullView verifyGenderNFValue(String nfValue);

    IParentFullView verifyWeight(String weight, String weightUnit);

    IParentFullView verifyHeight(String height, String heightUnit);

    IParentFullView verifyPregnant(String pregnant);

    IParentFullView verifyLMPDate(String lmpDateValue);

    IParentFullView verifyLMPDateNFValue(String nfValue);

    IParentFullView verifyBreastFeeding(String breastFeeding);

    IParentFullView verifyEthnicity(String ethnicity);

    IParentFullView verifyComments(String studyComments);

    IParentFullView verifyProtectConfCB(String flag);


    IParentFullView verifyDueDate(String dueDateValue);

    IParentFullView verifyPregnancyType(String pregType);

    IParentFullView verifyNumberOfFetus(String numOfFetusValue);

    IParentFullView verifyGestationPeriod(String gestationPeriod, String gestationPeriodUnit);

    IParentFullView verifyPregnancyComments(String pregCommentsValue);

    IParentFullView verifyNeonateSectionDisplayed(String pregCommentsValue);

    IParentFullView verifyRace(List<String> expectedRaces);

    IParentProductHistoryFullViewEdit clickNewParentProductHistory();

    IParentFullView verifyThatParentsProductHistoryIsEncoded(String itemName);

    IParentFullView verifyThatParentsProductHistoryIsEncoded(String itemName, boolean shouldBeEncoded);

    IParentProductHistoryFullView clickOnParentsProductHistoryOnGrid(String itemName);

    IParentMedicalHistoryFullViewEdit clickNewParentMedicalHistory();
}

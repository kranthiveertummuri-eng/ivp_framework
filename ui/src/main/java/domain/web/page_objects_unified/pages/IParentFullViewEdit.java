package domain.web.page_objects_unified.pages;


import java.util.List;

public interface IParentFullViewEdit {


    IParentFullViewEdit clearLMPdate();

    IParentFullViewEdit selectInitialNFValue(String nfValue);

    IParentFullViewEdit setInitial(String initial);

    IParentFullViewEdit setDateOfBirth(String dateOfBirth);

    IParentFullViewEdit selectDateOfBirthNFValue(String nfValue);

    IParentFullViewEdit setAge(String age, String ageUnit);


    IParentFullViewEdit selectAgeGroup(String ageGroup);

    IParentFullViewEdit selectGender(String gender);

    IParentFullViewEdit selectGenderNFValue(String nfValue);

    IParentFullViewEdit setWeight(String weight, String weightUnit);

    IParentFullViewEdit setHeight(String height, String heightUnit);

    IParentFullViewEdit selectPregnant(String pregnant);

    IParentFullViewEdit setLMPDate(String lmpDateValue);

    IParentFullViewEdit selectLMPDateNFValue(String nfValue);

    IParentFullViewEdit selectBreastFeeding(String breastFeeding);

    IParentFullViewEdit selectEthnicity(String ethnicity);

    IParentFullViewEdit setComments(String studyComments);

    IParentFullViewEdit setDueDate(String dueDateValue);

    IParentFullViewEdit selectPregnancyType(String pregType);

    IParentFullViewEdit setNumberOfFetus(String numOfFetusValue);

    IParentFullViewEdit setGestationPeriod(String gestationPeriod, String gestationPeriodUnit);

    IParentFullViewEdit setPregnancyComments(String pregCommentsValue);

    IParentFullViewEdit checkLMPFieldDisabled();

    IParentFullViewEdit checkBreastFeedingFieldDisabled();

    IParentFullViewEdit checkPregnancyFieldDisabled();

    IParentFullViewEdit checkPregnancySectionDisabled();

    IParentFullViewEdit selectNFToggle(String labelName, String nfOption);

    List<String> getNullFlavorOptions(String labelName);


    IParentFullViewEdit verifyThatRaceFieldIsPresent();

    IParentFullViewEdit setRace(List<String> races);

    ICaseDetails clickSave();
}

package domain.web.page_objects_unified.pages;

import java.util.ArrayList;

public interface IStudyProductGroupFullView {
    public IStudyProductGroupFullView verifyStudyInfoColumns(ArrayList<String> list1);

    IStudyProductGroupFullView verifyinformationFields(String field, String value);

    IStudyProductGroupFullView verifyStudyProtocolPhase();

    IStudyProductGroupFullView verifyDateFormatOfUnblindingDate();

    IStudyProductGroupFullView verifyUserNameValue(String userValue2);

    IStudyProductGroupFullView verifyStudyArm();

    IStudyProductGroupFullView verifyStartDateActual();

    IStudyProductGroupFullView verifyEndDateActual();

    IStudyProductGroupFullView verifyBlindingType();

    IStudyProductGroupFullView verifyStudyBlindBroken();

    IStudyProductGroupFullView verifyUsernameExist(Boolean blank);

    IStudyProductGroupFullView verifyUnblindingDateExist(Boolean blank);

    IStudyFullView verifyGridText(String labelName, String linkValue);

}

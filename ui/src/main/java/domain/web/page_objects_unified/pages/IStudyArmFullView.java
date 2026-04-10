package domain.web.page_objects_unified.pages;

import java.util.List;

public interface IStudyArmFullView {

    IStudyFullViewEdit clickEditButtonStudyArm();

    IStudyArmFullView verifyColumnsInGrid(String labelName, List<String> list);

    IStudyArmFullView verifyStudyArmGridContainsItem(String gridName, String Product);

    IStudyFullView verifyDateFormatOfUnblindingDateField();

    IStudyArmFullView verifyThatStudyArmNameFieldIsPresent();

    IStudyArmFullView verifyThatStudyArmStageFieldIsPresent();

    IStudyArmFullView verifyThatStudyArmPhaseFieldIsPresent();

    IStudyArmFullView verifyThatBlindingTypeFieldIsPresent();

    IStudyArmFullView verifyThatStartDateFieldIsPresent();

    IStudyArmFullView verifyThatEndDateFieldIsPresent();

    IStudyArmFullView verifyThatActiveFieldIsPresent();

    IStudyArmFullView verifyThatCodedFieldIsPresent();

    IProductFullView clickOnStudyProductInGrid(String productNameAsReported);

    IStudyArmFullView verifyStudyProductEncoding(String productNameAsReported, boolean shouldBeEncoded);

    IStudyArmFullView verifyStudyProductBlindingStatus(String productNameAsReported, String blindingStatus);
}

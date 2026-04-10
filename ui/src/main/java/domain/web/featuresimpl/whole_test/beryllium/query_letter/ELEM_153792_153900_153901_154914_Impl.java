package domain.web.featuresimpl.whole_test.beryllium.query_letter;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import synapsert.TestExecutionStatus;
import utils.AssertionUtils;

import java.util.List;

public class ELEM_153792_153900_153901_154914_Impl implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickDeleteIconOnFirstQueryLetterInSidePanel()
                .verifyConfirmationPopupMessage(UIStrings.ARE_YOU_SURE_YOU_WANT_TO_DELETE_THE_DRAFT);
        AssertionUtils.addingResults("ELEM-153900", TestExecutionStatus.Passed);

        UnifiedPageFactory.getWrappedGlobalHeader()
                .clickNoOnConfirmationPopUp();
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyRowsCountInQueryLetterWidget(1);
        AssertionUtils.addingResults("ELEM-154914", TestExecutionStatus.Passed);

        UnifiedPageFactory.getCaseDetailsPage()
                .clickDeleteIconOnFirstQueryLetterInSidePanel()
                .clickYesOnConfirmationPopUp();
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyRowsCountInQueryLetterWidget(0);
        AssertionUtils.addingResults("ELEM-153792", TestExecutionStatus.Passed);

        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickSendQueryLetter()
                .verifyToValue("")
                .verifyCC(List.of())
                .verifyBCC(List.of());
        AssertionUtils.addingResults("ELEM-153901", TestExecutionStatus.Passed);

    }
}

package domain.web.featuresimpl.caseintake.queryletter;

import data.picklists.QueryLetterStatusSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;

import static data.SystemProperties.EMAILINTAKE_FROMEMAILADDRESS;

public class SendQueryLetterAndVerifyThatQueryLetterStatusIsSentFeature implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickSendQueryLetter()
                .setTo(EMAILINTAKE_FROMEMAILADDRESS)
                .selectFrom(APIPageFactory.getUserQuery().getUserEmail(TestContext.getAppUser()))
                .clickSend()
                .verifyQueryLetterWasSentSuccessfullyPopUpIsDisplayed()
                .clickFirstQueryLetterInSidePanel()
                .verifyStatus(QueryLetterStatusSnowflake.SENT.getLabelLocalized());
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }

}

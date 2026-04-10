package web.beryllium.CP.query_letter.v8;

import data.constans.UIStrings;
import data.dto.QueryLetterWidgetDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.QueryLetterComponentModel;
import data.picklists.QueryLetterStatusSnowflake;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCPFeature;
import domain.web.featuresimpl.caseintake.queryletter.SaveQueryLetterAndCloseQueryLetterTabFeature;
import domain.web.featuresimpl.caseintake.queryletter.VerifyTableRowValueInEmailBodyOfFirstQueryLetter;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;


public class ELEM_158576_CP_VerifyProductFieldWithMissingInfo extends NoLoginWebTest {
    private final int queryLetterId = 1;
    private QueryLetterComponentModel queryLetterModel;
    private QueryLetterWidgetDto queryLetterWidgetDto;
    private String caseId;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158576_CP() {
        caseId = TestData.csvMap.get("ELEM-158576-162785-162788-CASE01").getCSR_ID().get(0);

    }


    @TmsLinks({@TmsLink("ELEM-158576")})
    @Test(groups = {"ELEM-158576", "English", "Formal",  "V8"},
            alwaysRun = true, description = "CP | Query Letter > Email Body | Verify if Product Count = More than 1 & All Product fields with " +
            "missing information appears in tabular format")
    public void ELEM158576_QL_CP() {
        queryLetterModel = QueryLetterComponentModel.builder()
                .from(APIPageFactory.getUserQuery().getUserEmail(AppUser.CASE_PROCESSING_SUPERVISOR))
                .build();
        queryLetterWidgetDto = QueryLetterWidgetDto.builder()
                .letterId(queryLetterId)
                .status(QueryLetterStatusSnowflake.DRAFT.getLabelLocalized())
                .build();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(caseId)).trigger();
        add(new SaveQueryLetterAndCloseQueryLetterTabFeature(queryLetterModel)).trigger();
        add(new VerifyTableRowValueInEmailBodyOfFirstQueryLetter(UIStrings.PRODUCTS, ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH,UIStrings.EMPTY_STRING)).trigger();
        add(new CloseActiveSubtabInCPFeature()).trigger();
        add(new VerifyTableRowValueInEmailBodyOfFirstQueryLetter(UIStrings.PRODUCTS,ProductEncodingTerms.ALCOHOL_PAD,UIStrings.EMPTY_STRING)).trigger();

    }
}

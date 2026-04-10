package web.beryllium.CP.query_letter.v8;

import data.constans.UIStrings;
import data.dto.QueryLetterWidgetDto;
import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.QueryLetterBodyDto;
import data.models.caseintake.QueryLetterComponentModel;
import data.picklists.QueryLetterStatusSnowflake;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCPFeature;
import domain.web.featuresimpl.caseintake.queryletter.SaveQueryLetterAndCloseQueryLetterTabFeature;
import domain.web.featuresimpl.caseintake.queryletter.VerifyQueryLetterBodyDetailsFeature;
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

import java.util.List;


public class ELEM_162788_CP_VerifyDefaultTemplateDetails extends NoLoginWebTest {
    private final int queryLetterId = 1;
    private QueryLetterComponentModel queryLetterModel;
    private QueryLetterWidgetDto queryLetterWidgetDto;
    private QueryLetterBodyDto queryLetterBodyDto;
    private String caseId;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_162788_CP() {

        caseId = TestData.csvMap.get("ELEM-158576-162785-162788-CASE01").getCSR_ID().get(0);

        queryLetterBodyDto = QueryLetterBodyDto.builder()
                .tableName(UIStrings.CASE)
                .columnNames(List.of(UIStrings.CASE,UIStrings.RECORD_NUMBER,UIStrings.PRODUCT,UIStrings.ADVERSE_EVENTS))
                .caseTableProduct(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)
                .caseTableAdverseEvent(EventEncodingTerms.ANAL_ABSCESS)
                .caseTableRecordNumber(TestData.csvMap.get("ELEM-158576-CASE01").getCSR_NUMBER().get(0))
                .build();

        }


    @TmsLinks({@TmsLink("ELEM-162788")})
    @Test(groups = {"ELEM-162788", "English", "Formal",  "V8"},
            alwaysRun = true, description = "CP | Query Letter > Email Body | Verify if By default, the template at the top shall have the " +
            "details captured as given for Case record")
    public void ELEM162788_QL_CP() {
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
        add(new VerifyQueryLetterBodyDetailsFeature(queryLetterBodyDto)).trigger();
        add(new CloseActiveSubtabInCPFeature()).trigger();
        add(new VerifyTableRowValueInEmailBodyOfFirstQueryLetter(UIStrings.PRODUCTS, ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH,UIStrings.EMPTY_STRING)).trigger();

    }
}

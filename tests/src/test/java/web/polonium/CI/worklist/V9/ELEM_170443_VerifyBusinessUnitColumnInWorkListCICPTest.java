package web.polonium.CI.worklist.V9;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxitems.VerifyInboxListViewColumnsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeListViewColumnsFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCaseListViewColumnsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.featuresimpl.salesforce.login.SwitchAppFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_170443_VerifyBusinessUnitColumnInWorkListCICPTest extends NoLoginWebTest {
    List<String> getColumnList;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169349_CI() {
        getColumnList = List.of(UIStrings.BUSINESS_UNIT);
    }

    @TmsLinks({@TmsLink("ELEM-170443")})
    @Description("Full IVP | Verify the Record BU is renamed to Business Unit in the Worklist's")
    @Test(groups = {"ELEM-170443", "FormalV9", "RegressionV9", "V9", "English"})
    public void eLEM_170443_VerifyBusinessUnitColumnInWorkListCICPTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new VerifyInboxListViewColumnsFeature(ItemsCategory.ACCEPTED, getColumnList))
                .add(new VerifyInboxListViewColumnsFeature(ItemsCategory.GENERAL, getColumnList))
                .add(new VerifyInboxListViewColumnsFeature(ItemsCategory.MY, getColumnList))
                .add(new VerifyInboxListViewColumnsFeature(ItemsCategory.TRIAGE, getColumnList))
                .trigger();
        add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.ALL, getColumnList))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.INVALID, getColumnList))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.COMPLETED, getColumnList))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.GENERAL, getColumnList))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.MY, getColumnList))
                .trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new SwitchAppFeature(SfAppName.CASE_PROCESSING))
                .add(new VerifyCaseListViewColumnsFeature(ItemsCategory.ALL_CASES, getColumnList))
                .add(new VerifyCaseListViewColumnsFeature(ItemsCategory.DELETED_CASES, getColumnList))
                .add(new VerifyCaseListViewColumnsFeature(ItemsCategory.DELETED_CASE_VERSIONS, getColumnList)).trigger();
    }
}

package web.caseintake.intakeitems.ELEM_125851;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.caseintake.inboxitems.VerifyInboxListViewColumnsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeListViewColumnsFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

public class ColumnNameChangedFromOwnerToAssigneeTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-121234")})
    @Description("CI | Affiliate BU | Intake Worklist | Column name changed from Owner Full name to Assignee")
    @Test(groups = {"Formal", "Regression"}, enabled = false)
    public void verifyAffIntakesListViewColumnNameChangedToAssigneeTest() {
//        user outdated
//        UserModel affiliateUser = UserHelper.UserClient.createCAAffiliateIntakeUser_1();
        add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.ALL, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.ARCHIVED, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.COMPLETED, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.GENERAL, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.RECENTLY_VIEWED, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.MY, getColumnList()))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-121248")})
    @Description("CI | US BU | Inbox Worklist | Column name changed from Owner Full name to Assignee")
    @Test(groups = {"Formal", "Regression"})
    public void verifyUsInboxListViewColumnNameChangedToAssigneeTest() {
        add(new VerifyInboxListViewColumnsFeature(ItemsCategory.TRIAGE, getColumnList()))
                .add(new VerifyInboxListViewColumnsFeature(ItemsCategory.GENERAL, getColumnList()))
                .add(new VerifyInboxListViewColumnsFeature(ItemsCategory.RECENTLY_VIEWED, getColumnList()))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-121198")})
    @Description("CI | US BU | Intake Worklist | Column name changed from Owner Full name to Assignee")
    @Test(groups = {"Formal", "Regression"})
    public void verifyUsIntakesListViewColumnNameChangedToAssigneeTest() {
        add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.ALL, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.ARCHIVED, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.COMPLETED, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.GENERAL, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.RECENTLY_VIEWED, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.MY, getColumnList()))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-121249")})
    @Description("CI | Affiliate BU | Inbox Worklist | Column name changed from Owner Full name to Assignee")
    @Test(groups = {"Formal", "Regression"}, enabled = false)
    public void verifyAffInboxListViewColumnNameChangedToAssigneeTest() {
        //        user outdated
        //        UserModel affiliateUser = UserHelper.UserClient.createCAAffiliateIntakeUser_1();
        add(new VerifyInboxListViewColumnsFeature(ItemsCategory.ACCEPTED, getColumnList()))
                .add(new VerifyInboxListViewColumnsFeature(ItemsCategory.GENERAL, getColumnList()))
                .add(new VerifyInboxListViewColumnsFeature(ItemsCategory.MY, getColumnList()))
                .add(new VerifyInboxListViewColumnsFeature(ItemsCategory.RECENTLY_VIEWED, getColumnList()))
                .trigger();

    }

    private List<String> getColumnList() {
        return List.of("Assignee");
    }
}

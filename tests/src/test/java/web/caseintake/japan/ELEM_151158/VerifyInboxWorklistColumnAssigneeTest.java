package web.caseintake.japan.ELEM_151158;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.caseintake.inboxitems.VerifyInboxListViewColumnsFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.util.Collections;
import java.util.List;

public class VerifyInboxWorklistColumnAssigneeTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-121250")})
    @Test(description = "CI | Japan BU | Inbox Worklist | Column name changed from Owner Full name to Assignee",
            groups = {"ELEM-121250", "Smoke", "Formal", "Japan"})
    public void verifyInboxWorklistColumnAssigneeJapan() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new VerifyInboxListViewColumnsFeature(ItemsCategory.ACCEPTED, getColumnList()))
                .add(new VerifyInboxListViewColumnsFeature(ItemsCategory.GENERAL, getColumnList()))
                .add(new VerifyInboxListViewColumnsFeature(ItemsCategory.MY, getColumnList()))
                .add(new VerifyInboxListViewColumnsFeature(ItemsCategory.RECENTLY_VIEWED_JP, getColumnList()))
                .trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
    }

    private List<String> getColumnList() {
        return Collections.singletonList("担当者");
    }
}

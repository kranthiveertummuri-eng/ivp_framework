package web.caseintake.japan.ELEM_151158;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeListViewColumnsFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.util.Collections;
import java.util.List;

public class VerifyIntakeWorklistColumnAssigneeTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-121242")})
    @Test(description = "CI | Japan BU | Intake Worklist | Column name changed from Owner Full name to Assignee",
            groups = {"ELEM-121242", "Smoke", "Formal", "Japan"})
    public void verifyIntakeWorklistColumnAssigneeJapan() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.ALL, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.ARCHIVED, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.COMPLETED, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.GENERAL, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.MY, getColumnList()))
                .add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.RECENTLY_VIEWED_JP, getColumnList()))
                .trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
    }

    private List<String> getColumnList() {
        return Collections.singletonList("担当者");
    }
}

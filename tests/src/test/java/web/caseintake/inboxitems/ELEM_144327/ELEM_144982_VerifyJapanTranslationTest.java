package web.caseintake.inboxitems.ELEM_144327;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.caseintake.inboxitems.VerifyMenuItemsTextFeature;
import domain.web.featuresimpl.caseintake.inboxitems.VerifyTasksListViewColumnsFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.util.List;

public class ELEM_144982_VerifyJapanTranslationTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-144982")})
    @Description("Full IVP | UI | Worklist Screens | Verify the below fields displays in its newly translated Japanese in UI")
    @Test(groups = {"ELEM-144982","Formal", "Japan","Regression", "Sanity"})
    public void eLEM_144982_VerifyJapanTranslationTest() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        add(new VerifyTasksListViewColumnsFeature(ItemsCategory.ALL_TASKS, getColumnList()))
                .add(new VerifyMenuItemsTextFeature(ItemsCategory.RECENTLY_VIEWED_JP)).trigger(AppUser.GLOBAL_INTAKE_JAPAN_USER_1);
    }
    private List<String> getColumnList() {
        return List.of("症例番号");
    }
}

package web.Technetium.Japan.InboxItem;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.ACKStatus;
import data.enums.caseintake.UserType;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.japan.caseintake.inboxitem.VerifyAckAllFormPreviewFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import utils.RandomUtil;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static utils.FileUtil.getFileByName;

public class ELEM_125329_VerifyACKTranslatedForError extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-125329")})
    @Description("Japan | CI | E2B | ACK_DECODED_VIEWER_REPORT Translated | AR : Parsing Error")
    @Test(groups = {"ELEM-125329", "Regression", "V7.2.1", "Japan", "CI"})
    public void ELEM_125329_VerifyACKTranslatedForError() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItem.createPMDAInboxRecord("PMDA_CPD_encode.xml");
        File file = getFileByName((inboxItemModel.getFileName()).replace("_utf8", ""));
        File renamedFile = new File(String.format("target/%s.xml", RandomUtil.getRandomString()));
        file.renameTo(renamedFile);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        Selenide.sleep(40000);

        InboxComponentModel duplicateInbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(renamedFile);

        add(new VerifyAckAllFormPreviewFeature(duplicateInbox, ACKStatus.NEGATIVE_ACK.getName(), expectedData(), UserType.JP_USER))
                .triggerWithoutLogin();

    }

    private List<String> expectedData() {
        List<String> data=new ArrayList<>();
        data.add("エレメント/ クライア");
        data.add("ファイルタイプ");
        data.add("レポートの種類");
        data.add("日にち");
        data.add("確認レポート");
        data.add("バッチ確認");
        data.add("承認バッチ番号");
        data.add("確認応答バッチ送信者識別子");
        data.add("確認応答バッチ受信者識別子");
        data.add("一括送信の確認日");
        data.add("ICSR バッチ番号");
        data.add("受信確認ローカル メッセージ番号");
        data.add("ICSR一括送信日");
        data.add("送信確認コード");
        data.add("最初の");
        data.add("要素名");
        data.add("要素番号");
        data.add("データ");
        data.add("ICSR メッセージ番号");
        data.add("ローカルレポート番号");
        data.add("ICSR メッセージ ACK 受信者");
        data.add("ICSR メッセージ ACK 送信者");
        data.add("ICSR メッセージの作成日");
        data.add("ICSR メッセージの確認コード");
        data.add("パーシングエラー、ICSR がシステムにロードされていない");
        return data;
    }
}

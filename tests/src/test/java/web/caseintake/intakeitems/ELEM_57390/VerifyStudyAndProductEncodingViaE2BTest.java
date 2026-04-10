package web.caseintake.intakeitems.ELEM_57390;

import web.caseintake.CIBaseWebTest;

public class VerifyStudyAndProductEncodingViaE2BTest extends CIBaseWebTest {
//    UserModel userModel;
//
//    @TmsLinks({@TmsLink("ELEM-59130")})
//    @Description("Verify that Study sharing is in place for Intake crated via E2B flow (Study+Product records)")
//    @Test (enabled = false)
//    public void verifyStudyAndProductEncodingViaE2BTest() {
//        InboxItemModel inboxItemModel = InboxItemsHelper.InboxItem.createAs2R2InboxItem(R2_STUDY_AND_PRODUCT_ENCODED);
//
//        userModel = UserHelper.UserClient.createUsGlobalIntakeUser_1();
//        UserModel supervisorModel = UserHelper.UserClient.createUsGlobalIntakeSupervisorUser();
//        UserModel asiaUserModel = UserHelper.UserClient.createAsiaGlobalIntakeUser_1();
//
//        add(new ChangeOwnerFromRecordFeature(inboxItemModel, userModel.getUserFullName()))
//                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
//                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
//                .add(new VerifySecurityGroupFeature(inboxItemModel, false, List.of(getDefaultUserSecurityModel(), getDefaultGroupSecurityModel())))
//                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, userModel.getUserFullName()))
//                .add(new VerifySecurityGroupFeature(inboxItemModel, true, List.of(getUserSecurityModel(), getDefaultGroupSecurityModel())))
//                .add(new LoginAsUser(supervisorModel))
//                .add(new VerifyIsIntakeDisplayedFeature(inboxItemModel, true))
//                .add(new LoginAsUser(asiaUserModel))
//                .add(new VerifyIsIntakeDisplayedFeature(inboxItemModel, false))
//                .trigger();
//    }
//
//    private SDModel getSDModel() {
//        return SDModel.builder()
//                .storageFileType("XML")
//                .build();
//    }
//
//    private SecurityGroupModel getDefaultUserSecurityModel() {
//        return SecurityGroupModel.builder()
//                .accessLevel("All")
//                .rowCause("Owner")
//                .name("Not_Assigned")
//                .build();
//    }
//
//
//    private SecurityGroupModel getUserSecurityModel() {
//        return SecurityGroupModel.builder()
//                .accessLevel("All")
//                .rowCause("Owner")
//                .name(userModel.getUserFullName())
//                .build();
//    }
//
//    private SecurityGroupModel getDefaultGroupSecurityModel() {
//        return SecurityGroupModel.builder()
//                .accessLevel("Edit")
//                .rowCause(ENV.getCINameSpace() + "__scr_study__c")
//                .name("BU-USA SG-001")
//                .build();
//    }
}



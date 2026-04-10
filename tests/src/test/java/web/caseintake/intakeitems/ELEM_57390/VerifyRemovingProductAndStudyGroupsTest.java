package web.caseintake.intakeitems.ELEM_57390;

import web.caseintake.CIBaseWebTest;

public class VerifyRemovingProductAndStudyGroupsTest extends CIBaseWebTest {
//    UserModel userModel;
//
//    @TmsLinks({@TmsLink("ELEM-58266")})
//    @Description("Verify that Study and Product sharing are removed from Intake item.")
//    @Test (enabled = false)
//    public void verifyRemovingProductAndStudyGroupsTest() {
//        InboxItemModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
//
//        userModel = UserHelper.UserClient.createUsGlobalIntakeUser_1();
//        UserModel supervisorModel = UserHelper.UserClient.createUsGlobalIntakeSupervisorUser();
//        UserModel asiaUserModel = UserHelper.UserClient.createAsiaGlobalIntakeUser_1();
//
//        add(new FillStudyComponentUsingBrowserFeature(intake, studyModelDescription(), 0))
//                .add(new VerifySecurityGroupFeature(intake, true, List.of(getUserSecurityModel(), getStudyGroupSecurityModel())))
//                .add(new FillProductsComponentFeature(intake, getEmptyProductModel()))
//                .add(new VerifySecurityGroupFeature(intake, true, List.of(getUserSecurityModel(), getSuspectGroupSecurityModel())))
//                .add(new FillProductUsingManualBrowserFeature(intake, getWhoDRUGProductModel(), false))
//                .add(new VerifySecurityGroupFeature(intake, true, List.of(getUserSecurityModel(), getConcomitantGroupSecurityModel(), getSuspectGroupSecurityModel())))
//                .add(new LoginAsUser(supervisorModel))
//                .add(new VerifyIsIntakeDisplayedFeature(intake, true))
//                .add(new LoginAsUser(asiaUserModel))
//                .add(new VerifyIsIntakeDisplayedFeature(intake, false))
//                .trigger();
//    }
//
//    private StudyComponentModel studyModelDescription() {
//        return StudyComponentModel.builder()
//                .protocolId("ivp001")
//                .build();
//    }
//
//    private ProductComponentModel getEmptyProductModel() {
//        return ProductComponentModel.builder()
//                .productType(CONCOMITANT)
//                .build();
//    }
//
//    private ProductComponentModel getWhoDRUGProductModel() {
//        return ProductComponentModel.builder()
//                .productNameAsReported(A_D_WORLDWIDE)
//                .productType(CONCOMITANT)
//                .build();
//    }
//
//    private SecurityGroupModel getUserSecurityModel() {
//        return SecurityGroupModel.builder()
//                .accessLevel("All")
//                .rowCause("Owner")
//                .name(userModel.getUserFullName())
//                .build();
//    }
//
//    private SecurityGroupModel getStudyGroupSecurityModel() {
//        return SecurityGroupModel.builder()
//                .accessLevel("Edit")
//                .rowCause(ENV.getCINameSpace() + "__scr_study__c")
//                .name("BU-USA SG-001")
//                .build();
//    }
//
//    private SecurityGroupModel getSuspectGroupSecurityModel() {
//        return SecurityGroupModel.builder()
//                .accessLevel("Edit")
//                .rowCause(ENV.getCINameSpace() + "__csr_product__c")
//                .name("BU-USA PG-001")
//                .build();
//    }
//
//    private SecurityGroupModel getConcomitantGroupSecurityModel() {
//        return SecurityGroupModel.builder()
//                .accessLevel("Edit")
//                .rowCause(ENV.getCINameSpace() + "__csr_product__c")
//                .name("BU-USA PG-WHO-001")
//                .build();
//    }
}



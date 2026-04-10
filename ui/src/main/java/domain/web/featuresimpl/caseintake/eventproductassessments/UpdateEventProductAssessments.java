package domain.web.featuresimpl.caseintake.eventproductassessments;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;

public class UpdateEventProductAssessments implements Feature {

    CaseComponentModel caseComponentModel;
    AppUser appUser;

    public UpdateEventProductAssessments(CaseComponentModel caseComponentModel){
            this.caseComponentModel=caseComponentModel;
    }

    public UpdateEventProductAssessments(CaseComponentModel caseComponentModel, AppUser appUser){
        this.caseComponentModel=caseComponentModel;
        this.appUser=appUser;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if(appUser!=null){
            APIPageFactory
                    .getAPIUpdate()
                    .updateCausalityAssesssment(caseComponentModel.getCaseId(), appUser);
            APIPageFactory
                    .getAPIUpdate()
                    .updateListedness(caseComponentModel.getCaseNumber(), appUser);
            Selenide.sleep(15000);
        }else {
            APIPageFactory
                    .getAPIUpdate()
                    .updateCausalityAssesssment(caseComponentModel.getCaseId(), TestContext.getAppUser());
            APIPageFactory
                    .getAPIUpdate()
                    .updateListedness(caseComponentModel.getCaseNumber(), TestContext.getAppUser());
            Selenide.sleep(15000);
        }


    }
}
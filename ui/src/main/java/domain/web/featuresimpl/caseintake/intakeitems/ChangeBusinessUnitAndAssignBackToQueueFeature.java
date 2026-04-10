package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.IChangeBUOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.apache.commons.lang3.RandomStringUtils;

import java.util.Objects;
import java.util.Queue;

import static data.constans.UIStrings.*;
import static data.enums.AppUserGroup.QU_US_DATA_ENTRY;

public class ChangeBusinessUnitAndAssignBackToQueueFeature implements Feature {
    String toastMessage;
    String newOwner;
    String recordType;

    public ChangeBusinessUnitAndAssignBackToQueueFeature(String recordType, String successToastMessage, String newOwner){
        this.recordType = recordType;
        this.toastMessage = successToastMessage;
        this.newOwner = newOwner;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .changeBU()
                .clickOnAssignBackToQueue();

        CaseIntakePageFactory
                .getWrappedGlobalHeader()
                .verifyIfToastPopupIsPresent(toastMessage,true);

        if(recordType.equals(CASE)) {
            CaseIntakePageFactory
                    .getCasePreocessingItemScreen()
                    .verifyCaseOwner(newOwner);
        }

        if(recordType.equals(INTAKE)){
            CaseIntakePageFactory
                    .getIntakeScreenPage()
                    .verifyIntakeOwner(newOwner);
        }

        if(recordType.equals(INBOX)){
            CaseIntakePageFactory
                    .getWrappedInboxItemRecord()
                    .recordPageHeader()
                    .verifyOwner(newOwner);
        }

    }
}

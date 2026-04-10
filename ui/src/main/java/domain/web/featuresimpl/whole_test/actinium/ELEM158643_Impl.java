package domain.web.featuresimpl.whole_test.actinium;

import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import helpers.DateHelper;

import java.time.LocalDateTime;

import static data.constans.UIStrings.*;

public class ELEM158643_Impl implements Feature {

    String initialPartnerReceiptDateLabel = UiSheetLabelsFromSnowflake_D_L.INITIAL_PARTNER_RECEIPT_DATE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel();
    String latestPartnerReceiptDateLabel = UiSheetLabelsFromSnowflake_D_L.LATEST_PARTNER_RECEIPT_DATE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel();

    String initialPartnerReceiptDate = DateHelper.getPastDate();
    String latestPartnerReceiptDate = DateHelper.getPastDate();


    String initialPartnerReceiptBackEndDate = DateHelper.dateFormYYYYMMDD.format(LocalDateTime.now().minusDays(1));
    String latestPartnerReceiptBackEndDate = DateHelper.dateFormYYYYMMDD.format(LocalDateTime.now().minusDays(1));

    @Override
    public void init() {


    }

    @Override
    public void execute() {
       UnifiedPageFactory.getCaseDetailsPage()
                .expandInitialFollowUpGrid()
                .clickOnInitialFollowUpLink(CLICK_TO_VIEW)
                .verifyInitialPartnerReceiptDate(initialPartnerReceiptDateLabel)
                .verifyLatestPartnerReceiptDate(latestPartnerReceiptDateLabel)
                .clickEditButton()
                .setInitialPartnerReceiptDate(DateHelper.getFutureDate())
                .setLatestPartnerReceiptDate(DateHelper.getFutureDate())
                .clickOnSaveButtonToVerifyDVC()
                .verifyFutureDateFieldErrorMessage(initialPartnerReceiptDateLabel, INITIAL_PARTNER_RECEIPT_DATE_CANNOT_BE_A_FUTURE_DATE_ERROR)
                .verifyFutureDateFieldErrorMessage(latestPartnerReceiptDateLabel, LATEST_PARTNER_RECEIPT_DATE_CANNOT_BE_A_FUTURE_DATE_ERROR)
                .setInitialPartnerReceiptDate(initialPartnerReceiptDate)
                .setLatestPartnerReceiptDate(latestPartnerReceiptDate)
                .clickSave();

        UnifiedPageFactory.getInitialFollowUpFullView()
                .verifyInitialPartnerReceiptDate(initialPartnerReceiptDateLabel)
                .verifyLatestPartnerReceiptDate(latestPartnerReceiptDateLabel)
                .verifyInitialPartnerReceiptBackEndDate(initialPartnerReceiptBackEndDate)
                .verifyLatestPartnerReceiptBackEndDate(latestPartnerReceiptBackEndDate);
    }
}

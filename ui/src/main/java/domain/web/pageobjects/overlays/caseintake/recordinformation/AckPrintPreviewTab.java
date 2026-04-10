package domain.web.pageobjects.overlays.caseintake.recordinformation;

import box.Ichicsrack;
import box.MCCIIN200101UV01;
import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.ElementNotFound;
import domain.web.pageobjects.components.caseintake.IPageHeader;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.components.caseintake.PageHeader;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.InboxItemRecordPage;
import lombok.extern.java.Log;
import org.testng.Assert;
import org.assertj.core.api.Assertions;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.stream.IntStream;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static repository.box.ConsumerBoxDataRepo.downloadBoxXML;
import static repository.box.ConsumerBoxDataRepo.downloadBoxXMLForR3;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

@Log
public class AckPrintPreviewTab implements IAckPrintPreviewTab {

    private final SelenideElement parent = $x("//div[@id = 'modal-content-id-1']"),
            boxPreviewAppFrame = parent.$x(".//iframe[contains(@id,'canvas-outer')]"),
            boxPreviewFrame = $x("//iframe[contains(@id,'canvas-inner')]"),
            ackFileNumber = $x(".//*[text()='Acknowledgment']/following-sibling::span[text()='File'][position()='1']/following-sibling::span[text()='Number'][position()='1']/following-sibling::span[position()='2']"),
            ackLocalMessageNumber = $x(".//*[text()='Local']/following-sibling::span[text()='Message'][position()='1']/following-sibling::span[text()='Number'][position()='1']/following-sibling::span[position()='2']"),
            ackType = $x(".//*[text()='Acknowledgment']/following-sibling::span[text()='Type'][position()='1']/following-sibling::span[position()='2']"),
            icsrMessageNumber = $x(".//*[text()='ICSR']/following-sibling::span[text()='Message'][position()='1']/following-sibling::span[text()='Number'][position()='1']/following-sibling::span[position()='2']"),
            okButton = $x(".//*[text() = 'OK']"),
            acknDetails = $x(".//*[text()='Acknowledgment']/following-sibling::span[text()='Details'][position()='1']/following-sibling::span[position()='2']");

    private ElementsCollection tabsHeader = $$("a.tabHeader"),
            reportPages = $$x("//div[@class = 'page']");
    private IRecordPageHeader<InboxItemRecordPage> pageHeader = new InboxItemRecordPage().recordPageHeader();


    @Override
    public IAckPrintPreviewTab verifyPrintFormPreviewDisplayed(boolean isCoded) {
        tabsHeader.shouldHave(CollectionCondition.sizeGreaterThan(0)).find(text("Form Print Preview")).shouldBe(visible, Duration.ofSeconds(90));
        parent.shouldBe(visible, Duration.ofSeconds(10));
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        loadAllPages();
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getAckPrintPreviewTab();
    }

    private void loadAllPages() {
        reportPages.shouldBe(CollectionCondition.sizeGreaterThan(0), Duration.ofSeconds(60));
        int pageCount = reportPages.size();
        IntStream.range(0, pageCount).forEach(d -> {
            reportPages.get(d).scrollIntoView(true);
            Selenide.sleep(300);
        });
    }

    @Override
    public IAckPrintPreviewTab verifyACKDecodedViewerReportForR2Feature() {
        String inboxStatus = new InboxItemRecordPage().recordPageHeader().getInboxStatus().getLabel();
        parent.shouldBe(visible, Duration.ofSeconds(120));
        waitUntilAckDocumentAvailableForPreview();
        waitForHTML();
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        reportPages.get(0).shouldHave(visible, Duration.ofMinutes(2)).scrollIntoView(true);

//        String acknFileNumber = ackFileNumber.scrollIntoView(true).shouldHave(visible).getText();
//        String icsrMessageNumb = icsrMessageNumber.shouldHave(visible).getText();
//        String messageNumb = ackLocalMessageNumber.shouldHave(visible).getText();
//        String reportAcknowledgmentCode = ackType.shouldHave(visible).getText();
//        Ichicsrack Ichicsrack = downloadBoxXML(acknFileNumber);
//        boolean icsrMsgExist = icsrMessageNumb.contains(Ichicsrack.getAcknowledgment().getMessageacknowledgment().getIcsrmessagenumb());
//        assertTrue(icsrMsgExist, "ICSR Message Number Validation");
//        assertEquals(messageNumb, Ichicsrack.getIchicsrmessageheader().getMessagenumb(), "Local Message Number Validation");
//        if (reportAcknowledgmentCode.equalsIgnoreCase("All ICSR loaded into system")) {
//            reportAcknowledgmentCode = "01";
//        } else if (reportAcknowledgmentCode.contains("not all ICSR loaded into the")) {
//            reportAcknowledgmentCode = "02";
//        } else if (reportAcknowledgmentCode.contains("Parsing error, no ICSR loaded into system")) {
//            reportAcknowledgmentCode = "03";
//        }
//        if (inboxStatus.equalsIgnoreCase("Duplicate")) {
//            assertEquals(reportAcknowledgmentCode, Ichicsrack.getAcknowledgment().getMessageacknowledgment().getTransmissionacknowledgmentcode(), "Transmissiona Aknowledgment Code Validation");
//            String ackDetails = acknDetails.shouldHave(visible).getText();
//            String ackParsingError = Ichicsrack.getAcknowledgment().getMessageacknowledgment().getParsingerrormessage();
//            assertEquals(ackDetails, ackParsingError);
//        } else {
//            List<String> reportAcknowledgementsCodes = Ichicsrack.getAcknowledgment().getReportacknowledgments().stream()
//                    .map(box.Ichicsrack.Reportacknowledgment::getReportacknowledgmentcode)
//                    .collect(Collectors.toList());
//            Assert.assertTrue(reportAcknowledgementsCodes.contains(reportAcknowledgmentCode));
//        }
        reportPages.get(0).scrollIntoView(true);
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getAckPrintPreviewTab();
    }

    @Override
    public IAckPrintPreviewTab verifyACKDecodedViewerReportForR3Feature() {
        String inboxStatus = new InboxItemRecordPage().recordPageHeader().getInboxStatus().getLabel();
        parent.shouldBe(visible, Duration.ofSeconds(120));
        waitUntilAckDocumentAvailableForPreview();
        waitForHTML();
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(90)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        reportPages.get(0).shouldHave(visible, Duration.ofMinutes(2)).scrollIntoView(true);
        String acknFileNumber = ackFileNumber.scrollIntoView(true).shouldHave(visible).getText();
        String icsrMessageNumb = icsrMessageNumber.shouldHave(visible).getText();
        String messageNumb = ackLocalMessageNumber.shouldHave(visible).getText();
        String typeCode = ackType.shouldHave(visible).getText();
        MCCIIN200101UV01 xmlPojo = downloadBoxXMLForR3(acknFileNumber);
        boolean icsrMsgExist = icsrMessageNumb.equals(xmlPojo.getAcknowledgement().getTargetBatch().getId().getExtension());
        assertTrue(icsrMsgExist, "ICSR Message Number Validation");
        assertEquals(messageNumb, xmlPojo.getAttentionLine().get(0).getValue().getExtension(), "Local Message Number Validation");
        if (typeCode.equalsIgnoreCase("All ICSR loaded into system")) {
            typeCode = "AA";
        } else if (typeCode.contains("error detected")) {
            typeCode = "AE";
        } else if (typeCode.contains("Partial acceptance, not all ICSR loaded into the")) {
            typeCode = "AE";
        } else if (typeCode.contains("Parsing error, no ICSR loaded into system")) {
            typeCode = "AR";
        }
        if (inboxStatus.equalsIgnoreCase("Duplicate")) {
            assertEquals(typeCode, xmlPojo.getAcknowledgement().getTypeCode(), "Transmissiona Aknowledgment Code Validation");
            String ackDetails = acknDetails.shouldHave(visible).getText();
            String ackParsingError = xmlPojo.getAcknowledgement().getAcknowledgementDetail().getText();
            assertTrue(ackParsingError.contains(ackDetails));
        } else {
            assertEquals(typeCode, xmlPojo.getAcknowledgement().getTypeCode());
        }
        reportPages.get(0).scrollIntoView(true);
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getAckPrintPreviewTab();
    }

    @Override
    public IAckPrintPreviewTab clickOKBtn() {
        parent.shouldBe(visible, Duration.ofSeconds(120));
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().defaultContent();
        okButton.scrollIntoView(true);
        okButton.shouldHave(visible, Duration.ofSeconds(5000)).scrollIntoView(true).execute(jsClick());
        switchTo().defaultContent();
        return CaseIntakePageFactory.getAckPrintPreviewTab();
    }

    @Override
    public IAckPrintPreviewTab verifyACKDecodedDataForR3(Map<String, String> expectedData) {
        pageHeader.clickACKStatus();
        waitUntilAckDocumentAvailableForPreview();
        waitForHTML();
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        reportPages.get(0).shouldHave(visible, Duration.ofMinutes(2)).scrollIntoView(true);
        String acknowledgmentFileNumber = ackFileNumber.scrollIntoView(true).shouldHave(visible).getText();
        MCCIIN200101UV01 xmlPojo = downloadBoxXMLForR3(acknowledgmentFileNumber);
        log.info("Actual XML ACK for R3: " + xmlPojo.toString());
        expectedData.forEach((key, value) -> Assertions.assertThat(xmlPojo).extracting(key).containsOnly(value));

        reportPages.get(0).scrollIntoView(true);
        switchTo().defaultContent();
        switchTo().defaultContent();

        return CaseIntakePageFactory.getAckPrintPreviewTab();
    }

    @Override
    public IAckPrintPreviewTab verifyACKDecodedDataForR2(Map<String, String> expectedData) {
        pageHeader.clickACKStatus();
        waitUntilAckDocumentAvailableForPreview();
        waitForHTML();
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));

        reportPages.get(0).shouldHave(visible, Duration.ofMinutes(2)).scrollIntoView(true);
        String acknowledgementFileNumber = ackFileNumber.scrollIntoView(true).shouldHave(visible).getText();
        Ichicsrack actualIchicsrack = downloadBoxXML(acknowledgementFileNumber);
        log.info("Actual XML ACK for R2: " + actualIchicsrack.toString());
        expectedData.forEach((key, value) -> Assertions.assertThat(actualIchicsrack).extracting(key).containsOnly(value));

        reportPages.get(0).scrollIntoView(true);
        switchTo().defaultContent();
        switchTo().defaultContent();

        return CaseIntakePageFactory.getAckPrintPreviewTab();
    }

    private void waitUntilAckDocumentAvailableForPreview() {
        int count = 0;
        Selenide.sleep(10000);
        while (!boxPreviewAppFrame.exists() & count < 30) {
            sleep(30000);
            try {
                okButton.execute(jsClick());
            } catch (ElementNotFound e) {
                // skip
            }
            count++;
            Selenide.refresh();
            waitForHTML();
            pageHeader.clickACKStatus();
        }
    }
}
package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.ProductEncodingTerms;
import data.picklists.ClassificationOfIncidentPicklist;
import data.picklists.DeviceReportTypePicklist;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ELEM157809_Impl implements Feature {

    List<String> deviceReportTypeValue = Stream.of(DeviceReportTypePicklist.values()).map(value->value.getValue()).collect(Collectors.toList());
    List<String> classificationOfIncidentPicklist = Stream.of(ClassificationOfIncidentPicklist.values()).map(value->value.getValue()).collect(Collectors.toList());


    @Override
    public void init() {

    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .selectProductIndicator(UIStrings.DEVICE)
                .verifyProcodeLabel()
                .verifyDeviceReportTypeLabel()
                .verifyClassificationOfIncidentLabel()
                .verifyDeviceReportType(deviceReportTypeValue)
                .verifyClassificationOfIncident(classificationOfIncidentPicklist)
                .setProductNameAsReportedPressEnterAndVerifyEncodingMessage(ProductEncodingTerms.ALCOHOL_PAD)
                .selectDeviceReportTypePickList(deviceReportTypeValue.get(0))
                .selectClassificationOfIncidentPickList(classificationOfIncidentPicklist.get(0))
                .clickSave()
                .clickOnProductInGrid(ProductEncodingTerms.ALCOHOL_PAD)
                .verifyProcodeValue("")
                .verifyClassificationOfIncidentValue(classificationOfIncidentPicklist.get(0))
                .verifyDeviceReportTypeValue(deviceReportTypeValue.get(0));

    }
}

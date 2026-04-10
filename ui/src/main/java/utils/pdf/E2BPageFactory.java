package utils.pdf;


public class E2BPageFactory extends E2BWrapperPageFactory {

/*
    public static  IDataComparison  getR3TransmissionDataPageObject() {
        return  wrap(new DataComparison(), IDataComparison.class);
    }


    public static IDataParserXML getXMLParsingClassObject() {
        return  wrap(new DataParserXML(), IDataParserXML.class);
    }

    public static  IDataParserJSON getJSONParsingClassObject() {
        return  wrap(new DataParserJSON(), IDataParserJSON.class);
    }

    public static   IDataComparison getDataComparisonClassObject() {
        return  wrap(new DataComparison(), IDataComparison.class);
    }*/

    public static IPDFReportParsing getE2BR3PageObject() {
        return  wrap(new PDFReportParsing(), IPDFReportParsing.class);
    }

    }

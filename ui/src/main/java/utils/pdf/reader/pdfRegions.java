package utils.pdf.reader;

import org.apache.pdfbox.pdmodel.PDDocument;
import utils.pdf.helper.PdfDocumentLoader;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.io.File;
import java.util.HashMap;
import java.util.List;

public class pdfRegions {
    protected Rectangle2D region;


    protected PdfParser parser;
    protected PDDocument document;

    protected PdfDocumentLoader pdfDocumentLoader = new PdfDocumentLoader();
    // public final static int MEDWATCH_TABLE_WIDTH = 454;
    //c132
    public final static int MEDWATCH_TABLE_WIDTH = 233;
    //public final static int MEDWATCH_DISTANCE_LEFT = 313;
    //c404
    public final static int MEDWATCH_DISTANCE_LEFT = 365;
    public final static int DEFAULT_TABLE_MARGIN = 5;
    public final static int MEDWATCH_DISTANCE_LEFT_SUBHEADING = 68;
    public final static int MEDWATCH_TABLE_WIDTH_SUBHEADING = 300;
    public final static int SUMMARY_FOLLOWUP_DISTANCE_LEFT = 75;
    public final static int EXISTING_CASE_C = 217;
    public final static int INTAKE_RECORD_I = 325;
    public final static int SELECTED_CI = 432;


    public pdfRegions(File file) {

        document = pdfDocumentLoader.loadDocument(file);
        parser = new PdfParser(document, 0);
    }


    public static Rectangle2D buildE2bRegionBetweenRows(String firstHeader, PdfParser parser, int topMargin, int pageno) {
        int bottomMargin = parser.findNextRowCordinates(firstHeader, topMargin, pageno);
        int height = bottomMargin - topMargin;
        return new Rectangle(350, topMargin - 5,
                233, height);
    }

    public static Rectangle2D buildDiffReportIntakeRegion(String firstHeader, PdfParser parser, int topMargin, int pageno) {
        int bottomMargin = parser.findNextLabelRowCordinates(firstHeader, topMargin, pageno);
        int height = bottomMargin - topMargin;
        return new Rectangle(350, topMargin - 5,
                233, height);
    }

    public static Rectangle2D buildMergeReportRegion(String firstHeader, String columnName, PdfParser parser, int topMargin, int pageno) {
        int bottomMargin = parser.findNextLabelRowCordinates(firstHeader, topMargin, pageno);
        int height = bottomMargin - topMargin;
        Rectangle2D region = null;
        HashMap<String, String> map = new HashMap();

        if (columnName.toLowerCase().contains("existing")) {
            region = new Rectangle(EXISTING_CASE_C, topMargin - 5,
                    106, height);
            return region;

        }
        if (columnName.toLowerCase().contains("intake")) {
            region = new Rectangle(INTAKE_RECORD_I, topMargin - 5,
                    106, height);
            return region;

        }
        if (columnName.toLowerCase().contains("selected")) {
            region = new Rectangle(SELECTED_CI, topMargin - 5,
                    106, height);
            return region;

        }
        return region;
    }


    public static String getRGBCellColorForMergeReport(String columnName, PdfParser parser, int topMargin, int pageno) {
        String colorRGBValue = null;

        if (columnName.toLowerCase().contains("existing")) {

            return parser.getColorDensity(EXISTING_CASE_C, topMargin - 10,
                    106, 13, pageno - 1);


        }
        if (columnName.toLowerCase().contains("intake")) {
            return parser.getColorDensity(INTAKE_RECORD_I, topMargin - 10,
                    106, 13, pageno - 1);


        }
        if (columnName.toLowerCase().contains("selected")) {
            return parser.getColorDensity(SELECTED_CI, topMargin - 10,
                    106, 13, pageno - 1);


        }
        return colorRGBValue;
    }


    public static Rectangle2D buildDiffReportCaseeRegion(String firstHeader, PdfParser parser, int topMargin, int pageno) {
        int bottomMargin = parser.findNextLabelRowCordinates(firstHeader, topMargin, pageno);
        int height = bottomMargin - topMargin;
        return new Rectangle(230, topMargin - 5,
                233, height);
    }

    public static Rectangle2D buildR2E2bRegionBetweenRows(String firstHeader, PdfParser parser, int topMargin, int pageno, int fontSize) {
        int boxBoundry = 0;


        for (int pixel = 1; pixel < 40; pixel++) {
            int yy = topMargin + pixel;
            String pixelValue = parser.getPixelColor(327, yy, 1, 1, pageno);
            if (!pixelValue.equalsIgnoreCase("FFFFFF")) {
                boxBoundry = pixel;

                break;
            }

        }

        //int bottomMargin = parser.findNextRowCordinates(firstHeader, topMargin, pageno);
        //int height = bottomMargin - topMargin;
        int tableHeight = boxBoundry * 2 + fontSize;
        //System.out.println("Table Height --> " + tableHeight);
        return new Rectangle(330, topMargin - boxBoundry,
                MEDWATCH_TABLE_WIDTH, tableHeight);
    }

    public static Rectangle2D buildR2E2bRegionForOneCompleteRow(int x, PdfParser parser, int topMargin, int pageno, int fontSize, int columnWidth) {
        int boxBoundry = 0;

        //topMargin=topMargin-2;
        for (int pixel = 1; pixel < 40; pixel++) {
            int yy = topMargin + pixel;
            String pixelValue = parser.getPixelColor(327, yy, 1, 1, pageno);
            if (!pixelValue.equalsIgnoreCase("FFFFFF")) {
                boxBoundry = pixel;

                break;
            }

        }

        //int bottomMargin = parser.findNextRowCordinates(firstHeader, topMargin, pageno);
        //int height = bottomMargin - topMargin;
        int tableHeight = boxBoundry * 2 + fontSize-2;
        //System.out.println("Table Height --> " + tableHeight);
        return new Rectangle(x, topMargin - boxBoundry,
                columnWidth, tableHeight);
    }


    //new method for MultiLine data
    public static Rectangle2D widthForMultiLineString(Object NextHeader, PdfParser parser, int leftColumnText_yCoordinate, int pageno) {
        int rightColumnText_yCoordinate = parser.getStringCoordinates(NextHeader, leftColumnText_yCoordinate, pageno) - 5;
        int fontSize = 12;
        int dataHeight = 2 * (leftColumnText_yCoordinate - rightColumnText_yCoordinate);
        return new Rectangle(335, rightColumnText_yCoordinate,
                233, dataHeight);
    }

    public static Rectangle2D dateTimeFooter() {

        return new Rectangle(70, 710,
                75, 47);
    }

    public static Rectangle2D pageNumberFooter() {

        return new Rectangle(482, 715,
                70, 47);
    }

    public static Rectangle2D elementLogoHeader() {

        return new Rectangle(75, 35,
                66, 13);
    }

    public static Rectangle2D buildE2bRegionBetweenRowsHeader(String firstHeader, PdfParser parser, int topMargin) {
        int bottomMargin = parser.findNextHeaderRowCordinates(firstHeader, topMargin);
        int height = bottomMargin - topMargin;
        return new Rectangle(390, topMargin - 5,
                130, height);
    }

    public static List<String> buildBackgroundColorRegionBetweenRows(PdfParser parser, int topMargin, int pageno) {
        return parser.getColor(250, topMargin - 10,
                280, 12, pageno - 1);
    }

    public static List<String> buildBackgroundColorRegionBetweenRowsss(PdfParser parser, int topMargin, int pageno) {
        return parser.getColor(250, topMargin - 10,
                280, 12, pageno - 1);
    }

    public static List<String> buildR2BackgroundColorRegionBetweenRows(PdfParser parser, int topMargin, int pageno) {
        return parser.getColor(350, topMargin - 10,
                200, 12, pageno - 1);
    }

    public static List<String> buildBackgroundColorMergeRegionBetweenRows(PdfParser parser, int topMargin, int pageno) {
        return parser.getColor(200, topMargin - 10,
                250, 10, pageno - 1);
    }

    public static Rectangle2D buildE2bRegionforSubSectionHeading(PdfParser parser, int bottomMargin, int pageno) {

        int topMargin = bottomMargin - 15;
        int height = bottomMargin - topMargin;
        return new Rectangle(MEDWATCH_DISTANCE_LEFT_SUBHEADING, topMargin - 5,
                MEDWATCH_TABLE_WIDTH_SUBHEADING, height);


    }

    public static Rectangle2D buildE2bRegionforPreviuosSubSectionHeading(PdfParser parser, int bottomMargin, int pageno) {

        int topMargin = bottomMargin - 17;
        int height = bottomMargin - topMargin;
        return new Rectangle(MEDWATCH_DISTANCE_LEFT_SUBHEADING, 694,
                MEDWATCH_TABLE_WIDTH_SUBHEADING, 18);


    }

    public static Rectangle2D buildE2bRegionBetweenRowsleft() {


        return new Rectangle(MEDWATCH_DISTANCE_LEFT + 5, 145,
                MEDWATCH_TABLE_WIDTH, 572);


    }

    public static Rectangle2D buildE2bRegionBetweenRowsleftlabel() {


        return new Rectangle(73, 145,
                166, 572);


    }

    public static Rectangle2D buildE2bRegionBetweenRowslefttags() {


        return new Rectangle(252, 145,
                78, 572);


    }

    public static Rectangle2D buildE2bRegionByTag() {
        return new Rectangle(245, 76,
                105, 722);
    }

    public static Rectangle2D elementDraftHeader() {
        return new Rectangle(189, 35,
                66, 13);
    }

    public static Rectangle2D verificationPageNumberFooter() {

        return new Rectangle(230, 715,
                70, 47);
    }

    public static Rectangle2D verificationDate() {

        return new Rectangle(450, 705,
                90, 47);
    }

    public static Rectangle2D testregion(String NextHeader, PdfParser parser, int pageno) {
        int rightColumnText_yCoordinate = parser.getHeaderStringCoordinates(NextHeader);

        if (NextHeader.equalsIgnoreCase("Report Type")) {

            return new Rectangle(225, rightColumnText_yCoordinate,
                    233, 20);

        } else {
            return new Rectangle(225, rightColumnText_yCoordinate,
                    233, 10);
        }

    }

    public static Rectangle2D buildHeaderRegionForTranslatedReport(PdfParser parser, int x, int topMargin, int pageno) {
        int bottomMargin = 75;
        int height = bottomMargin - topMargin;
        Rectangle2D region = null;
        HashMap<String, String> map = new HashMap();
        region = new Rectangle(x - 3, topMargin - 5, 106, height);

        return region;

    }

    public static Rectangle2D buildTranslatedReportRegion(PdfParser parser, int x, int topMargin, int pageno) {
        int height = 25;
        Rectangle2D region = null;
        HashMap<String, String> map = new HashMap();
        region = new Rectangle(x - 3, topMargin+15,
                136, 820);
        return region;
    }
}

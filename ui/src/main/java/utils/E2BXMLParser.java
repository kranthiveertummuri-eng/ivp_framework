package utils;

import com.codeborne.selenide.SelenideElement;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.io.StringReader;
import java.util.*;


public class E2BXMLParser {

    private final SelenideElement xmlContainer;

    public E2BXMLParser(SelenideElement xmlContainer) {
        this.xmlContainer = xmlContainer;
    }

    private Document getXMLReport() {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = null;
        try {
            builder = factory.newDocumentBuilder();
        } catch (ParserConfigurationException e) {
            e.printStackTrace();
        }
        Document doc = null;
        try {
            doc = builder.parse(new InputSource(new StringReader(xmlContainer.text())));
        } catch (SAXException | IOException e) {
            e.printStackTrace();
        }
        return doc;
    }

    private List<List<String>> getListOfElementsInSection(String tagName) {
        List<List<String>> section = new LinkedList<>();
        NodeList drugNodes = getXMLReport().getElementsByTagName(tagName);
        for (int i = 0; i <= drugNodes.getLength() - 1; i++) {
            NodeList childNodeList = drugNodes.item(i).getChildNodes();
            List<String> nodeListsText = new ArrayList<>();
            for (int j = 0; j < childNodeList.getLength() - 1; j++) {
                if (!childNodeList.item(j).getTextContent().contains("\n")) {
                    nodeListsText.add(childNodeList.item(j).getTextContent());
                }
            }
            section.add(nodeListsText);
        }
        return section;
    }

    public String getXMLRouteOfAdministrationCodeSystemVersionValue() {
        return getXMLReport().getElementsByTagName("routeCode")
                .item(0)
                .getAttributes()
                .getNamedItem("codeSystemVersion")
                .getNodeValue();
    }

    public String getXMLRouteOfAdministrationCodeValue() {
        return getXMLReport().getElementsByTagName("routeCode")
                .item(0)
                .getAttributes()
                .getNamedItem("code")
                .getNodeValue();
    }

    public String getXMLRouteOfAdministrationFreeText() {
        return getXMLReport().getElementsByTagName("routeCode")
                .item(0)
                .getTextContent();
    }

    public List<String> getXMLRouteOfAdministrationNullFlavorValue(){
        String routeCodeXpath = "//routeCode//originalText/@nullFlavor";
        return E2bFormUtil.getXMLTagValue(getXMLReport(),routeCodeXpath);
    }

    public List<String> getXMLParentRouteOfAdministrationNullFlavorValue(){
        String routeCodeXpath = "//observation//originalText/@nullFlavor";
        return E2bFormUtil.getXMLTagValue(getXMLReport(),routeCodeXpath);
    }

    public String getXMLFormulationFreeText() {
        return getXMLReport().getElementsByTagName("formCode")
                .item(0)
                .getTextContent();
    }
    public String getXMLFormulationCode() {
        return getXMLReport().getElementsByTagName("formCode")
                .item(0)
                .getAttributes().getNamedItem("code").getNodeValue();
    }

    public String getXMLFormulationCodeSystemVersion() {
        return getXMLReport().getElementsByTagName("formCode")
                .item(0)
                .getAttributes().getNamedItem("codeSystemVersion").getNodeValue();
    }

    public String getXMLRouteOfAdministrationParenTCodeSystemValueFreeText() {
        NodeList list = getXMLReport().getElementsByTagName("value");
        for (int i = 0; i < list.getLength(); i++) {
            if( list.item(i).getAttributes().getNamedItem("codeSystem") != null && list.item(i).getAttributes().getNamedItem("codeSystem").getTextContent().contains("2.16.840.1.113883.3.989.2.1.1.14")){
                return list.item(i).getAttributes()
                        .getNamedItem("codeSystemVersion")
                        .getNodeValue();
            }
        }
        return "";
    }

    public String getXMLRouteOfAdministrationParenTCodeFreeText() {
        NodeList list = getXMLReport().getElementsByTagName("value");
        for (int i = 0; i < list.getLength(); i++) {
            if( list.item(i).getAttributes().getNamedItem("codeSystem") != null && list.item(i).getAttributes().getNamedItem("codeSystem").getTextContent().contains("2.16.840.1.113883.3.989.2.1.1.14")){
                return list.item(i).getAttributes()
                        .getNamedItem("code")
                        .getNodeValue();
            }
        }
        return "";
    }

    public  Map<String, String> getXMLCausalitySourceText() {
        NodeList list = getXMLReport().getElementsByTagName("code");
        Map<String, String> test = new HashMap<>();
        for (int i = 0; i < list.getLength(); i++) {
            if( list.item(i).getAttributes().getNamedItem("codeSystem") != null && list.item(i).getAttributes().getNamedItem("codeSystem").getTextContent().contains("2.16.840.1.113883.3.989.5.1.1.5.4")){
                test.put(list.item(i).getAttributes()
                        .getNamedItem("displayName")
                        .getNodeValue(), list.item(i).getAttributes()
                        .getNamedItem("code").getNodeValue());
            }
        }
        return test;
    }

    public String getXMLRouteOfAdministrationParenTCodeEDQM1() {
        NodeList list = getXMLReport().getElementsByTagName("value");
        for (int i = 0; i < list.getLength(); i++) {
            if( list.item(i).getAttributes().getNamedItem("codeSystem") != null && list.item(i).getAttributes().getNamedItem("codeSystem").getTextContent().contains("0.4.0.127.0.16.1.1.2.6")){
                return list.item(i).getAttributes()
                        .getNamedItem("code")
                        .getNodeValue();
            }
        }
        return "";
    }

    public String getXMLRouteOfAdministrationParenTCodeSystemValueEDQM1() {
        NodeList list = getXMLReport().getElementsByTagName("value");
        for (int i = 0; i < list.getLength(); i++) {
            if( list.item(i).getAttributes().getNamedItem("codeSystem") != null && list.item(i).getAttributes().getNamedItem("codeSystem").getTextContent().contains("0.4.0.127.0.16.1.1.2.6")){
                return list.item(i).getAttributes()
                        .getNamedItem("codeSystemVersion")
                        .getNodeValue();
            }
        }
        return "";
    }


    public String getXMLRouteOfAdministrationParentFreeText() {
        NodeList list = getXMLReport().getElementsByTagName("code");
        for (int i = 0; i < list.getLength(); i++) {
            if( list.item(i).getAttributes().getNamedItem("codeSystem") != null && list.item(i).getAttributes().getNamedItem("codeSystem").getTextContent().contains("2.16.840.1.113883.3.989.2.1.1.14")){
                return list.item(i).getTextContent();
            }
        }
        return "";
    }

    public String getXMLRouteOfAdministrationParentFreeTextDifferentCode() {
        NodeList list = getXMLReport().getElementsByTagName("value");
        for (int i = 0; i < list.getLength(); i++) {
            if( list.item(i).getAttributes().getNamedItem("codeSystem") != null && list.item(i).getAttributes().getNamedItem("codeSystem").getTextContent().contains("0.4.0.127.0.16.1.1.2.6")){
                return list.item(i).getTextContent();
            }
        }
        return "";
    }

    public String verifyXMLRouteOfAdministrationFreeTextValue() {
        NodeList list = getXMLReport().getElementsByTagName("value");
        for (int i = 0; i < list.getLength(); i++) {
            if( list.item(i).getAttributes().getNamedItem("codeSystem") != null && list.item(i).getAttributes().getNamedItem("codeSystem").getTextContent().contains("0.4.0.127.0.16.1.1.2.6")){
                return list.item(i).getTextContent();
            }
        }
        return "";
    }


    public boolean verifyIfTextPresent(String tagSection, List<String> text) {
        List<List<String>> section = getListOfElementsInSection(tagSection);
        for (int i = 0; i < section.size(); i++) {
            List<String> littleSection = section.get(i);
            if (littleSection.containsAll(text)) {
                return true;
            }
        }
        return false;
    }
}
package xml.modifyXml;

import data.SystemProperties;
import data.dto.ModifyXmlModelDto;
import org.apache.commons.lang3.RandomStringUtils;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ThreadLocalRandom;

import static data.SystemProperties.*;


public class ModifyXml implements IModifyXml {


    ModifyXmlModelDto modifyXmlModelDto;

    public ModifyXml(ModifyXmlModelDto modifyXmlModelDto) {
        this.modifyXmlModelDto = modifyXmlModelDto;
    }

    public void modifyR3(String filePath) {
        String getFileName = modifyXmlModelDto.getXmlFileName();
        modifyXmlModelDto.setReplacedString(RandomStringUtils.randomAlphabetic(10));

        try {
            File inputFile = new File(filePath);
            DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
            Document doc = docBuilder.parse(inputFile);

            NodeList list = doc.getElementsByTagName("id");

            for (int temp = 0; temp < list.getLength(); temp++) {
                NamedNodeMap attr = list.item(temp).getAttributes();
                Node nodeAttr = attr.getNamedItem("extension");

                if (attr.getNamedItem("extension") != null) {
                    if (attr.getNamedItem("extension").getTextContent().equals("TESTING"))
                        nodeAttr.setTextContent(modifyXmlModelDto.getReplacedString());
                    if (attr.getNamedItem("extension").getTextContent().equals("RECEIVER")
                            || attr.getNamedItem("extension").getTextContent().equals("RECEIVER"))
                        nodeAttr.setTextContent(SystemProperties.getValue("r3_ema_bp_gsk_receiver"));
                    if (attr.getNamedItem("extension").getTextContent().equals("SENDER")
                            || attr.getNamedItem("extension").getTextContent().equals("SENDER"))
                        nodeAttr.setTextContent(SystemProperties.getValue("r3_ema_bp_gsk_sender"));
                }
            }
            File modifiedE2BFilesFolder = new File(RESOURCES_FOLDER_PATH + FILE_SEPERATOR + "E2BAttachments" + FILE_SEPERATOR + environmentName + FILE_SEPERATOR + "ModifiedE2BFiles" );
            if (!modifiedE2BFilesFolder.exists()){
                modifiedE2BFilesFolder.mkdirs();
            }
            modifyXmlModelDto.setModifiedXmlPath(RESOURCES_FOLDER_PATH + FILE_SEPERATOR + "E2BAttachments" + FILE_SEPERATOR + environmentName + FILE_SEPERATOR + "ModifiedE2BFiles" +
                    FILE_SEPERATOR + getFileName + "_" + modifyXmlModelDto.getReplacedString() + ".xml");
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult streamResult = new StreamResult(new File(modifyXmlModelDto.getModifiedXmlPath()));
            transformer.transform(source, streamResult);

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void modifyR2(String filePath) {
        String getFileName = modifyXmlModelDto.getXmlFileName();
        modifyXmlModelDto.setReplacedString(ThreadLocalRandom.current().nextInt(1000000, 9999999) + "_SVT");
        try {

            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
            Document document = documentBuilder.parse(filePath);

            // Get SafetyReport by tag name
            // use item(0) to get the first node with tag name "SafetyReport"
            Node employee = document.getElementsByTagName("ichicsrmessageheader").item(0);

            // loop the SafetyReport node and update SafetyReportID value
            NodeList nodes = employee.getChildNodes();

            for (int i = 0; i < nodes.getLength(); i++) {
                Node element = nodes.item(i);
                if ("messagenumb".equals(element.getNodeName())) {
                    element.setTextContent(modifyXmlModelDto.getReplacedString());
                }
                if ("messagesenderidentifier".equals(element.getNodeName())) {
                    element.setTextContent(SystemProperties.getValue("r2_fda_sender"));
                }
                if ("messagereceiveridentifier".equals(element.getNodeName())) {
                    element.setTextContent(SystemProperties.getValue("r2_fda_receiver"));
                }
            }
            Node senderNode = document.getElementsByTagName("sender").item(0);
            NodeList senderChildNodes = senderNode.getChildNodes();

            for (int i = 0; i < senderChildNodes.getLength(); i++) {
                Node senderChildNode = senderChildNodes.item(i);
                if ("senderorganization".equals(senderChildNode.getNodeName())) {
                    senderChildNode.setTextContent(SystemProperties.getValue("r2_fda_sender"));
                }
            }

            Node receiverNode = document.getElementsByTagName("receiver").item(0);
            NodeList receiverChildNodes = receiverNode.getChildNodes();

            for (int i = 0; i < receiverChildNodes.getLength(); i++) {
                Node receiverChildNode = receiverChildNodes.item(i);
                if ("receiverorganization".equals(receiverChildNode.getNodeName())) {
                    receiverChildNode.setTextContent(SystemProperties.getValue("r2_fda_receiver"));
                }
            }

            // write the DOM object to the file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource domSource = new DOMSource(document);
            File modifiedE2BFilesFolder = new File(RESOURCES_FOLDER_PATH + FILE_SEPERATOR + "E2BAttachments" + FILE_SEPERATOR + environmentName + FILE_SEPERATOR + "ModifiedE2BFiles" );
            if (!modifiedE2BFilesFolder.exists()){
                modifiedE2BFilesFolder.mkdirs();
            }
            modifyXmlModelDto.setModifiedXmlPath(RESOURCES_FOLDER_PATH + FILE_SEPERATOR + "E2BAttachments" + FILE_SEPERATOR + environmentName + FILE_SEPERATOR + "ModifiedE2BFiles" +
                    FILE_SEPERATOR + getFileName + "_" + modifyXmlModelDto.getReplacedString() + ".xml");
            StreamResult streamResult = new StreamResult(new File(modifyXmlModelDto.getModifiedXmlPath()));
            transformer.transform(domSource, streamResult);
        } catch (ParserConfigurationException pce) {
            pce.printStackTrace();
        } catch (TransformerException tfe) {
            tfe.printStackTrace();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        } catch (SAXException sae) {
            sae.printStackTrace();
        }
    }

    public void modifyR2E2BEmail(String filePath) {
        String getFileName = modifyXmlModelDto.getXmlFileName();
        modifyXmlModelDto.setReplacedString(ThreadLocalRandom.current().nextInt(1000000, 9999999) + "_SVT");
        try {

            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
            Document document = documentBuilder.parse(filePath);

            // Get SafetyReport by tag name
            // use item(0) to get the first node with tag name "SafetyReport"
            Node employee = document.getElementsByTagName("ichicsrmessageheader").item(0);

            // loop the SafetyReport node and update SafetyReportID value
            NodeList nodes = employee.getChildNodes();

            for (int i = 0; i < nodes.getLength(); i++) {
                Node element = nodes.item(i);
                if ("messagenumb".equals(element.getNodeName())) {
                    element.setTextContent(modifyXmlModelDto.getReplacedString());
                }
                if ("messagesenderidentifier".equals(element.getNodeName())) {
                    element.setTextContent(SystemProperties.getValue("r2_fda_sender_Email"));
                }
                if ("messagereceiveridentifier".equals(element.getNodeName())) {
                    element.setTextContent(SystemProperties.getValue("r2_fda_receiver_Email"));
                }
            }
//            Node senderNode = document.getElementsByTagName("sender").item(0);
//            NodeList senderChildNodes = senderNode.getChildNodes();

//            for (int i = 0; i < senderChildNodes.getLength(); i++) {
//                Node senderChildNode = senderChildNodes.item(i);
//                if ("senderorganization".equals(senderChildNode.getNodeName())) {
//                    senderChildNode.setTextContent(SystemProperties.getValue("r2_fda_sender_Email"));
//                }
//            }

//            Node receiverNode = document.getElementsByTagName("receiver").item(0);
//            NodeList receiverChildNodes = receiverNode.getChildNodes();
//
//            for (int i = 0; i < receiverChildNodes.getLength(); i++) {
//                Node receiverChildNode = receiverChildNodes.item(i);
//                if ("receiverorganization".equals(receiverChildNode.getNodeName())) {
//                    receiverChildNode.setTextContent(SystemProperties.getValue("r2_fda_receiver_Email"));
//                }
//            }

            // write the DOM object to the file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource domSource = new DOMSource(document);
            File modifiedE2BFilesFolder = new File(RESOURCES_FOLDER_PATH + FILE_SEPERATOR + "E2BAttachments" + FILE_SEPERATOR + environmentName + FILE_SEPERATOR + "ModifiedE2BFiles" );
            if (!modifiedE2BFilesFolder.exists()){
                modifiedE2BFilesFolder.mkdirs();
            }
            modifyXmlModelDto.setModifiedXmlPath(RESOURCES_FOLDER_PATH + FILE_SEPERATOR + "E2BAttachments" + FILE_SEPERATOR + environmentName + FILE_SEPERATOR + "ModifiedE2BFiles" +
                    FILE_SEPERATOR + getFileName + "_" + modifyXmlModelDto.getReplacedString() + ".xml");
            StreamResult streamResult = new StreamResult(new File(modifyXmlModelDto.getModifiedXmlPath()));
            transformer.transform(domSource, streamResult);
        } catch (ParserConfigurationException pce) {
            pce.printStackTrace();
        } catch (TransformerException tfe) {
            tfe.printStackTrace();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        } catch (SAXException sae) {
            sae.printStackTrace();
        }
    }

    public void modifyR2PVI(String filePath) {
        String getFileName = modifyXmlModelDto.getXmlFileName();
        modifyXmlModelDto.setReplacedString(ThreadLocalRandom.current().nextInt(1000000, 9999999) + "_SVT");
        try {

            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
            Document document = documentBuilder.parse(filePath);

            // Get SafetyReport by tag name
            // use item(0) to get the first node with tag name "SafetyReport"
            Node employee = document.getElementsByTagName("ichicsrmessageheader").item(0);

            // loop the SafetyReport node and update SafetyReportID value
            NodeList nodes = employee.getChildNodes();

            for (int i = 0; i < nodes.getLength(); i++) {
                Node element = nodes.item(i);
                if ("messagenumb".equals(element.getNodeName())) {
                    element.setTextContent(modifyXmlModelDto.getReplacedString());
                }
                if ("messagesenderidentifier".equals(element.getNodeName())) {
                    element.setTextContent(SystemProperties.getValue("r2_pvi_sender"));
                }
                if ("messagereceiveridentifier".equals(element.getNodeName())) {
                    element.setTextContent(SystemProperties.getValue("r2_pvi_receiver"));
                }
            }
            Node senderNode = document.getElementsByTagName("sender").item(0);
            NodeList senderChildNodes = senderNode.getChildNodes();

            for (int i = 0; i < senderChildNodes.getLength(); i++) {
                Node senderChildNode = senderChildNodes.item(i);
                if ("senderorganization".equals(senderChildNode.getNodeName())) {
                    senderChildNode.setTextContent(SystemProperties.getValue("r2_pvi_sender"));
                }
            }

            Node receiverNode = document.getElementsByTagName("receiver").item(0);
            NodeList receiverChildNodes = receiverNode.getChildNodes();

            for (int i = 0; i < receiverChildNodes.getLength(); i++) {
                Node receiverChildNode = receiverChildNodes.item(i);
                if ("receiverorganization".equals(receiverChildNode.getNodeName())) {
                    receiverChildNode.setTextContent(SystemProperties.getValue("r2_pvi_receiver"));
                }
            }

            // write the DOM object to the file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource domSource = new DOMSource(document);
            File modifiedE2BFilesFolder = new File(RESOURCES_FOLDER_PATH + FILE_SEPERATOR + "E2BAttachments" + FILE_SEPERATOR + environmentName + FILE_SEPERATOR + "ModifiedE2BFiles");
            if (!modifiedE2BFilesFolder.exists()) {
                modifiedE2BFilesFolder.mkdirs();
            }
            modifyXmlModelDto.setModifiedXmlPath(RESOURCES_FOLDER_PATH + FILE_SEPERATOR + "E2BAttachments" + FILE_SEPERATOR + environmentName + FILE_SEPERATOR + "ModifiedE2BFiles" +
                    FILE_SEPERATOR + getFileName + "_" + modifyXmlModelDto.getReplacedString() + ".xml");
            StreamResult streamResult = new StreamResult(new File(modifyXmlModelDto.getModifiedXmlPath()));
            transformer.transform(domSource, streamResult);
        } catch (ParserConfigurationException pce) {
            pce.printStackTrace();
        } catch (TransformerException tfe) {
            tfe.printStackTrace();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        } catch (SAXException sae) {
            sae.printStackTrace();
        }
    }
}

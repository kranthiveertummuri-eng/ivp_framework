package utils;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Parser;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GetXmlTagValue implements IGetXmlTagValue {
    String tagValue = null;

    @Override
    public String getXmlTagValue(File file, String tagToFetch) {
        Reader fileReader = null;
        String xml2String = null;
        try {
            fileReader = new FileReader(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        BufferedReader bufReader = new BufferedReader(fileReader);

        StringBuilder sb = new StringBuilder();
        String line = null;
        try {
            line = bufReader.readLine();
            while( line != null) {
                sb.append(line).append("\n");
                line = bufReader.readLine();
            }
            xml2String = sb.toString();
            bufReader.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if (!(xml2String.isEmpty()) && !(tagToFetch.isEmpty())) {
            Document doc = Jsoup.parse(xml2String, "", Parser.xmlParser());
            tagValue= doc.select(tagToFetch).text();
        }
        return tagValue;
    }

    @Override
    public String getXmlTagValue(String xmlString, String tagToFetch) {
        if (!(xmlString.isEmpty()) && !(tagToFetch.isEmpty())) {
            Document doc = Jsoup.parse(xmlString, "", Parser.xmlParser());
            tagValue= doc.select(tagToFetch).text();
        }
    return tagValue;
    }

    @Override
    public String getXmlTagValue(String xmlString, String parentElement, int elementIndex, String attributeName) {
        if (!(xmlString.isEmpty()) && !(attributeName.isEmpty()) && !(parentElement.isEmpty())) {
            Document doc = Jsoup.parse(xmlString, "", Parser.xmlParser());
            tagValue = doc.getElementsByTag(parentElement).get(elementIndex).attr(attributeName);
        }
        return tagValue;
    }

    @Override
    public List<String> getAllXmlTags(String xmlString, String tagToFetch) {
        List<String> tags = new ArrayList<>();
        if (!(xmlString.isEmpty()) && !(tagToFetch.isEmpty())) {
            Document doc = Jsoup.parse(xmlString, "", Parser.xmlParser());
            for (Element ele :
                    doc.getElementsByTag(tagToFetch)) {
                tags.add(ele.text());
            }
        }
        return tags;
    }

    @Override
    public String getXmlAsString(File file) {
        Reader fileReader = null;
        String xml2String = null;
        try {
            fileReader = new FileReader(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        BufferedReader bufReader = new BufferedReader(fileReader);

        StringBuilder sb = new StringBuilder();
        String line = null;
        try {
            line = bufReader.readLine();
            while( line != null) {
                sb.append(line).append("\n");
                line = bufReader.readLine();
            }
            xml2String = sb.toString();
            bufReader.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return xml2String;
    }
}

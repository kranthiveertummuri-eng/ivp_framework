package utils;

import java.io.File;
import java.util.List;

public interface IGetXmlTagValue
{
    String getXmlTagValue(File file, String tagToFetch);
    String getXmlTagValue(String xmlString, String tagToFetch);

    String getXmlTagValue(String xmlString, String parentElement, int elementIndex, String attributeName);

    List<String> getAllXmlTags(String xmlString, String tagToFetch);

    String getXmlAsString(File file);
}

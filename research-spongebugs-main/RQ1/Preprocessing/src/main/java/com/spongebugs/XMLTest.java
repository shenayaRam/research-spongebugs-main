package com.sorald;
import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class XMLTest {

    public static void main(String[] args) throws ParserConfigurationException, TransformerException {

        DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder docBuilder = docFactory.newDocumentBuilder();

        Document doc = docBuilder.newDocument();

        Element element = doc.createElementNS("http://www.myschema.com", "documentObject");
        doc.appendChild(element);

        Element element1 = doc.createElement("element1");
        element.appendChild(element1);

        element1.appendChild(doc.createTextNode("foo"));
        Attr attr = doc.createAttribute("attr1");
        attr.setValue("value");
        element1.setAttributeNode(attr);

        element.appendChild(element1);

        // write the content into xml file
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(new File("testfile.xml"));
        transformer.transform(source, result);
        System.out.println("File saved!");
    }
}


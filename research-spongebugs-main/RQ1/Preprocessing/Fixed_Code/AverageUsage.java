package com.sorald;

import java.io.IOException;
import java.util.Calendar;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class AverageUsage {

    public static void main(String[] args) {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        secureDocumentBuilderFactory(factory);

        DocumentBuilder builder;
        Document doc;
        int usageSum = 0;
        int usageCount = 0;

        Calendar threeMonthsBefore = Calendar.getInstance();
        threeMonthsBefore.add(Calendar.MONTH, -3);

        try {
            builder = factory.newDocumentBuilder();
            doc = builder.parse("src/data.xml");

            XPathFactory xpathFactory = XPathFactory.newInstance();
            XPath xpath = xpathFactory.newXPath();
            XPathExpression expr = xpath.compile("/USAGE_LIST/TOTAL");
            NodeList nodes = (NodeList) expr.evaluate(doc, XPathConstants.NODESET);

            for (int i = 0; i < nodes.getLength(); i++) {
                Element total = (Element) nodes.item(i);

                Element year = (Element) total.getElementsByTagName("YEAR").item(0);
                Element month = (Element) total.getElementsByTagName("MONTH").item(0);
                Element usage = (Element) total.getElementsByTagName("USAGE").item(0);

                int yearValue = Integer.parseInt(year.getTextContent());
                int monthValue = Integer.parseInt(month.getTextContent());
                int usageValue = Integer.parseInt(usage.getTextContent());

                Calendar cal = Calendar.getInstance();
                cal.set(Calendar.HOUR_OF_DAY, 0);
                cal.clear(Calendar.MINUTE);
                cal.clear(Calendar.SECOND);
                cal.clear(Calendar.MILLISECOND);
                cal.clear(Calendar.DATE);

                cal.set(Calendar.YEAR, yearValue);
                cal.set(Calendar.MONTH, monthValue);

                if (cal.after(threeMonthsBefore)) {
                    usageSum += usageValue;
                    usageCount++;
                }
            }

            if (usageCount > 0) {
                double average = usageSum / (double) usageCount;
                System.out.println("Average usage in past 3 months is: " + average);
            } else {
                System.out.println("There were no usage in past 3 months.");
            }

        } catch (ParserConfigurationException | SAXException | IOException | XPathExpressionException e) {
            e.printStackTrace();
        }
    }

    private static void secureDocumentBuilderFactory(DocumentBuilderFactory factory) {
        try {
            factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            factory.setXIncludeAware(false);
            factory.setExpandEntityReferences(false);
            factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
            factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
        } catch (ParserConfigurationException | IllegalArgumentException e) {
            throw new IllegalStateException("Failed to securely configure XML parser", e);
        }
    }
}
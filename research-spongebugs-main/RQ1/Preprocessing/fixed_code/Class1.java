<start issue>Disable access to external entities in XML parsing. (VULNERABILITY, critical)</start issue>

DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
DocumentBuilder db = null;
Document doc = null;
Document doc2 = null;
{
    try {
        db = dbf.newDocumentBuilder();
        doc = db.parse(new File("C:\\Users\\mkar\\workspace\\techassignment - new\\src\\com\\techassignment\\1st.xml"));
        doc2 = db.parse(new File("C:\\Users\\mkar\\workspace\\techassignment - new\\src\\com\\techassignment\\2nd.xml"));
        NodeList ndListFirstFile = doc.getElementsByTagName("person");

        Node nodeSalary = doc.importNode(doc2.getElementsByTagName("salary").item(0), true);
        Node nodePension = doc.importNode(doc2.getElementsByTagName("pension").item(0), true);
        Node nodeSalary1 = doc.importNode(doc2.getElementsByTagName("salary").item(1), true);
        Node nodePension1 = doc.importNode(doc2.getElementsByTagName("pension").item(1), true);

        ndListFirstFile.item(0).appendChild(nodeSalary);
        ndListFirstFile.item(0).appendChild(nodePension);
        ndListFirstFile.item(1).appendChild(nodeSalary1);
        ndListFirstFile.item(1).appendChild(nodePension1);

          TransformerFactory tFactory = TransformerFactory.newInstance();
          Transformer transformer = tFactory.newTransformer();
          transformer.setOutputProperty(OutputKeys.INDENT, "yes");  

          DOMSource source = new DOMSource(doc);
          StreamResult result = new StreamResult(new StringWriter());
              transformer.transform(source, result); 
              String xmlOutput = result.getWriter().toString();
              writer.close();
              System.out.println("XML Merged");
          } catch (TransformerException e4) {
              e4.printStackTrace();
          }
    } catch (ParserConfigurationException e1) {
        // TODO Auto-generated catch block
        e1.printStackTrace();
    } catch (SAXException e2) {
        // TODO Auto-generated catch block
        e2.printStackTrace();
    } catch (IOException e3) {
        // TODO Auto-generated catch block
        e3.printStackTrace();
    }
}
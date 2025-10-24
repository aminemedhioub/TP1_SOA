package org.example;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import org.xml.sax.SAXException;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String xmlPath = "src/main/resources/TP1.xml";
        String xsdPath = "src/main/resources/TP1.xsd";
        if (!validateXMLSchema(xsdPath, xmlPath)) {
            System.out.println("XML non valide");
            return;
        }
        System.out.println("XML valide");
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(new File(xmlPath));
            XPath xpath = XPathFactory.newInstance().newXPath();
            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.println("\nSaisir votre requête XPath ('exit' pour quitter) :");
                String query = scanner.nextLine();
                if (query.equalsIgnoreCase("exit")) break;
                NodeList result = (NodeList) xpath.compile(query).evaluate(document, XPathConstants.NODESET);
                System.out.println("Résultat pour : " + query);
                if (result.getLength() == 0) {
                    System.out.println("Aucun résultat trouvé.");
                } else {
                    for (int i = 0; i < result.getLength(); i++) {
                        System.out.println("- " + result.item(i).getNodeValue());
                    }
                }
            }
            scanner.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static boolean validateXMLSchema(String xsdPath, String xmlPath) {
        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new File(xsdPath));
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new File(xmlPath)));
            return true;
        } catch (IOException | SAXException e) {
            System.out.println("Erreur : " + e.getMessage());
            return false;
        }
    }
}

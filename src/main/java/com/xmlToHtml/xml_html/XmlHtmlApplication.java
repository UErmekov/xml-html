package com.xmlToHtml.xml_html;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class XmlHtmlApplication {

    public static void main(String[] args) throws JAXBException {
        SpringApplication.run(XmlHtmlApplication.class, args);

        Book book = new Book("b1", "Effective Java", "Joshua Bloch", 2018);

        JAXBContext context = JAXBContext.newInstance(Book.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        marshaller.marshal(book, System.out);

    }
}

package com.xmlToHtml.xml_html;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;


@XmlRootElement(name = "book")
@XmlAccessorType(XmlAccessType.FIELD)
@Data
public class Book {

    @XmlAttribute
    private String id;

    private String title;
    private String author;

    private int year;

    public Book() {
    }

    public Book(String id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }
}

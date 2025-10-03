package com.xmlToHtml.xml_html;

import net.sf.saxon.s9api.*;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.xml.transform.stream.StreamSource;
import java.io.InputStream;
import java.io.StringWriter;

@RestController
public class CatalogController {
    private final Processor proc = new Processor(false);
    private final XsltExecutable exec;

    public CatalogController() throws SaxonApiException {
        try (InputStream xsl = getClass().getResourceAsStream("/xslt/books.xsl")) {
            if (xsl == null) throw new IllegalStateException("Не найден /xslt/books.xsl");
            XsltCompiler compiler = proc.newXsltCompiler();
            this.exec = compiler.compile(new StreamSource(xsl, getClass().getResource("/xslt/books.xsl").toString()));
        } catch (Exception e) {
            throw new SaxonApiException("Ошибка компиляции XSL", e);
        }
    }

    @GetMapping(value = "/catalog", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> catalog() throws Exception {
        try (InputStream xml = getClass().getResourceAsStream("/xslt/books.xml")) {
            if (xml == null) throw new IllegalStateException("Не найден /xslt/books.xml");

            XsltTransformer trans = exec.load();
            trans.setSource(new StreamSource(xml, getClass().getResource("/xslt/books.xml").toString()));

            StringWriter sw = new StringWriter();
            Serializer out = proc.newSerializer(sw);
            out.setOutputProperty(Serializer.Property.METHOD, "html");
            out.setOutputProperty(Serializer.Property.INDENT, "yes");

            trans.setDestination(out);
            trans.transform();

            return ResponseEntity.ok(sw.toString());
        }
    }
}


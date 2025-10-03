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
public class FootballController {
    private final Processor proc = new Processor(false);
    private final XsltExecutable exec;

    public FootballController() throws SaxonApiException {
        try (InputStream xsl = getClass().getResourceAsStream("/xslt/football.xsl")) {
            if (xsl == null) throw new IllegalStateException("Не найден /xslt/football.xsl");
            XsltCompiler compiler = proc.newXsltCompiler();
            this.exec = compiler.compile(new StreamSource(xsl, getClass().getResource("/xslt/football.xsl").toString()));
        } catch (Exception e) {
            throw new SaxonApiException("Ошибка компиляции XSL", e);
        }
    }

    @GetMapping(value = "/football", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> football() throws Exception {
        try (InputStream xml = getClass().getResourceAsStream("/xslt/football.xml")) {
            if (xml == null) throw new IllegalStateException("Не найден /xslt/football.xml");

            XsltTransformer trans = exec.load();
            trans.setSource(new StreamSource(xml, getClass().getResource("/xslt/football.xml").toString()));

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

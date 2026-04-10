package org.apache.poi.dev;

import A.B2;
import A.P;
import A3.H2;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintStream;
import java.util.Properties;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes7.dex */
public class RecordGenerator {
    private static void generateRecords(String str, String str2, String str3, String str4) throws Exception {
        File file = new File(str);
        int i10 = 0;
        int i11 = 0;
        while (i11 < file.listFiles().length) {
            File file2 = file.listFiles()[i11];
            if (file2.isFile() && (file2.getName().endsWith("_record.xml") || file2.getName().endsWith("_type.xml"))) {
                Element documentElement = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file2).getDocumentElement();
                String nodeValue = documentElement.getElementsByTagName("extends").item(i10).getFirstChild().getNodeValue();
                String nodeValue2 = documentElement.getElementsByTagName("suffix").item(i10).getFirstChild().getNodeValue();
                String nodeValue3 = documentElement.getAttributes().getNamedItem("name").getNodeValue();
                String strReplace = documentElement.getAttributes().getNamedItem("package").getNodeValue().replace(NameUtil.PERIOD, '/');
                String strG = B2.g(str3, "/", strReplace);
                new File(strG).mkdirs();
                String str5 = strG + "/" + nodeValue3 + nodeValue2 + ".java";
                File file3 = new File(str5);
                StringBuilder sbI = H2.i(str2, "/");
                sbI.append(nodeValue.toLowerCase());
                sbI.append(".xsl");
                transform(file2, file3, new File(sbI.toString()));
                PrintStream printStream = System.out;
                printStream.println("Generated " + nodeValue2 + ": " + str5);
                String strF = P.f(new StringBuilder(), str4, "/", strReplace);
                new File(strF).mkdirs();
                String str6 = strF + "/Test" + nodeValue3 + nodeValue2 + ".java";
                if (H2.l(str6)) {
                    printStream.println("Skipped test generation: " + str6);
                } else {
                    StringBuilder sbI2 = H2.i(str2, "/");
                    sbI2.append(nodeValue.toLowerCase());
                    sbI2.append("_test.xsl");
                    transform(file2, new File(str6), new File(sbI2.toString()));
                    printStream.println("Generated test: " + str6);
                }
            }
            i11++;
            i10 = 0;
        }
    }

    public static void main(String[] strArr) throws Exception {
        Class.forName("org.apache.poi.generator.FieldIterator");
        if (strArr.length == 4) {
            generateRecords(strArr[0], strArr[1], strArr[2], strArr[3]);
            return;
        }
        PrintStream printStream = System.out;
        printStream.println("Usage:");
        printStream.println("  java org.apache.poi.hssf.util.RecordGenerator RECORD_DEFINTIONS RECORD_STYLES DEST_SRC_PATH TEST_SRC_PATH");
    }

    private static void transform(File file, File file2, File file3) throws TransformerException, FileNotFoundException {
        try {
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer(new StreamSource(new FileReader(file3)));
            Properties properties = new Properties();
            properties.setProperty("method", "text");
            transformerNewTransformer.setOutputProperties(properties);
            transformerNewTransformer.transform(new StreamSource(file), new StreamResult(file2));
        } catch (TransformerException e) {
            System.err.println("Error compiling XSL style sheet " + file3);
            throw e;
        }
    }
}

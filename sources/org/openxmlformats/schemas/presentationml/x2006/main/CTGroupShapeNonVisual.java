package org.openxmlformats.schemas.presentationml.x2006.main;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualGroupDrawingShapeProps;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface CTGroupShapeNonVisual extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTGroupShapeNonVisual.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctgroupshapenonvisual3e44type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTGroupShapeNonVisual newInstance() {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().newInstance(CTGroupShapeNonVisual.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTGroupShapeNonVisual.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTGroupShapeNonVisual parse(File file) throws XmlException, IOException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(file, CTGroupShapeNonVisual.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTGroupShapeNonVisual newInstance(XmlOptions xmlOptions) {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().newInstance(CTGroupShapeNonVisual.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTGroupShapeNonVisual.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTGroupShapeNonVisual parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(file, CTGroupShapeNonVisual.type, xmlOptions);
        }

        public static CTGroupShapeNonVisual parse(InputStream inputStream) throws XmlException, IOException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(inputStream, CTGroupShapeNonVisual.type, (XmlOptions) null);
        }

        public static CTGroupShapeNonVisual parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(inputStream, CTGroupShapeNonVisual.type, xmlOptions);
        }

        public static CTGroupShapeNonVisual parse(Reader reader) throws XmlException, IOException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(reader, CTGroupShapeNonVisual.type, (XmlOptions) null);
        }

        public static CTGroupShapeNonVisual parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(reader, CTGroupShapeNonVisual.type, xmlOptions);
        }

        public static CTGroupShapeNonVisual parse(String str) throws XmlException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(str, CTGroupShapeNonVisual.type, (XmlOptions) null);
        }

        public static CTGroupShapeNonVisual parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(str, CTGroupShapeNonVisual.type, xmlOptions);
        }

        public static CTGroupShapeNonVisual parse(URL url) throws XmlException, IOException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(url, CTGroupShapeNonVisual.type, (XmlOptions) null);
        }

        public static CTGroupShapeNonVisual parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(url, CTGroupShapeNonVisual.type, xmlOptions);
        }

        public static CTGroupShapeNonVisual parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTGroupShapeNonVisual.type, (XmlOptions) null);
        }

        public static CTGroupShapeNonVisual parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTGroupShapeNonVisual.type, xmlOptions);
        }

        public static CTGroupShapeNonVisual parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTGroupShapeNonVisual.type, (XmlOptions) null);
        }

        public static CTGroupShapeNonVisual parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTGroupShapeNonVisual.type, xmlOptions);
        }

        public static CTGroupShapeNonVisual parse(Node node) throws XmlException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(node, CTGroupShapeNonVisual.type, (XmlOptions) null);
        }

        public static CTGroupShapeNonVisual parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTGroupShapeNonVisual) XmlBeans.getContextTypeLoader().parse(node, CTGroupShapeNonVisual.type, xmlOptions);
        }
    }

    CTNonVisualGroupDrawingShapeProps addNewCNvGrpSpPr();

    CTNonVisualDrawingProps addNewCNvPr();

    CTApplicationNonVisualDrawingProps addNewNvPr();

    CTNonVisualGroupDrawingShapeProps getCNvGrpSpPr();

    CTNonVisualDrawingProps getCNvPr();

    CTApplicationNonVisualDrawingProps getNvPr();

    void setCNvGrpSpPr(CTNonVisualGroupDrawingShapeProps cTNonVisualGroupDrawingShapeProps);

    void setCNvPr(CTNonVisualDrawingProps cTNonVisualDrawingProps);

    void setNvPr(CTApplicationNonVisualDrawingProps cTApplicationNonVisualDrawingProps);
}

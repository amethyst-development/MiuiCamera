package org.openxmlformats.schemas.drawingml.x2006.main;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface CTFillStyleList extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTFillStyleList.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctfillstylelist959dtype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTFillStyleList newInstance() {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().newInstance(CTFillStyleList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTFillStyleList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTFillStyleList parse(File file) throws XmlException, IOException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(file, CTFillStyleList.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTFillStyleList newInstance(XmlOptions xmlOptions) {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().newInstance(CTFillStyleList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTFillStyleList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTFillStyleList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(file, CTFillStyleList.type, xmlOptions);
        }

        public static CTFillStyleList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(inputStream, CTFillStyleList.type, (XmlOptions) null);
        }

        public static CTFillStyleList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(inputStream, CTFillStyleList.type, xmlOptions);
        }

        public static CTFillStyleList parse(Reader reader) throws XmlException, IOException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(reader, CTFillStyleList.type, (XmlOptions) null);
        }

        public static CTFillStyleList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(reader, CTFillStyleList.type, xmlOptions);
        }

        public static CTFillStyleList parse(String str) throws XmlException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(str, CTFillStyleList.type, (XmlOptions) null);
        }

        public static CTFillStyleList parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(str, CTFillStyleList.type, xmlOptions);
        }

        public static CTFillStyleList parse(URL url) throws XmlException, IOException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(url, CTFillStyleList.type, (XmlOptions) null);
        }

        public static CTFillStyleList parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(url, CTFillStyleList.type, xmlOptions);
        }

        public static CTFillStyleList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTFillStyleList.type, (XmlOptions) null);
        }

        public static CTFillStyleList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTFillStyleList.type, xmlOptions);
        }

        public static CTFillStyleList parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTFillStyleList.type, (XmlOptions) null);
        }

        public static CTFillStyleList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTFillStyleList.type, xmlOptions);
        }

        public static CTFillStyleList parse(Node node) throws XmlException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(node, CTFillStyleList.type, (XmlOptions) null);
        }

        public static CTFillStyleList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTFillStyleList) XmlBeans.getContextTypeLoader().parse(node, CTFillStyleList.type, xmlOptions);
        }
    }

    CTBlipFillProperties addNewBlipFill();

    CTGradientFillProperties addNewGradFill();

    CTGroupFillProperties addNewGrpFill();

    CTNoFillProperties addNewNoFill();

    CTPatternFillProperties addNewPattFill();

    CTSolidColorFillProperties addNewSolidFill();

    CTBlipFillProperties getBlipFillArray(int i10);

    CTBlipFillProperties[] getBlipFillArray();

    List<CTBlipFillProperties> getBlipFillList();

    CTGradientFillProperties getGradFillArray(int i10);

    CTGradientFillProperties[] getGradFillArray();

    List<CTGradientFillProperties> getGradFillList();

    CTGroupFillProperties getGrpFillArray(int i10);

    CTGroupFillProperties[] getGrpFillArray();

    List<CTGroupFillProperties> getGrpFillList();

    CTNoFillProperties getNoFillArray(int i10);

    CTNoFillProperties[] getNoFillArray();

    List<CTNoFillProperties> getNoFillList();

    CTPatternFillProperties getPattFillArray(int i10);

    CTPatternFillProperties[] getPattFillArray();

    List<CTPatternFillProperties> getPattFillList();

    CTSolidColorFillProperties getSolidFillArray(int i10);

    CTSolidColorFillProperties[] getSolidFillArray();

    List<CTSolidColorFillProperties> getSolidFillList();

    CTBlipFillProperties insertNewBlipFill(int i10);

    CTGradientFillProperties insertNewGradFill(int i10);

    CTGroupFillProperties insertNewGrpFill(int i10);

    CTNoFillProperties insertNewNoFill(int i10);

    CTPatternFillProperties insertNewPattFill(int i10);

    CTSolidColorFillProperties insertNewSolidFill(int i10);

    void removeBlipFill(int i10);

    void removeGradFill(int i10);

    void removeGrpFill(int i10);

    void removeNoFill(int i10);

    void removePattFill(int i10);

    void removeSolidFill(int i10);

    void setBlipFillArray(int i10, CTBlipFillProperties cTBlipFillProperties);

    void setBlipFillArray(CTBlipFillProperties[] cTBlipFillPropertiesArr);

    void setGradFillArray(int i10, CTGradientFillProperties cTGradientFillProperties);

    void setGradFillArray(CTGradientFillProperties[] cTGradientFillPropertiesArr);

    void setGrpFillArray(int i10, CTGroupFillProperties cTGroupFillProperties);

    void setGrpFillArray(CTGroupFillProperties[] cTGroupFillPropertiesArr);

    void setNoFillArray(int i10, CTNoFillProperties cTNoFillProperties);

    void setNoFillArray(CTNoFillProperties[] cTNoFillPropertiesArr);

    void setPattFillArray(int i10, CTPatternFillProperties cTPatternFillProperties);

    void setPattFillArray(CTPatternFillProperties[] cTPatternFillPropertiesArr);

    void setSolidFillArray(int i10, CTSolidColorFillProperties cTSolidColorFillProperties);

    void setSolidFillArray(CTSolidColorFillProperties[] cTSolidColorFillPropertiesArr);

    int sizeOfBlipFillArray();

    int sizeOfGradFillArray();

    int sizeOfGrpFillArray();

    int sizeOfNoFillArray();

    int sizeOfPattFillArray();

    int sizeOfSolidFillArray();
}

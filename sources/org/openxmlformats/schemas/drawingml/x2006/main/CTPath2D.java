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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.STPathFillMode;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface CTPath2D extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTPath2D.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctpath2d73d2type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTPath2D newInstance() {
            return (CTPath2D) XmlBeans.getContextTypeLoader().newInstance(CTPath2D.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTPath2D.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTPath2D parse(File file) throws XmlException, IOException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(file, CTPath2D.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTPath2D newInstance(XmlOptions xmlOptions) {
            return (CTPath2D) XmlBeans.getContextTypeLoader().newInstance(CTPath2D.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTPath2D.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTPath2D parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(file, CTPath2D.type, xmlOptions);
        }

        public static CTPath2D parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(inputStream, CTPath2D.type, (XmlOptions) null);
        }

        public static CTPath2D parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(inputStream, CTPath2D.type, xmlOptions);
        }

        public static CTPath2D parse(Reader reader) throws XmlException, IOException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(reader, CTPath2D.type, (XmlOptions) null);
        }

        public static CTPath2D parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(reader, CTPath2D.type, xmlOptions);
        }

        public static CTPath2D parse(String str) throws XmlException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(str, CTPath2D.type, (XmlOptions) null);
        }

        public static CTPath2D parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(str, CTPath2D.type, xmlOptions);
        }

        public static CTPath2D parse(URL url) throws XmlException, IOException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(url, CTPath2D.type, (XmlOptions) null);
        }

        public static CTPath2D parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(url, CTPath2D.type, xmlOptions);
        }

        public static CTPath2D parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTPath2D.type, (XmlOptions) null);
        }

        public static CTPath2D parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTPath2D.type, xmlOptions);
        }

        public static CTPath2D parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTPath2D.type, (XmlOptions) null);
        }

        public static CTPath2D parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTPath2D.type, xmlOptions);
        }

        public static CTPath2D parse(Node node) throws XmlException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(node, CTPath2D.type, (XmlOptions) null);
        }

        public static CTPath2D parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPath2D) XmlBeans.getContextTypeLoader().parse(node, CTPath2D.type, xmlOptions);
        }
    }

    CTPath2DArcTo addNewArcTo();

    CTPath2DClose addNewClose();

    CTPath2DCubicBezierTo addNewCubicBezTo();

    CTPath2DLineTo addNewLnTo();

    CTPath2DMoveTo addNewMoveTo();

    CTPath2DQuadBezierTo addNewQuadBezTo();

    CTPath2DArcTo getArcToArray(int i10);

    CTPath2DArcTo[] getArcToArray();

    List<CTPath2DArcTo> getArcToList();

    CTPath2DClose getCloseArray(int i10);

    CTPath2DClose[] getCloseArray();

    List<CTPath2DClose> getCloseList();

    CTPath2DCubicBezierTo getCubicBezToArray(int i10);

    CTPath2DCubicBezierTo[] getCubicBezToArray();

    List<CTPath2DCubicBezierTo> getCubicBezToList();

    boolean getExtrusionOk();

    STPathFillMode.Enum getFill();

    long getH();

    CTPath2DLineTo getLnToArray(int i10);

    CTPath2DLineTo[] getLnToArray();

    List<CTPath2DLineTo> getLnToList();

    CTPath2DMoveTo getMoveToArray(int i10);

    CTPath2DMoveTo[] getMoveToArray();

    List<CTPath2DMoveTo> getMoveToList();

    CTPath2DQuadBezierTo getQuadBezToArray(int i10);

    CTPath2DQuadBezierTo[] getQuadBezToArray();

    List<CTPath2DQuadBezierTo> getQuadBezToList();

    boolean getStroke();

    long getW();

    CTPath2DArcTo insertNewArcTo(int i10);

    CTPath2DClose insertNewClose(int i10);

    CTPath2DCubicBezierTo insertNewCubicBezTo(int i10);

    CTPath2DLineTo insertNewLnTo(int i10);

    CTPath2DMoveTo insertNewMoveTo(int i10);

    CTPath2DQuadBezierTo insertNewQuadBezTo(int i10);

    boolean isSetExtrusionOk();

    boolean isSetFill();

    boolean isSetH();

    boolean isSetStroke();

    boolean isSetW();

    void removeArcTo(int i10);

    void removeClose(int i10);

    void removeCubicBezTo(int i10);

    void removeLnTo(int i10);

    void removeMoveTo(int i10);

    void removeQuadBezTo(int i10);

    void setArcToArray(int i10, CTPath2DArcTo cTPath2DArcTo);

    void setArcToArray(CTPath2DArcTo[] cTPath2DArcToArr);

    void setCloseArray(int i10, CTPath2DClose cTPath2DClose);

    void setCloseArray(CTPath2DClose[] cTPath2DCloseArr);

    void setCubicBezToArray(int i10, CTPath2DCubicBezierTo cTPath2DCubicBezierTo);

    void setCubicBezToArray(CTPath2DCubicBezierTo[] cTPath2DCubicBezierToArr);

    void setExtrusionOk(boolean z4);

    void setFill(STPathFillMode.Enum r12);

    void setH(long j10);

    void setLnToArray(int i10, CTPath2DLineTo cTPath2DLineTo);

    void setLnToArray(CTPath2DLineTo[] cTPath2DLineToArr);

    void setMoveToArray(int i10, CTPath2DMoveTo cTPath2DMoveTo);

    void setMoveToArray(CTPath2DMoveTo[] cTPath2DMoveToArr);

    void setQuadBezToArray(int i10, CTPath2DQuadBezierTo cTPath2DQuadBezierTo);

    void setQuadBezToArray(CTPath2DQuadBezierTo[] cTPath2DQuadBezierToArr);

    void setStroke(boolean z4);

    void setW(long j10);

    int sizeOfArcToArray();

    int sizeOfCloseArray();

    int sizeOfCubicBezToArray();

    int sizeOfLnToArray();

    int sizeOfMoveToArray();

    int sizeOfQuadBezToArray();

    void unsetExtrusionOk();

    void unsetFill();

    void unsetH();

    void unsetStroke();

    void unsetW();

    XmlBoolean xgetExtrusionOk();

    STPathFillMode xgetFill();

    STPositiveCoordinate xgetH();

    XmlBoolean xgetStroke();

    STPositiveCoordinate xgetW();

    void xsetExtrusionOk(XmlBoolean xmlBoolean);

    void xsetFill(STPathFillMode sTPathFillMode);

    void xsetH(STPositiveCoordinate sTPositiveCoordinate);

    void xsetStroke(XmlBoolean xmlBoolean);

    void xsetW(STPositiveCoordinate sTPositiveCoordinate);
}

package org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigInteger;
import java.net.URL;
import java.util.Calendar;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlByte;
import org.apache.xmlbeans.XmlDateTime;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlFloat;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlLong;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlShort;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedByte;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlUnsignedLong;
import org.apache.xmlbeans.XmlUnsignedShort;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface CTVector extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTVector.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctvectorc3e2type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTVector newInstance() {
            return (CTVector) XmlBeans.getContextTypeLoader().newInstance(CTVector.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTVector.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTVector parse(File file) throws XmlException, IOException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(file, CTVector.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTVector newInstance(XmlOptions xmlOptions) {
            return (CTVector) XmlBeans.getContextTypeLoader().newInstance(CTVector.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTVector.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTVector parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(file, CTVector.type, xmlOptions);
        }

        public static CTVector parse(InputStream inputStream) throws XmlException, IOException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(inputStream, CTVector.type, (XmlOptions) null);
        }

        public static CTVector parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(inputStream, CTVector.type, xmlOptions);
        }

        public static CTVector parse(Reader reader) throws XmlException, IOException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(reader, CTVector.type, (XmlOptions) null);
        }

        public static CTVector parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(reader, CTVector.type, xmlOptions);
        }

        public static CTVector parse(String str) throws XmlException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(str, CTVector.type, (XmlOptions) null);
        }

        public static CTVector parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(str, CTVector.type, xmlOptions);
        }

        public static CTVector parse(URL url) throws XmlException, IOException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(url, CTVector.type, (XmlOptions) null);
        }

        public static CTVector parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(url, CTVector.type, xmlOptions);
        }

        public static CTVector parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTVector.type, (XmlOptions) null);
        }

        public static CTVector parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTVector.type, xmlOptions);
        }

        public static CTVector parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTVector.type, (XmlOptions) null);
        }

        public static CTVector parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTVector.type, xmlOptions);
        }

        public static CTVector parse(Node node) throws XmlException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(node, CTVector.type, (XmlOptions) null);
        }

        public static CTVector parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTVector) XmlBeans.getContextTypeLoader().parse(node, CTVector.type, xmlOptions);
        }
    }

    void addBool(boolean z4);

    void addBstr(String str);

    void addClsid(String str);

    void addCy(String str);

    void addDate(Calendar calendar);

    void addError(String str);

    void addFiletime(Calendar calendar);

    void addI1(byte b);

    void addI2(short s9);

    void addI4(int i10);

    void addI8(long j10);

    void addLpstr(String str);

    void addLpwstr(String str);

    XmlBoolean addNewBool();

    XmlString addNewBstr();

    CTCf addNewCf();

    STClsid addNewClsid();

    STCy addNewCy();

    XmlDateTime addNewDate();

    STError addNewError();

    XmlDateTime addNewFiletime();

    XmlByte addNewI1();

    XmlShort addNewI2();

    XmlInt addNewI4();

    XmlLong addNewI8();

    XmlString addNewLpstr();

    XmlString addNewLpwstr();

    XmlFloat addNewR4();

    XmlDouble addNewR8();

    XmlUnsignedByte addNewUi1();

    XmlUnsignedShort addNewUi2();

    XmlUnsignedInt addNewUi4();

    XmlUnsignedLong addNewUi8();

    CTVariant addNewVariant();

    void addR4(float f10);

    void addR8(double d);

    void addUi1(short s9);

    void addUi2(int i10);

    void addUi4(long j10);

    void addUi8(BigInteger bigInteger);

    STVectorBaseType$Enum getBaseType();

    boolean getBoolArray(int i10);

    boolean[] getBoolArray();

    List<Boolean> getBoolList();

    String getBstrArray(int i10);

    String[] getBstrArray();

    List<String> getBstrList();

    CTCf getCfArray(int i10);

    CTCf[] getCfArray();

    List<CTCf> getCfList();

    String getClsidArray(int i10);

    String[] getClsidArray();

    List<String> getClsidList();

    String getCyArray(int i10);

    String[] getCyArray();

    List<String> getCyList();

    Calendar getDateArray(int i10);

    Calendar[] getDateArray();

    List<Calendar> getDateList();

    String getErrorArray(int i10);

    String[] getErrorArray();

    List<String> getErrorList();

    Calendar getFiletimeArray(int i10);

    Calendar[] getFiletimeArray();

    List<Calendar> getFiletimeList();

    byte getI1Array(int i10);

    byte[] getI1Array();

    List<Byte> getI1List();

    short getI2Array(int i10);

    short[] getI2Array();

    List<Short> getI2List();

    int getI4Array(int i10);

    int[] getI4Array();

    List<Integer> getI4List();

    long getI8Array(int i10);

    long[] getI8Array();

    List<Long> getI8List();

    String getLpstrArray(int i10);

    String[] getLpstrArray();

    List<String> getLpstrList();

    String getLpwstrArray(int i10);

    String[] getLpwstrArray();

    List<String> getLpwstrList();

    float getR4Array(int i10);

    float[] getR4Array();

    List<Float> getR4List();

    double getR8Array(int i10);

    double[] getR8Array();

    List<Double> getR8List();

    long getSize();

    short getUi1Array(int i10);

    short[] getUi1Array();

    List<Short> getUi1List();

    int getUi2Array(int i10);

    int[] getUi2Array();

    List<Integer> getUi2List();

    long getUi4Array(int i10);

    long[] getUi4Array();

    List<Long> getUi4List();

    BigInteger getUi8Array(int i10);

    BigInteger[] getUi8Array();

    List<BigInteger> getUi8List();

    CTVariant getVariantArray(int i10);

    CTVariant[] getVariantArray();

    List<CTVariant> getVariantList();

    void insertBool(int i10, boolean z4);

    void insertBstr(int i10, String str);

    void insertClsid(int i10, String str);

    void insertCy(int i10, String str);

    void insertDate(int i10, Calendar calendar);

    void insertError(int i10, String str);

    void insertFiletime(int i10, Calendar calendar);

    void insertI1(int i10, byte b);

    void insertI2(int i10, short s9);

    void insertI4(int i10, int i11);

    void insertI8(int i10, long j10);

    void insertLpstr(int i10, String str);

    void insertLpwstr(int i10, String str);

    XmlBoolean insertNewBool(int i10);

    XmlString insertNewBstr(int i10);

    CTCf insertNewCf(int i10);

    STClsid insertNewClsid(int i10);

    STCy insertNewCy(int i10);

    XmlDateTime insertNewDate(int i10);

    STError insertNewError(int i10);

    XmlDateTime insertNewFiletime(int i10);

    XmlByte insertNewI1(int i10);

    XmlShort insertNewI2(int i10);

    XmlInt insertNewI4(int i10);

    XmlLong insertNewI8(int i10);

    XmlString insertNewLpstr(int i10);

    XmlString insertNewLpwstr(int i10);

    XmlFloat insertNewR4(int i10);

    XmlDouble insertNewR8(int i10);

    XmlUnsignedByte insertNewUi1(int i10);

    XmlUnsignedShort insertNewUi2(int i10);

    XmlUnsignedInt insertNewUi4(int i10);

    XmlUnsignedLong insertNewUi8(int i10);

    CTVariant insertNewVariant(int i10);

    void insertR4(int i10, float f10);

    void insertR8(int i10, double d);

    void insertUi1(int i10, short s9);

    void insertUi2(int i10, int i11);

    void insertUi4(int i10, long j10);

    void insertUi8(int i10, BigInteger bigInteger);

    void removeBool(int i10);

    void removeBstr(int i10);

    void removeCf(int i10);

    void removeClsid(int i10);

    void removeCy(int i10);

    void removeDate(int i10);

    void removeError(int i10);

    void removeFiletime(int i10);

    void removeI1(int i10);

    void removeI2(int i10);

    void removeI4(int i10);

    void removeI8(int i10);

    void removeLpstr(int i10);

    void removeLpwstr(int i10);

    void removeR4(int i10);

    void removeR8(int i10);

    void removeUi1(int i10);

    void removeUi2(int i10);

    void removeUi4(int i10);

    void removeUi8(int i10);

    void removeVariant(int i10);

    void setBaseType(STVectorBaseType$Enum sTVectorBaseType$Enum);

    void setBoolArray(int i10, boolean z4);

    void setBoolArray(boolean[] zArr);

    void setBstrArray(int i10, String str);

    void setBstrArray(String[] strArr);

    void setCfArray(int i10, CTCf cTCf);

    void setCfArray(CTCf[] cTCfArr);

    void setClsidArray(int i10, String str);

    void setClsidArray(String[] strArr);

    void setCyArray(int i10, String str);

    void setCyArray(String[] strArr);

    void setDateArray(int i10, Calendar calendar);

    void setDateArray(Calendar[] calendarArr);

    void setErrorArray(int i10, String str);

    void setErrorArray(String[] strArr);

    void setFiletimeArray(int i10, Calendar calendar);

    void setFiletimeArray(Calendar[] calendarArr);

    void setI1Array(int i10, byte b);

    void setI1Array(byte[] bArr);

    void setI2Array(int i10, short s9);

    void setI2Array(short[] sArr);

    void setI4Array(int i10, int i11);

    void setI4Array(int[] iArr);

    void setI8Array(int i10, long j10);

    void setI8Array(long[] jArr);

    void setLpstrArray(int i10, String str);

    void setLpstrArray(String[] strArr);

    void setLpwstrArray(int i10, String str);

    void setLpwstrArray(String[] strArr);

    void setR4Array(int i10, float f10);

    void setR4Array(float[] fArr);

    void setR8Array(int i10, double d);

    void setR8Array(double[] dArr);

    void setSize(long j10);

    void setUi1Array(int i10, short s9);

    void setUi1Array(short[] sArr);

    void setUi2Array(int i10, int i11);

    void setUi2Array(int[] iArr);

    void setUi4Array(int i10, long j10);

    void setUi4Array(long[] jArr);

    void setUi8Array(int i10, BigInteger bigInteger);

    void setUi8Array(BigInteger[] bigIntegerArr);

    void setVariantArray(int i10, CTVariant cTVariant);

    void setVariantArray(CTVariant[] cTVariantArr);

    int sizeOfBoolArray();

    int sizeOfBstrArray();

    int sizeOfCfArray();

    int sizeOfClsidArray();

    int sizeOfCyArray();

    int sizeOfDateArray();

    int sizeOfErrorArray();

    int sizeOfFiletimeArray();

    int sizeOfI1Array();

    int sizeOfI2Array();

    int sizeOfI4Array();

    int sizeOfI8Array();

    int sizeOfLpstrArray();

    int sizeOfLpwstrArray();

    int sizeOfR4Array();

    int sizeOfR8Array();

    int sizeOfUi1Array();

    int sizeOfUi2Array();

    int sizeOfUi4Array();

    int sizeOfUi8Array();

    int sizeOfVariantArray();

    STVectorBaseType xgetBaseType();

    XmlBoolean xgetBoolArray(int i10);

    XmlBoolean[] xgetBoolArray();

    List<XmlBoolean> xgetBoolList();

    XmlString xgetBstrArray(int i10);

    XmlString[] xgetBstrArray();

    List<XmlString> xgetBstrList();

    STClsid xgetClsidArray(int i10);

    STClsid[] xgetClsidArray();

    List<STClsid> xgetClsidList();

    STCy xgetCyArray(int i10);

    STCy[] xgetCyArray();

    List<STCy> xgetCyList();

    XmlDateTime xgetDateArray(int i10);

    XmlDateTime[] xgetDateArray();

    List<XmlDateTime> xgetDateList();

    STError xgetErrorArray(int i10);

    STError[] xgetErrorArray();

    List<STError> xgetErrorList();

    XmlDateTime xgetFiletimeArray(int i10);

    XmlDateTime[] xgetFiletimeArray();

    List<XmlDateTime> xgetFiletimeList();

    XmlByte xgetI1Array(int i10);

    XmlByte[] xgetI1Array();

    List<XmlByte> xgetI1List();

    XmlShort xgetI2Array(int i10);

    XmlShort[] xgetI2Array();

    List<XmlShort> xgetI2List();

    XmlInt xgetI4Array(int i10);

    XmlInt[] xgetI4Array();

    List<XmlInt> xgetI4List();

    XmlLong xgetI8Array(int i10);

    XmlLong[] xgetI8Array();

    List<XmlLong> xgetI8List();

    XmlString xgetLpstrArray(int i10);

    XmlString[] xgetLpstrArray();

    List<XmlString> xgetLpstrList();

    XmlString xgetLpwstrArray(int i10);

    XmlString[] xgetLpwstrArray();

    List<XmlString> xgetLpwstrList();

    XmlFloat xgetR4Array(int i10);

    XmlFloat[] xgetR4Array();

    List<XmlFloat> xgetR4List();

    XmlDouble xgetR8Array(int i10);

    XmlDouble[] xgetR8Array();

    List<XmlDouble> xgetR8List();

    XmlUnsignedInt xgetSize();

    XmlUnsignedByte xgetUi1Array(int i10);

    XmlUnsignedByte[] xgetUi1Array();

    List<XmlUnsignedByte> xgetUi1List();

    XmlUnsignedShort xgetUi2Array(int i10);

    XmlUnsignedShort[] xgetUi2Array();

    List<XmlUnsignedShort> xgetUi2List();

    XmlUnsignedInt xgetUi4Array(int i10);

    XmlUnsignedInt[] xgetUi4Array();

    List<XmlUnsignedInt> xgetUi4List();

    XmlUnsignedLong xgetUi8Array(int i10);

    XmlUnsignedLong[] xgetUi8Array();

    List<XmlUnsignedLong> xgetUi8List();

    void xsetBaseType(STVectorBaseType sTVectorBaseType);

    void xsetBoolArray(int i10, XmlBoolean xmlBoolean);

    void xsetBoolArray(XmlBoolean[] xmlBooleanArr);

    void xsetBstrArray(int i10, XmlString xmlString);

    void xsetBstrArray(XmlString[] xmlStringArr);

    void xsetClsidArray(int i10, STClsid sTClsid);

    void xsetClsidArray(STClsid[] sTClsidArr);

    void xsetCyArray(int i10, STCy sTCy);

    void xsetCyArray(STCy[] sTCyArr);

    void xsetDateArray(int i10, XmlDateTime xmlDateTime);

    void xsetDateArray(XmlDateTime[] xmlDateTimeArr);

    void xsetErrorArray(int i10, STError sTError);

    void xsetErrorArray(STError[] sTErrorArr);

    void xsetFiletimeArray(int i10, XmlDateTime xmlDateTime);

    void xsetFiletimeArray(XmlDateTime[] xmlDateTimeArr);

    void xsetI1Array(int i10, XmlByte xmlByte);

    void xsetI1Array(XmlByte[] xmlByteArr);

    void xsetI2Array(int i10, XmlShort xmlShort);

    void xsetI2Array(XmlShort[] xmlShortArr);

    void xsetI4Array(int i10, XmlInt xmlInt);

    void xsetI4Array(XmlInt[] xmlIntArr);

    void xsetI8Array(int i10, XmlLong xmlLong);

    void xsetI8Array(XmlLong[] xmlLongArr);

    void xsetLpstrArray(int i10, XmlString xmlString);

    void xsetLpstrArray(XmlString[] xmlStringArr);

    void xsetLpwstrArray(int i10, XmlString xmlString);

    void xsetLpwstrArray(XmlString[] xmlStringArr);

    void xsetR4Array(int i10, XmlFloat xmlFloat);

    void xsetR4Array(XmlFloat[] xmlFloatArr);

    void xsetR8Array(int i10, XmlDouble xmlDouble);

    void xsetR8Array(XmlDouble[] xmlDoubleArr);

    void xsetSize(XmlUnsignedInt xmlUnsignedInt);

    void xsetUi1Array(int i10, XmlUnsignedByte xmlUnsignedByte);

    void xsetUi1Array(XmlUnsignedByte[] xmlUnsignedByteArr);

    void xsetUi2Array(int i10, XmlUnsignedShort xmlUnsignedShort);

    void xsetUi2Array(XmlUnsignedShort[] xmlUnsignedShortArr);

    void xsetUi4Array(int i10, XmlUnsignedInt xmlUnsignedInt);

    void xsetUi4Array(XmlUnsignedInt[] xmlUnsignedIntArr);

    void xsetUi8Array(int i10, XmlUnsignedLong xmlUnsignedLong);

    void xsetUi8Array(XmlUnsignedLong[] xmlUnsignedLongArr);
}

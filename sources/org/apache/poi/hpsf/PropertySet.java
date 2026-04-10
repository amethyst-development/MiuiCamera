package org.apache.poi.hpsf;

import K2.j;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.hpsf.wellknown.SectionIDMap;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class PropertySet {
    static final byte[] BYTE_ORDER_ASSERTION = {-2, -1};
    static final byte[] FORMAT_ASSERTION = {0, 0};
    public static final int OS_MACINTOSH = 1;
    public static final int OS_WIN16 = 0;
    public static final int OS_WIN32 = 2;
    protected int byteOrder;
    protected ClassID classID;
    protected int format;
    protected int osVersion;
    protected List<Section> sections;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PropertySet() {
    }

    private void init(byte[] bArr, int i10, int i11) throws UnsupportedEncodingException {
        this.byteOrder = LittleEndian.getUShort(bArr, i10);
        this.format = LittleEndian.getUShort(bArr, i10 + 2);
        this.osVersion = (int) LittleEndian.getUInt(bArr, i10 + 4);
        this.classID = new ClassID(bArr, i10 + 8);
        int i12 = LittleEndian.getInt(bArr, i10 + 24);
        int i13 = i10 + 28;
        if (i12 < 0) {
            throw new HPSFRuntimeException(j.g(i12, "Section count ", " is negative."));
        }
        this.sections = new ArrayList(i12);
        for (int i14 = 0; i14 < i12; i14++) {
            Section section = new Section(bArr, i13);
            i13 += 20;
            this.sections.add(section);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean isPropertySetStream(InputStream inputStream) throws MarkUnsupportedException, IOException {
        if (!inputStream.markSupported()) {
            throw new MarkUnsupportedException(inputStream.getClass().getName());
        }
        inputStream.mark(50);
        byte[] bArr = new byte[50];
        boolean zIsPropertySetStream = isPropertySetStream(bArr, 0, inputStream.read(bArr, 0, Math.min(50, inputStream.available())));
        inputStream.reset();
        return zIsPropertySetStream;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof PropertySet)) {
            PropertySet propertySet = (PropertySet) obj;
            int byteOrder = propertySet.getByteOrder();
            int byteOrder2 = getByteOrder();
            ClassID classID = propertySet.getClassID();
            ClassID classID2 = getClassID();
            int format = propertySet.getFormat();
            int format2 = getFormat();
            int oSVersion = propertySet.getOSVersion();
            int oSVersion2 = getOSVersion();
            int sectionCount = propertySet.getSectionCount();
            int sectionCount2 = getSectionCount();
            if (byteOrder == byteOrder2 && classID.equals(classID2) && format == format2 && oSVersion == oSVersion2 && sectionCount == sectionCount2) {
                return Util.equals(getSections(), propertySet.getSections());
            }
        }
        return false;
    }

    public int getByteOrder() {
        return this.byteOrder;
    }

    public ClassID getClassID() {
        return this.classID;
    }

    public Section getFirstSection() {
        if (getSectionCount() >= 1) {
            return this.sections.get(0);
        }
        throw new MissingSectionException("Property set does not contain any sections.");
    }

    public int getFormat() {
        return this.format;
    }

    public int getOSVersion() {
        return this.osVersion;
    }

    public Property[] getProperties() throws NoSingleSectionException {
        return getFirstSection().getProperties();
    }

    public Object getProperty(int i10) throws NoSingleSectionException {
        return getFirstSection().getProperty(i10);
    }

    public boolean getPropertyBooleanValue(int i10) throws NoSingleSectionException {
        return getFirstSection().getPropertyBooleanValue(i10);
    }

    public int getPropertyIntValue(int i10) throws NoSingleSectionException {
        return getFirstSection().getPropertyIntValue(i10);
    }

    public int getSectionCount() {
        return this.sections.size();
    }

    public List<Section> getSections() {
        return this.sections;
    }

    public Section getSingleSection() {
        int sectionCount = getSectionCount();
        if (sectionCount == 1) {
            return this.sections.get(0);
        }
        throw new NoSingleSectionException(j.g(sectionCount, "Property set contains ", " sections."));
    }

    public int hashCode() {
        throw new UnsupportedOperationException("FIXME: Not yet implemented.");
    }

    public boolean isDocumentSummaryInformation() {
        if (this.sections.size() <= 0) {
            return false;
        }
        return Util.equal(this.sections.get(0).getFormatID().getBytes(), SectionIDMap.DOCUMENT_SUMMARY_INFORMATION_ID[0]);
    }

    public boolean isSummaryInformation() {
        if (this.sections.size() <= 0) {
            return false;
        }
        return Util.equal(this.sections.get(0).getFormatID().getBytes(), SectionIDMap.SUMMARY_INFORMATION_ID);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int sectionCount = getSectionCount();
        stringBuffer.append(getClass().getName());
        stringBuffer.append("[byteOrder: ");
        stringBuffer.append(getByteOrder());
        stringBuffer.append(", classID: ");
        stringBuffer.append(getClassID());
        stringBuffer.append(", format: ");
        stringBuffer.append(getFormat());
        stringBuffer.append(", OSVersion: ");
        stringBuffer.append(getOSVersion());
        stringBuffer.append(", sectionCount: ");
        stringBuffer.append(sectionCount);
        stringBuffer.append(", sections: [\n");
        Iterator<Section> it = getSections().iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next());
        }
        stringBuffer.append("]]");
        return stringBuffer.toString();
    }

    public boolean wasNull() throws NoSingleSectionException {
        return getFirstSection().wasNull();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public PropertySet(InputStream inputStream) throws MarkUnsupportedException, NoPropertySetStreamException, IOException {
        if (!isPropertySetStream(inputStream)) {
            throw new NoPropertySetStreamException();
        }
        int iAvailable = inputStream.available();
        byte[] bArr = new byte[iAvailable];
        inputStream.read(bArr, 0, iAvailable);
        init(bArr, 0, iAvailable);
    }

    public static boolean isPropertySetStream(byte[] bArr, int i10, int i11) {
        int i12 = i10 + 2;
        byte[] bArr2 = new byte[2];
        LittleEndian.putShort(bArr2, 0, (short) LittleEndian.getUShort(bArr, i10));
        if (!Util.equal(bArr2, BYTE_ORDER_ASSERTION)) {
            return false;
        }
        int uShort = LittleEndian.getUShort(bArr, i12);
        byte[] bArr3 = new byte[2];
        LittleEndian.putShort(bArr3, 0, (short) uShort);
        return Util.equal(bArr3, FORMAT_ASSERTION) && LittleEndian.getUInt(bArr, i10 + 24) >= 0;
    }

    public PropertySet(byte[] bArr, int i10, int i11) throws NoPropertySetStreamException, UnsupportedEncodingException {
        if (isPropertySetStream(bArr, i10, i11)) {
            init(bArr, i10, i11);
            return;
        }
        throw new NoPropertySetStreamException();
    }

    public PropertySet(byte[] bArr) throws NoPropertySetStreamException, UnsupportedEncodingException {
        this(bArr, 0, bArr.length);
    }
}

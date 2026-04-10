package org.apache.poi.ddf;

import A.N2;
import A.P;
import A.X;
import A3.H2;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import org.apache.poi.util.BitField;
import org.apache.poi.util.BitFieldFactory;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public abstract class EscherRecord {
    private static BitField fInstance = BitFieldFactory.getInstance(65520);
    private static BitField fVersion = BitFieldFactory.getInstance(15);
    private short _options;
    private short _recordId;

    public static short readInstance(byte[] bArr, int i10) {
        return fInstance.getShortValue(LittleEndian.getShort(bArr, i10));
    }

    public Object clone() {
        throw new RuntimeException("The class " + getClass().getName() + " needs to define a clone method");
    }

    public void display(PrintWriter printWriter, int i10) {
        for (int i11 = 0; i11 < i10 * 4; i11++) {
            printWriter.print(' ');
        }
        printWriter.println(getRecordName());
    }

    public abstract int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int fillFields(byte[] bArr, EscherRecordFactory escherRecordFactory) {
        return fillFields(bArr, 0, escherRecordFactory);
    }

    public String formatXmlRecordHeader(String str, String str2, String str3, String str4) {
        StringBuilder sbG = P.g("<", str, " recordId=\"0x", str2, "\" version=\"0x");
        X.o(sbG, str3, "\" instance=\"0x", str4, "\" size=\"");
        sbG.append(getRecordSize());
        sbG.append("\">\n");
        return sbG.toString();
    }

    public EscherRecord getChild(int i10) {
        return getChildRecords().get(i10);
    }

    public List<EscherRecord> getChildRecords() {
        return Collections.emptyList();
    }

    public short getInstance() {
        return fInstance.getShortValue(this._options);
    }

    @Internal
    public short getOptions() {
        return this._options;
    }

    public short getRecordId() {
        return this._recordId;
    }

    public abstract String getRecordName();

    public abstract int getRecordSize();

    public short getVersion() {
        return fVersion.getShortValue(this._options);
    }

    public boolean isContainerRecord() {
        return getVersion() == 15;
    }

    public int readHeader(byte[] bArr, int i10) {
        this._options = LittleEndian.getShort(bArr, i10);
        this._recordId = LittleEndian.getShort(bArr, i10 + 2);
        return LittleEndian.getInt(bArr, i10 + 4);
    }

    public abstract int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] serialize() {
        byte[] bArr = new byte[getRecordSize()];
        serialize(0, bArr);
        return bArr;
    }

    public void setChildRecords(List<EscherRecord> list) {
        throw new UnsupportedOperationException("This record does not support child records.");
    }

    public void setInstance(short s9) {
        this._options = fInstance.setShortValue(this._options, s9);
    }

    @Internal
    public void setOptions(short s9) {
        setVersion(fVersion.getShortValue(s9));
        setInstance(fInstance.getShortValue(s9));
        this._options = s9;
    }

    public void setRecordId(short s9) {
        this._recordId = s9;
    }

    public void setVersion(short s9) {
        this._options = fVersion.setShortValue(this._options, s9);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toXml(String str) {
        StringBuilder sbI = H2.i(str, "<");
        sbI.append(getClass().getSimpleName());
        sbI.append(">\n");
        sbI.append(str);
        sbI.append("\t<RecordId>0x");
        sbI.append(HexDump.toHex(this._recordId));
        sbI.append("</RecordId>\n");
        sbI.append(str);
        sbI.append("\t<Options>");
        N2.j(sbI, this._options, "</Options>\n", str, "</");
        sbI.append(getClass().getSimpleName());
        sbI.append(">\n");
        return sbI.toString();
    }

    public int serialize(int i10, byte[] bArr) {
        return serialize(i10, bArr, new NullEscherSerializationListener());
    }

    public String toXml() {
        return toXml("");
    }
}

package org.apache.poi.hssf.record.pivottable;

import A.C0589l2;
import Mf.f;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.hssf.record.StandardRecord;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class ViewDefinitionRecord extends StandardRecord {
    public static final short sid = 176;
    private int cCol;
    private int cDim;
    private int cDimCol;
    private int cDimData;
    private int cDimPg;
    private int cDimRw;
    private int cRw;
    private int colFirst;
    private int colFirstData;
    private int colLast;
    private String dataField;
    private int grbit;
    private int iCache;
    private int ipos4Data;
    private int itblAutoFmt;
    private String name;
    private int reserved;
    private int rwFirst;
    private int rwFirstData;
    private int rwFirstHead;
    private int rwLast;
    private int sxaxis4Data;

    public ViewDefinitionRecord(RecordInputStream recordInputStream) {
        this.rwFirst = recordInputStream.readUShort();
        this.rwLast = recordInputStream.readUShort();
        this.colFirst = recordInputStream.readUShort();
        this.colLast = recordInputStream.readUShort();
        this.rwFirstHead = recordInputStream.readUShort();
        this.rwFirstData = recordInputStream.readUShort();
        this.colFirstData = recordInputStream.readUShort();
        this.iCache = recordInputStream.readUShort();
        this.reserved = recordInputStream.readUShort();
        this.sxaxis4Data = recordInputStream.readUShort();
        this.ipos4Data = recordInputStream.readUShort();
        this.cDim = recordInputStream.readUShort();
        this.cDimRw = recordInputStream.readUShort();
        this.cDimCol = recordInputStream.readUShort();
        this.cDimPg = recordInputStream.readUShort();
        this.cDimData = recordInputStream.readUShort();
        this.cRw = recordInputStream.readUShort();
        this.cCol = recordInputStream.readUShort();
        this.grbit = recordInputStream.readUShort();
        this.itblAutoFmt = recordInputStream.readUShort();
        int uShort = recordInputStream.readUShort();
        int uShort2 = recordInputStream.readUShort();
        this.name = StringUtil.readUnicodeString(recordInputStream, uShort);
        this.dataField = StringUtil.readUnicodeString(recordInputStream, uShort2);
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public int getDataSize() {
        return StringUtil.getEncodedSize(this.dataField) + StringUtil.getEncodedSize(this.name) + 40;
    }

    @Override // org.apache.poi.hssf.record.Record
    public short getSid() {
        return (short) 176;
    }

    @Override // org.apache.poi.hssf.record.StandardRecord
    public void serialize(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeShort(this.rwFirst);
        littleEndianOutput.writeShort(this.rwLast);
        littleEndianOutput.writeShort(this.colFirst);
        littleEndianOutput.writeShort(this.colLast);
        littleEndianOutput.writeShort(this.rwFirstHead);
        littleEndianOutput.writeShort(this.rwFirstData);
        littleEndianOutput.writeShort(this.colFirstData);
        littleEndianOutput.writeShort(this.iCache);
        littleEndianOutput.writeShort(this.reserved);
        littleEndianOutput.writeShort(this.sxaxis4Data);
        littleEndianOutput.writeShort(this.ipos4Data);
        littleEndianOutput.writeShort(this.cDim);
        littleEndianOutput.writeShort(this.cDimRw);
        littleEndianOutput.writeShort(this.cDimCol);
        littleEndianOutput.writeShort(this.cDimPg);
        littleEndianOutput.writeShort(this.cDimData);
        littleEndianOutput.writeShort(this.cRw);
        littleEndianOutput.writeShort(this.cCol);
        littleEndianOutput.writeShort(this.grbit);
        littleEndianOutput.writeShort(this.itblAutoFmt);
        littleEndianOutput.writeShort(this.name.length());
        littleEndianOutput.writeShort(this.dataField.length());
        StringUtil.writeUnicodeStringFlagAndData(littleEndianOutput, this.name);
        StringUtil.writeUnicodeStringFlagAndData(littleEndianOutput, this.dataField);
    }

    @Override // org.apache.poi.hssf.record.Record
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[SXVIEW]\n    .rwFirst      =");
        C0589l2.e(stringBuffer, "\n    .rwLast       =", this.rwFirst);
        C0589l2.e(stringBuffer, "\n    .colFirst     =", this.rwLast);
        C0589l2.e(stringBuffer, "\n    .colLast      =", this.colFirst);
        C0589l2.e(stringBuffer, "\n    .rwFirstHead  =", this.colLast);
        C0589l2.e(stringBuffer, "\n    .rwFirstData  =", this.rwFirstHead);
        C0589l2.e(stringBuffer, "\n    .colFirstData =", this.rwFirstData);
        C0589l2.e(stringBuffer, "\n    .iCache       =", this.colFirstData);
        C0589l2.e(stringBuffer, "\n    .reserved     =", this.iCache);
        C0589l2.e(stringBuffer, "\n    .sxaxis4Data  =", this.reserved);
        C0589l2.e(stringBuffer, "\n    .ipos4Data    =", this.sxaxis4Data);
        C0589l2.e(stringBuffer, "\n    .cDim         =", this.ipos4Data);
        C0589l2.e(stringBuffer, "\n    .cDimRw       =", this.cDim);
        C0589l2.e(stringBuffer, "\n    .cDimCol      =", this.cDimRw);
        C0589l2.e(stringBuffer, "\n    .cDimPg       =", this.cDimCol);
        C0589l2.e(stringBuffer, "\n    .cDimData     =", this.cDimPg);
        C0589l2.e(stringBuffer, "\n    .cRw          =", this.cDimData);
        C0589l2.e(stringBuffer, "\n    .cCol         =", this.cRw);
        C0589l2.e(stringBuffer, "\n    .grbit        =", this.cCol);
        C0589l2.e(stringBuffer, "\n    .itblAutoFmt  =", this.grbit);
        C0589l2.e(stringBuffer, "\n    .name         =", this.itblAutoFmt);
        stringBuffer.append(this.name);
        stringBuffer.append("\n    .dataField    =");
        return f.f(stringBuffer, this.dataField, "\n[/SXVIEW]\n");
    }
}

package org.apache.poi.ddf;

import A.N2;
import K2.j;
import androidx.constraintlayout.core.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.RecordFormatException;

/* JADX INFO: loaded from: classes7.dex */
public final class EscherDggRecord extends EscherRecord {
    private static final Comparator<FileIdCluster> MY_COMP = new Comparator<FileIdCluster>() { // from class: org.apache.poi.ddf.EscherDggRecord.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
        @Override // java.util.Comparator
        public int compare(FileIdCluster fileIdCluster, FileIdCluster fileIdCluster2) {
            if (fileIdCluster.getDrawingGroupId() == fileIdCluster2.getDrawingGroupId()) {
                return 0;
            }
            return fileIdCluster.getDrawingGroupId() < fileIdCluster2.getDrawingGroupId() ? -1 : 1;
        }
    };
    public static final String RECORD_DESCRIPTION = "MsofbtDgg";
    public static final short RECORD_ID = -4090;
    private int field_1_shapeIdMax;
    private int field_3_numShapesSaved;
    private int field_4_drawingsSaved;
    private FileIdCluster[] field_5_fileIdClusters;
    private int maxDgId;

    public static class FileIdCluster {
        private int field_1_drawingGroupId;
        private int field_2_numShapeIdsUsed;

        public FileIdCluster(int i10, int i11) {
            this.field_1_drawingGroupId = i10;
            this.field_2_numShapeIdsUsed = i11;
        }

        public int getDrawingGroupId() {
            return this.field_1_drawingGroupId;
        }

        public int getNumShapeIdsUsed() {
            return this.field_2_numShapeIdsUsed;
        }

        public void incrementShapeId() {
            this.field_2_numShapeIdsUsed++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addCluster(int i10, int i11) {
        addCluster(i10, i11, true);
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        int header = readHeader(bArr, i10);
        int i11 = i10 + 8;
        this.field_1_shapeIdMax = LittleEndian.getInt(bArr, i11);
        LittleEndian.getInt(bArr, i10 + 12);
        this.field_3_numShapesSaved = LittleEndian.getInt(bArr, i10 + 16);
        this.field_4_drawingsSaved = LittleEndian.getInt(bArr, i10 + 20);
        this.field_5_fileIdClusters = new FileIdCluster[(header - 16) / 8];
        int i12 = 16;
        int i13 = 0;
        while (true) {
            FileIdCluster[] fileIdClusterArr = this.field_5_fileIdClusters;
            if (i13 >= fileIdClusterArr.length) {
                break;
            }
            int i14 = i11 + i12;
            fileIdClusterArr[i13] = new FileIdCluster(LittleEndian.getInt(bArr, i14), LittleEndian.getInt(bArr, i14 + 4));
            this.maxDgId = Math.max(this.maxDgId, this.field_5_fileIdClusters[i13].getDrawingGroupId());
            i12 += 8;
            i13++;
        }
        int i15 = header - i12;
        if (i15 == 0) {
            return i12 + 8 + i15;
        }
        throw new RecordFormatException(j.g(i15, "Expecting no remaining data but got ", " byte(s)."));
    }

    public int getDrawingsSaved() {
        return this.field_4_drawingsSaved;
    }

    public FileIdCluster[] getFileIdClusters() {
        return this.field_5_fileIdClusters;
    }

    public int getMaxDrawingGroupId() {
        return this.maxDgId;
    }

    public int getNumIdClusters() {
        FileIdCluster[] fileIdClusterArr = this.field_5_fileIdClusters;
        if (fileIdClusterArr == null) {
            return 0;
        }
        return fileIdClusterArr.length + 1;
    }

    public int getNumShapesSaved() {
        return this.field_3_numShapesSaved;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public short getRecordId() {
        return RECORD_ID;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String getRecordName() {
        return "Dgg";
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int getRecordSize() {
        return (this.field_5_fileIdClusters.length * 8) + 24;
    }

    public int getShapeIdMax() {
        return this.field_1_shapeIdMax;
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        LittleEndian.putInt(bArr, i10 + 4, getRecordSize() - 8);
        LittleEndian.putInt(bArr, i10 + 8, this.field_1_shapeIdMax);
        LittleEndian.putInt(bArr, i10 + 12, getNumIdClusters());
        LittleEndian.putInt(bArr, i10 + 16, this.field_3_numShapesSaved);
        LittleEndian.putInt(bArr, i10 + 20, this.field_4_drawingsSaved);
        int i11 = i10 + 24;
        int i12 = 0;
        while (true) {
            FileIdCluster[] fileIdClusterArr = this.field_5_fileIdClusters;
            if (i12 >= fileIdClusterArr.length) {
                escherSerializationListener.afterRecordSerialize(i11, getRecordId(), getRecordSize(), this);
                return getRecordSize();
            }
            LittleEndian.putInt(bArr, i11, fileIdClusterArr[i12].field_1_drawingGroupId);
            LittleEndian.putInt(bArr, i11 + 4, this.field_5_fileIdClusters[i12].field_2_numShapeIdsUsed);
            i11 += 8;
            i12++;
        }
    }

    public void setDrawingsSaved(int i10) {
        this.field_4_drawingsSaved = i10;
    }

    public void setFileIdClusters(FileIdCluster[] fileIdClusterArr) {
        this.field_5_fileIdClusters = fileIdClusterArr;
    }

    public void setMaxDrawingGroupId(int i10) {
        this.maxDgId = i10;
    }

    public void setNumShapesSaved(int i10) {
        this.field_3_numShapesSaved = i10;
    }

    public void setShapeIdMax(int i10) {
        this.field_1_shapeIdMax = i10;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.field_5_fileIdClusters != null) {
            int i10 = 0;
            while (i10 < this.field_5_fileIdClusters.length) {
                stringBuffer.append("  DrawingGroupId");
                int i11 = i10 + 1;
                stringBuffer.append(i11);
                stringBuffer.append(": ");
                stringBuffer.append(this.field_5_fileIdClusters[i10].field_1_drawingGroupId);
                stringBuffer.append("\n  NumShapeIdsUsed");
                stringBuffer.append(i11);
                stringBuffer.append(": ");
                stringBuffer.append(this.field_5_fileIdClusters[i10].field_2_numShapeIdsUsed);
                stringBuffer.append('\n');
                i10 = i11;
            }
        }
        return EscherDggRecord.class.getName() + ":\n  RecordId: 0x" + HexDump.toHex(RECORD_ID) + "\n  Version: 0x" + HexDump.toHex(getVersion()) + "\n  Instance: 0x" + HexDump.toHex(getInstance()) + "\n  ShapeIdMax: " + this.field_1_shapeIdMax + "\n  NumIdClusters: " + getNumIdClusters() + "\n  NumShapesSaved: " + this.field_3_numShapesSaved + "\n  DrawingsSaved: " + this.field_4_drawingsSaved + "\n" + stringBuffer.toString();
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String toXml(String str) {
        StringBuilder sbG = a.g(str);
        sbG.append(formatXmlRecordHeader("EscherDggRecord", HexDump.toHex(getRecordId()), HexDump.toHex(getVersion()), HexDump.toHex(getInstance())));
        sbG.append(str);
        sbG.append("\t<ShapeIdMax>");
        N2.j(sbG, this.field_1_shapeIdMax, "</ShapeIdMax>\n", str, "\t<NumIdClusters>");
        sbG.append(getNumIdClusters());
        sbG.append("</NumIdClusters>\n");
        sbG.append(str);
        sbG.append("\t<NumShapesSaved>");
        N2.j(sbG, this.field_3_numShapesSaved, "</NumShapesSaved>\n", str, "\t<DrawingsSaved>");
        sbG.append(this.field_4_drawingsSaved);
        sbG.append("</DrawingsSaved>\n");
        sbG.append(str);
        sbG.append("</EscherDggRecord>\n");
        return sbG.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void addCluster(int i10, int i11, boolean z4) {
        ArrayList arrayList = new ArrayList(Arrays.asList(this.field_5_fileIdClusters));
        arrayList.add(new FileIdCluster(i10, i11));
        if (z4) {
            Collections.sort(arrayList, MY_COMP);
        }
        this.maxDgId = Math.min(this.maxDgId, i10);
        this.field_5_fileIdClusters = (FileIdCluster[]) arrayList.toArray(new FileIdCluster[arrayList.size()]);
    }
}

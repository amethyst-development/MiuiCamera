package org.jcodec.containers.mp4.boxes;

import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class AliasBox extends FullBox {
    public static final int AbsolutePath = 2;
    public static final int AppleRemoteAccessDialup = 10;
    public static final int AppleShareServerName = 4;
    public static final int AppleShareUserName = 5;
    public static final int AppleShareZoneName = 3;
    public static final int DirectoryIDs = 1;
    public static final int DirectoryName = 0;
    public static final int DriverName = 6;
    public static final int RevisedAppleShare = 9;
    public static final int UFT16VolumeName = 15;
    public static final int UNIXAbsolutePath = 18;
    public static final int UTF16AbsolutePath = 14;
    public static final int VolumeMountPoint = 19;
    private int createdLocalDate;
    private String creatorName;
    private List<a> extra;
    private String fileName;
    private int fileNumber;
    private String fileTypeName;
    private short fsId;
    private short kind;
    private short nlvlFrom;
    private short nlvlTo;
    private int parentDirId;
    private short recordSize;
    private String type;
    private short version;
    private int volumeAttributes;
    private int volumeCreateDate;
    private String volumeName;
    private short volumeSignature;
    private short volumeType;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public short f27304a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f27305c;

        public final String toString() {
            short s9 = this.f27304a;
            String str = (s9 == 14 || s9 == 15) ? C.UTF16_NAME : "UTF-8";
            HashMap map = sj.a.f28378a;
            return new String(this.f27305c, 0, this.b, Charset.forName(str));
        }
    }

    public AliasBox(b bVar) {
        super(bVar);
    }

    public static AliasBox createSelfRef() {
        AliasBox aliasBox = new AliasBox(new b(fourcc()));
        aliasBox.setFlags(1);
        return aliasBox;
    }

    public static String fourcc() {
        return "alis";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        if ((this.flags & 1) != 0) {
            return;
        }
        byteBuffer.put(sj.a.a(this.type), 0, 4);
        byteBuffer.putShort(this.recordSize);
        byteBuffer.putShort(this.version);
        byteBuffer.putShort(this.kind);
        mj.b.j(byteBuffer, this.volumeName, 27);
        byteBuffer.putInt(this.volumeCreateDate);
        byteBuffer.putShort(this.volumeSignature);
        byteBuffer.putShort(this.volumeType);
        byteBuffer.putInt(this.parentDirId);
        mj.b.j(byteBuffer, this.fileName, 63);
        byteBuffer.putInt(this.fileNumber);
        byteBuffer.putInt(this.createdLocalDate);
        byteBuffer.put(sj.a.a(this.fileTypeName), 0, 4);
        byteBuffer.put(sj.a.a(this.creatorName), 0, 4);
        byteBuffer.putShort(this.nlvlFrom);
        byteBuffer.putShort(this.nlvlTo);
        byteBuffer.putInt(this.volumeAttributes);
        byteBuffer.putShort(this.fsId);
        byteBuffer.put(new byte[10]);
        for (a aVar : this.extra) {
            byteBuffer.putShort(aVar.f27304a);
            byteBuffer.putShort((short) aVar.b);
            byteBuffer.put(aVar.f27305c);
        }
        byteBuffer.putShort((short) -1);
        byteBuffer.putShort((short) 0);
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        int length = 166;
        if ((this.flags & 1) == 0) {
            Iterator<a> it = this.extra.iterator();
            while (it.hasNext()) {
                length += it.next().f27305c.length + 4;
            }
        }
        return length + 12;
    }

    public a getExtra(int i10) {
        for (a aVar : this.extra) {
            if (aVar.f27304a == i10) {
                return aVar;
            }
        }
        return null;
    }

    public List<a> getExtras() {
        return this.extra;
    }

    public String getFileName() {
        return this.fileName;
    }

    public int getRecordSize() {
        return this.recordSize;
    }

    public String getUnixPath() {
        a extra = getExtra(18);
        if (extra == null) {
            return null;
        }
        return "/".concat(extra.toString());
    }

    public boolean isSelfRef() {
        return (this.flags & 1) != 0;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        if ((this.flags & 1) != 0) {
            return;
        }
        this.type = sj.a.d(mj.b.h(mj.b.c(byteBuffer, 4)));
        this.recordSize = byteBuffer.getShort();
        this.version = byteBuffer.getShort();
        this.kind = byteBuffer.getShort();
        this.volumeName = mj.b.e(byteBuffer, 27);
        this.volumeCreateDate = byteBuffer.getInt();
        this.volumeSignature = byteBuffer.getShort();
        this.volumeType = byteBuffer.getShort();
        this.parentDirId = byteBuffer.getInt();
        this.fileName = mj.b.e(byteBuffer, 63);
        this.fileNumber = byteBuffer.getInt();
        this.createdLocalDate = byteBuffer.getInt();
        this.fileTypeName = sj.a.d(mj.b.h(mj.b.c(byteBuffer, 4)));
        this.creatorName = sj.a.d(mj.b.h(mj.b.c(byteBuffer, 4)));
        this.nlvlFrom = byteBuffer.getShort();
        this.nlvlTo = byteBuffer.getShort();
        this.volumeAttributes = byteBuffer.getInt();
        this.fsId = byteBuffer.getShort();
        mj.b.g(byteBuffer, 10);
        this.extra = new ArrayList();
        while (true) {
            short s9 = byteBuffer.getShort();
            if (s9 == -1) {
                return;
            }
            short s10 = byteBuffer.getShort();
            byte[] bArrH = mj.b.h(mj.b.c(byteBuffer, (s10 + 1) & (-2)));
            List<a> list = this.extra;
            a aVar = new a();
            aVar.f27304a = s9;
            aVar.b = s10;
            aVar.f27305c = bArrH;
            list.add(aVar);
        }
    }
}

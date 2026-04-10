package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import A.C0644w3;
import P8.B;
import P8.l;
import P8.q;
import P8.v;
import P8.y;
import Q8.c;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/SupportSizeObjectJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/SupportSizeObject;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "nullableListOfPreviewAdapter", "", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/Preview;", "nullableListOfCaptureYuvAdapter", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/CaptureYuv;", "nullableListOfVideoAdapter", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/Video;", "nullableListOfCaptureAdapter", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/Capture;", "toString", "", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SupportSizeObjectJsonAdapter extends l<SupportSizeObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q.a f18313a;
    public final l<List<Preview>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<List<CaptureYuv>> f18314c;
    public final l<List<Video>> d;
    public final l<List<Capture>> e;

    public SupportSizeObjectJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.f18313a = q.a.a("preview", "captureYuv", "video", "capture");
        c.b bVarD = B.d(List.class, Preview.class);
        Xe.y yVar = Xe.y.f10170a;
        this.b = moshi.b(bVarD, yVar, "preview");
        this.f18314c = moshi.b(B.d(List.class, CaptureYuv.class), yVar, "captureYuv");
        this.d = moshi.b(B.d(List.class, Video.class), yVar, "video");
        this.e = moshi.b(B.d(List.class, Capture.class), yVar, "capture");
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // P8.l
    public final SupportSizeObject fromJson(q reader) throws IOException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        List<Preview> listFromJson = null;
        List<CaptureYuv> listFromJson2 = null;
        List<Video> listFromJson3 = null;
        List<Capture> listFromJson4 = null;
        while (reader.e()) {
            int iQ = reader.q(this.f18313a);
            if (iQ == -1) {
                reader.s();
                reader.t();
            } else if (iQ == 0) {
                listFromJson = this.b.fromJson(reader);
            } else if (iQ == 1) {
                listFromJson2 = this.f18314c.fromJson(reader);
            } else if (iQ == 2) {
                listFromJson3 = this.d.fromJson(reader);
            } else if (iQ == 3) {
                listFromJson4 = this.e.fromJson(reader);
            }
        }
        reader.d();
        return new SupportSizeObject(listFromJson, listFromJson2, listFromJson3, listFromJson4);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
    @Override // P8.l
    public final void toJson(v writer, SupportSizeObject supportSizeObject) throws IOException {
        SupportSizeObject supportSizeObject2 = supportSizeObject;
        kotlin.jvm.internal.l.f(writer, "writer");
        if (supportSizeObject2 == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("preview");
        this.b.toJson(writer, supportSizeObject2.f18311a);
        writer.f("captureYuv");
        this.f18314c.toJson(writer, supportSizeObject2.b);
        writer.f("video");
        this.d.toJson(writer, supportSizeObject2.f18312c);
        writer.f("capture");
        this.e.toJson(writer, supportSizeObject2.d);
        writer.e();
    }

    public final String toString() {
        return C0644w3.h(39, "GeneratedJsonAdapter(SupportSizeObject)");
    }
}

package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import A.C0644w3;
import P8.l;
import P8.q;
import P8.v;
import P8.y;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/CaptureYuvJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/CaptureYuv;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "nullableIntAdapter", "", "toString", "", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CaptureYuvJsonAdapter extends l<CaptureYuv> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q.a f18277a;
    public final l<Integer> b;

    public CaptureYuvJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.f18277a = q.a.a("width", "height", "shotTimeMax");
        this.b = moshi.b(Integer.class, Xe.y.f10170a, "width");
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // P8.l
    public final CaptureYuv fromJson(q reader) throws IOException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        Integer numFromJson3 = null;
        while (reader.e()) {
            int iQ = reader.q(this.f18277a);
            if (iQ != -1) {
                l<Integer> lVar = this.b;
                if (iQ == 0) {
                    numFromJson = lVar.fromJson(reader);
                } else if (iQ == 1) {
                    numFromJson2 = lVar.fromJson(reader);
                } else if (iQ == 2) {
                    numFromJson3 = lVar.fromJson(reader);
                }
            } else {
                reader.s();
                reader.t();
            }
        }
        reader.d();
        return new CaptureYuv(numFromJson, numFromJson2, numFromJson3);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
    @Override // P8.l
    public final void toJson(v writer, CaptureYuv captureYuv) throws IOException {
        CaptureYuv captureYuv2 = captureYuv;
        kotlin.jvm.internal.l.f(writer, "writer");
        if (captureYuv2 == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("width");
        l<Integer> lVar = this.b;
        lVar.toJson(writer, captureYuv2.f18275a);
        writer.f("height");
        lVar.toJson(writer, captureYuv2.b);
        writer.f("shotTimeMax");
        lVar.toJson(writer, captureYuv2.f18276c);
        writer.e();
    }

    public final String toString() {
        return C0644w3.h(32, "GeneratedJsonAdapter(CaptureYuv)");
    }
}

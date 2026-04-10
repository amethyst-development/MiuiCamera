package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import A.C0644w3;
import P8.l;
import P8.q;
import P8.v;
import P8.y;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\r\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/CameraExtensionJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/CameraExtension;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "nullableStringAdapter", "", "nullablePlatformInfoAdapter", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/PlatformInfo;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CameraExtensionJsonAdapter extends l<CameraExtension> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q.a f18270a;
    public final l<String> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<PlatformInfo> f18271c;

    public CameraExtensionJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.f18270a = q.a.a("version", "platformInfo");
        Xe.y yVar = Xe.y.f10170a;
        this.b = moshi.b(String.class, yVar, "version");
        this.f18271c = moshi.b(PlatformInfo.class, yVar, "platformInfo");
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // P8.l
    public final CameraExtension fromJson(q reader) throws IOException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        String strFromJson = null;
        PlatformInfo platformInfoFromJson = null;
        while (reader.e()) {
            int iQ = reader.q(this.f18270a);
            if (iQ == -1) {
                reader.s();
                reader.t();
            } else if (iQ == 0) {
                strFromJson = this.b.fromJson(reader);
            } else if (iQ == 1) {
                platformInfoFromJson = this.f18271c.fromJson(reader);
            }
        }
        reader.d();
        return new CameraExtension(strFromJson, platformInfoFromJson);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
    @Override // P8.l
    public final void toJson(v writer, CameraExtension cameraExtension) throws IOException {
        CameraExtension cameraExtension2 = cameraExtension;
        kotlin.jvm.internal.l.f(writer, "writer");
        if (cameraExtension2 == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("version");
        this.b.toJson(writer, cameraExtension2.f18269a);
        writer.f("platformInfo");
        this.f18271c.toJson(writer, cameraExtension2.b);
        writer.e();
    }

    public final String toString() {
        return C0644w3.h(37, "GeneratedJsonAdapter(CameraExtension)");
    }
}

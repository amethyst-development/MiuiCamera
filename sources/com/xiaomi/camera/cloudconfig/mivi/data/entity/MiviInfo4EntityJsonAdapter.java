package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import A.C0644w3;
import P8.l;
import P8.q;
import P8.v;
import P8.y;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0013\u001a\u00020\nH\u0016J\u0010\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/MiviInfo4EntityJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/MiviInfo4Entity;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "nullableStringAdapter", "", "nullableCameraControllerInfoAdapter", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/CameraControllerInfo;", "nullableMiviPlatformInfoAdapter", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/MiviPlatformInfo;", "nullableMiviAppWhiteListAdapter", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/MiviAppWhiteList;", "constructorRef", "Ljava/lang/reflect/Constructor;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MiviInfo4EntityJsonAdapter extends l<MiviInfo4Entity> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q.a f18292a;
    public final l<String> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<CameraControllerInfo> f18293c;
    public final l<MiviPlatformInfo> d;
    public final l<MiviAppWhiteList> e;

    public MiviInfo4EntityJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.f18292a = q.a.a("version", "cameraControllerInfo", "miviPlatformInfo", "miviAppWhiteList");
        Xe.y yVar = Xe.y.f10170a;
        this.b = moshi.b(String.class, yVar, "version");
        this.f18293c = moshi.b(CameraControllerInfo.class, yVar, "cameraControllerInfo");
        this.d = moshi.b(MiviPlatformInfo.class, yVar, "miviPlatformInfo");
        this.e = moshi.b(MiviAppWhiteList.class, yVar, "miviAppWhiteList");
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // P8.l
    public final MiviInfo4Entity fromJson(q reader) throws IOException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        String strFromJson = null;
        CameraControllerInfo cameraControllerInfoFromJson = null;
        MiviPlatformInfo miviPlatformInfoFromJson = null;
        MiviAppWhiteList miviAppWhiteListFromJson = null;
        while (reader.e()) {
            int iQ = reader.q(this.f18292a);
            if (iQ == -1) {
                reader.s();
                reader.t();
            } else if (iQ == 0) {
                strFromJson = this.b.fromJson(reader);
            } else if (iQ == 1) {
                cameraControllerInfoFromJson = this.f18293c.fromJson(reader);
            } else if (iQ == 2) {
                miviPlatformInfoFromJson = this.d.fromJson(reader);
            } else if (iQ == 3) {
                miviAppWhiteListFromJson = this.e.fromJson(reader);
            }
        }
        reader.d();
        return new MiviInfo4Entity(strFromJson, cameraControllerInfoFromJson, miviPlatformInfoFromJson, miviAppWhiteListFromJson, null, 16, null);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
    @Override // P8.l
    public final void toJson(v writer, MiviInfo4Entity miviInfo4Entity) throws IOException {
        MiviInfo4Entity miviInfo4Entity2 = miviInfo4Entity;
        kotlin.jvm.internal.l.f(writer, "writer");
        if (miviInfo4Entity2 == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("version");
        this.b.toJson(writer, miviInfo4Entity2.f18290a);
        writer.f("cameraControllerInfo");
        this.f18293c.toJson(writer, miviInfo4Entity2.b);
        writer.f("miviPlatformInfo");
        this.d.toJson(writer, miviInfo4Entity2.f18291c);
        writer.f("miviAppWhiteList");
        this.e.toJson(writer, miviInfo4Entity2.d);
        writer.e();
    }

    public final String toString() {
        return C0644w3.h(37, "GeneratedJsonAdapter(MiviInfo4Entity)");
    }
}

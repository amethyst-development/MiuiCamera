package com.xiaomi.camera.cloudwatermark.entity;

import A.C0644w3;
import P8.B;
import P8.l;
import P8.q;
import P8.v;
import P8.y;
import Q8.c;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0010\u001a\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xiaomi/camera/cloudwatermark/entity/WatermarkConfigJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudwatermark/entity/WatermarkConfig;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "", "listOfWmItemAdapter", "", "Lcom/xiaomi/camera/cloudwatermark/entity/WmItem;", "constructorRef", "Ljava/lang/reflect/Constructor;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloud-watermark_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WatermarkConfigJsonAdapter extends l<WatermarkConfig> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q.a f18326a;
    public final l<String> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<List<WmItem>> f18327c;
    public volatile Constructor<WatermarkConfig> d;

    public WatermarkConfigJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.f18326a = q.a.a("groupConfig", "groupResUrl", "groupImgUrl", "groupTitleId", "watermarkList");
        Xe.y yVar = Xe.y.f10170a;
        this.b = moshi.b(String.class, yVar, "groupConfig");
        this.f18327c = moshi.b(B.d(List.class, WmItem.class), yVar, "watermarkList");
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // P8.l
    public final WatermarkConfig fromJson(q reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        List<WmItem> listFromJson = null;
        int i10 = -1;
        while (reader.e()) {
            int iQ = reader.q(this.f18326a);
            if (iQ == -1) {
                reader.s();
                reader.t();
            } else if (iQ == 0) {
                strFromJson = this.b.fromJson(reader);
                if (strFromJson == null) {
                    throw c.j("groupConfig", "groupConfig", reader);
                }
                i10 &= -2;
            } else if (iQ == 1) {
                strFromJson2 = this.b.fromJson(reader);
                if (strFromJson2 == null) {
                    throw c.j("groupResUrl", "groupResUrl", reader);
                }
                i10 &= -3;
            } else if (iQ == 2) {
                strFromJson3 = this.b.fromJson(reader);
                if (strFromJson3 == null) {
                    throw c.j("groupImgUrl", "groupImgUrl", reader);
                }
                i10 &= -5;
            } else if (iQ == 3) {
                strFromJson4 = this.b.fromJson(reader);
                if (strFromJson4 == null) {
                    throw c.j("groupTitleId", "groupTitleId", reader);
                }
                i10 &= -9;
            } else if (iQ == 4) {
                listFromJson = this.f18327c.fromJson(reader);
                if (listFromJson == null) {
                    throw c.j("watermarkList", "watermarkList", reader);
                }
                i10 &= -17;
            } else {
                continue;
            }
        }
        reader.d();
        if (i10 == -32) {
            kotlin.jvm.internal.l.d(strFromJson, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson2, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson3, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson4, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(listFromJson, "null cannot be cast to non-null type kotlin.collections.List<com.xiaomi.camera.cloudwatermark.entity.WmItem>");
            return new WatermarkConfig(strFromJson, strFromJson2, strFromJson3, strFromJson4, listFromJson);
        }
        Constructor<WatermarkConfig> declaredConstructor = this.d;
        if (declaredConstructor == null) {
            declaredConstructor = WatermarkConfig.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, List.class, Integer.TYPE, c.f8027c);
            this.d = declaredConstructor;
            kotlin.jvm.internal.l.e(declaredConstructor, "also(...)");
        }
        WatermarkConfig watermarkConfigNewInstance = declaredConstructor.newInstance(strFromJson, strFromJson2, strFromJson3, strFromJson4, listFromJson, Integer.valueOf(i10), null);
        kotlin.jvm.internal.l.e(watermarkConfigNewInstance, "newInstance(...)");
        return watermarkConfigNewInstance;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
    @Override // P8.l
    public final void toJson(v writer, WatermarkConfig watermarkConfig) throws IOException {
        WatermarkConfig watermarkConfig2 = watermarkConfig;
        kotlin.jvm.internal.l.f(writer, "writer");
        if (watermarkConfig2 == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("groupConfig");
        l<String> lVar = this.b;
        lVar.toJson(writer, watermarkConfig2.f18324a);
        writer.f("groupResUrl");
        lVar.toJson(writer, watermarkConfig2.b);
        writer.f("groupImgUrl");
        lVar.toJson(writer, watermarkConfig2.f18325c);
        writer.f("groupTitleId");
        lVar.toJson(writer, watermarkConfig2.d);
        writer.f("watermarkList");
        this.f18327c.toJson(writer, watermarkConfig2.e);
        writer.e();
    }

    public final String toString() {
        return C0644w3.h(37, "GeneratedJsonAdapter(WatermarkConfig)");
    }
}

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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xiaomi/camera/cloudwatermark/entity/CloudWatermarkDataJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudwatermark/entity/CloudWatermarkData;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "listOfWatermarkConfigAdapter", "", "Lcom/xiaomi/camera/cloudwatermark/entity/WatermarkConfig;", "stringAdapter", "", "constructorRef", "Ljava/lang/reflect/Constructor;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloud-watermark_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CloudWatermarkDataJsonAdapter extends l<CloudWatermarkData> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q.a f18322a;
    public final l<List<WatermarkConfig>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<String> f18323c;
    public volatile Constructor<CloudWatermarkData> d;

    public CloudWatermarkDataJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.f18322a = q.a.a("groupList", "groupTranslate");
        c.b bVarD = B.d(List.class, WatermarkConfig.class);
        Xe.y yVar = Xe.y.f10170a;
        this.b = moshi.b(bVarD, yVar, "groupList");
        this.f18323c = moshi.b(String.class, yVar, "groupTranslate");
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // P8.l
    public final CloudWatermarkData fromJson(q reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        List<WatermarkConfig> listFromJson = null;
        String strFromJson = null;
        int i10 = -1;
        while (reader.e()) {
            int iQ = reader.q(this.f18322a);
            if (iQ == -1) {
                reader.s();
                reader.t();
            } else if (iQ == 0) {
                listFromJson = this.b.fromJson(reader);
                if (listFromJson == null) {
                    throw c.j("groupList", "groupList", reader);
                }
                i10 &= -2;
            } else if (iQ == 1) {
                strFromJson = this.f18323c.fromJson(reader);
                if (strFromJson == null) {
                    throw c.j("groupTranslate", "groupTranslate", reader);
                }
                i10 &= -3;
            } else {
                continue;
            }
        }
        reader.d();
        if (i10 == -4) {
            kotlin.jvm.internal.l.d(listFromJson, "null cannot be cast to non-null type kotlin.collections.List<com.xiaomi.camera.cloudwatermark.entity.WatermarkConfig>");
            kotlin.jvm.internal.l.d(strFromJson, "null cannot be cast to non-null type kotlin.String");
            return new CloudWatermarkData(listFromJson, strFromJson);
        }
        Constructor<CloudWatermarkData> declaredConstructor = this.d;
        if (declaredConstructor == null) {
            declaredConstructor = CloudWatermarkData.class.getDeclaredConstructor(List.class, String.class, Integer.TYPE, c.f8027c);
            this.d = declaredConstructor;
            kotlin.jvm.internal.l.e(declaredConstructor, "also(...)");
        }
        CloudWatermarkData cloudWatermarkDataNewInstance = declaredConstructor.newInstance(listFromJson, strFromJson, Integer.valueOf(i10), null);
        kotlin.jvm.internal.l.e(cloudWatermarkDataNewInstance, "newInstance(...)");
        return cloudWatermarkDataNewInstance;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
    @Override // P8.l
    public final void toJson(v writer, CloudWatermarkData cloudWatermarkData) throws IOException {
        CloudWatermarkData cloudWatermarkData2 = cloudWatermarkData;
        kotlin.jvm.internal.l.f(writer, "writer");
        if (cloudWatermarkData2 == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("groupList");
        this.b.toJson(writer, cloudWatermarkData2.f18321a);
        writer.f("groupTranslate");
        this.f18323c.toJson(writer, cloudWatermarkData2.b);
        writer.e();
    }

    public final String toString() {
        return C0644w3.h(40, "GeneratedJsonAdapter(CloudWatermarkData)");
    }
}

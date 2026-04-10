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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0015\u001a\u00020\nH\u0016J\u0010\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/xiaomi/camera/cloudwatermark/entity/WmItemJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudwatermark/entity/WmItem;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "", "listOfStringAdapter", "", "longAdapter", "", "booleanAdapter", "", "floatAdapter", "", "constructorRef", "Ljava/lang/reflect/Constructor;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloud-watermark_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmItemJsonAdapter extends l<WmItem> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q.a f18340a;
    public final l<String> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<List<String>> f18341c;
    public final l<Long> d;
    public final l<Boolean> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l<Float> f18342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile Constructor<WmItem> f18343g;

    public WmItemJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.f18340a = q.a.a("watermarkId", "name", "contentNameIds", "validFrom", "validTo", "imgUrl", "resUrl", "watermarkItemTranslate", "downloadSilently", "supportDeviceList", "unSupportDeviceList", "supportRegions", "unSupportRegions", "minWmVer", "minMiviPlgVer");
        Xe.y yVar = Xe.y.f10170a;
        this.b = moshi.b(String.class, yVar, "watermarkId");
        this.f18341c = moshi.b(B.d(List.class, String.class), yVar, "contentNameIds");
        this.d = moshi.b(Long.TYPE, yVar, "validFrom");
        this.e = moshi.b(Boolean.TYPE, yVar, "downloadSilently");
        this.f18342f = moshi.b(Float.TYPE, yVar, "minWmVer");
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // P8.l
    public final WmItem fromJson(q reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        kotlin.jvm.internal.l.f(reader, "reader");
        Long lFromJson = 0L;
        Boolean boolFromJson = Boolean.FALSE;
        Float fValueOf = Float.valueOf(0.0f);
        reader.b();
        String strFromJson = null;
        int i10 = -1;
        Long lFromJson2 = lFromJson;
        Float fFromJson = fValueOf;
        Float fFromJson2 = fFromJson;
        String strFromJson2 = null;
        List<String> listFromJson = null;
        List<String> listFromJson2 = null;
        String strFromJson3 = null;
        List<String> listFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        List<String> listFromJson4 = null;
        List<String> listFromJson5 = null;
        while (reader.e()) {
            List<String> list = listFromJson3;
            switch (reader.q(this.f18340a)) {
                case -1:
                    reader.s();
                    reader.t();
                    break;
                case 0:
                    strFromJson4 = this.b.fromJson(reader);
                    if (strFromJson4 == null) {
                        throw c.j("watermarkId", "watermarkId", reader);
                    }
                    i10 &= -2;
                    break;
                    break;
                case 1:
                    strFromJson5 = this.b.fromJson(reader);
                    if (strFromJson5 == null) {
                        throw c.j("name", "name", reader);
                    }
                    i10 &= -3;
                    break;
                    break;
                case 2:
                    listFromJson4 = this.f18341c.fromJson(reader);
                    if (listFromJson4 == null) {
                        throw c.j("contentNameIds", "contentNameIds", reader);
                    }
                    i10 &= -5;
                    break;
                    break;
                case 3:
                    lFromJson2 = this.d.fromJson(reader);
                    if (lFromJson2 == null) {
                        throw c.j("validFrom", "validFrom", reader);
                    }
                    i10 &= -9;
                    break;
                    break;
                case 4:
                    lFromJson = this.d.fromJson(reader);
                    if (lFromJson == null) {
                        throw c.j("validTo", "validTo", reader);
                    }
                    i10 &= -17;
                    break;
                    break;
                case 5:
                    strFromJson = this.b.fromJson(reader);
                    if (strFromJson == null) {
                        throw c.j("imgUrl", "imgUrl", reader);
                    }
                    i10 &= -33;
                    break;
                    break;
                case 6:
                    strFromJson2 = this.b.fromJson(reader);
                    if (strFromJson2 == null) {
                        throw c.j("resUrl", "resUrl", reader);
                    }
                    i10 &= -65;
                    break;
                    break;
                case 7:
                    strFromJson3 = this.b.fromJson(reader);
                    if (strFromJson3 == null) {
                        throw c.j("watermarkItemTranslate", "watermarkItemTranslate", reader);
                    }
                    i10 &= -129;
                    break;
                    break;
                case 8:
                    boolFromJson = this.e.fromJson(reader);
                    if (boolFromJson == null) {
                        throw c.j("downloadSilently", "downloadSilently", reader);
                    }
                    i10 &= -257;
                    break;
                    break;
                case 9:
                    listFromJson2 = this.f18341c.fromJson(reader);
                    if (listFromJson2 == null) {
                        throw c.j("supportDeviceList", "supportDeviceList", reader);
                    }
                    i10 &= -513;
                    break;
                    break;
                case 10:
                    listFromJson = this.f18341c.fromJson(reader);
                    if (listFromJson == null) {
                        throw c.j("unSupportDeviceList", "unSupportDeviceList", reader);
                    }
                    i10 &= -1025;
                    break;
                    break;
                case 11:
                    listFromJson5 = this.f18341c.fromJson(reader);
                    if (listFromJson5 == null) {
                        throw c.j("supportRegions", "supportRegions", reader);
                    }
                    i10 &= -2049;
                    break;
                    break;
                case 12:
                    listFromJson3 = this.f18341c.fromJson(reader);
                    if (listFromJson3 == null) {
                        throw c.j("unSupportRegions", "unSupportRegions", reader);
                    }
                    i10 &= -4097;
                    continue;
                    break;
                case 13:
                    fFromJson = this.f18342f.fromJson(reader);
                    if (fFromJson == null) {
                        throw c.j("minWmVer", "minWmVer", reader);
                    }
                    i10 &= -8193;
                    break;
                    break;
                case 14:
                    fFromJson2 = this.f18342f.fromJson(reader);
                    if (fFromJson2 == null) {
                        throw c.j("minMiviPlgVer", "minMiviPlgVer", reader);
                    }
                    i10 &= -16385;
                    break;
                    break;
            }
            listFromJson3 = list;
        }
        List<String> list2 = listFromJson3;
        reader.d();
        if (i10 != -32768) {
            List<String> list3 = listFromJson5;
            Constructor<WmItem> declaredConstructor = this.f18343g;
            if (declaredConstructor == null) {
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                declaredConstructor = WmItem.class.getDeclaredConstructor(String.class, String.class, List.class, cls, cls, String.class, String.class, String.class, cls2, List.class, List.class, List.class, List.class, cls3, cls3, Integer.TYPE, c.f8027c);
                this.f18343g = declaredConstructor;
                kotlin.jvm.internal.l.e(declaredConstructor, "also(...)");
            }
            List<String> list4 = listFromJson2;
            String str = strFromJson3;
            WmItem wmItemNewInstance = declaredConstructor.newInstance(strFromJson4, strFromJson5, listFromJson4, lFromJson2, lFromJson, strFromJson, strFromJson2, str, boolFromJson, list4, listFromJson, list3, list2, fFromJson, fFromJson2, Integer.valueOf(i10), null);
            kotlin.jvm.internal.l.e(wmItemNewInstance, "newInstance(...)");
            return wmItemNewInstance;
        }
        kotlin.jvm.internal.l.d(strFromJson4, "null cannot be cast to non-null type kotlin.String");
        kotlin.jvm.internal.l.d(strFromJson5, "null cannot be cast to non-null type kotlin.String");
        kotlin.jvm.internal.l.d(listFromJson4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        long jLongValue = lFromJson2.longValue();
        List<String> list5 = listFromJson5;
        long jLongValue2 = lFromJson.longValue();
        kotlin.jvm.internal.l.d(strFromJson, "null cannot be cast to non-null type kotlin.String");
        kotlin.jvm.internal.l.d(strFromJson2, "null cannot be cast to non-null type kotlin.String");
        kotlin.jvm.internal.l.d(strFromJson3, "null cannot be cast to non-null type kotlin.String");
        boolean zBooleanValue = boolFromJson.booleanValue();
        kotlin.jvm.internal.l.d(listFromJson2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        kotlin.jvm.internal.l.d(listFromJson, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        kotlin.jvm.internal.l.d(list5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        kotlin.jvm.internal.l.d(list2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        return new WmItem(strFromJson4, strFromJson5, listFromJson4, jLongValue, jLongValue2, strFromJson, strFromJson2, strFromJson3, zBooleanValue, listFromJson2, listFromJson, list5, list2, fFromJson.floatValue(), fFromJson2.floatValue());
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
    @Override // P8.l
    public final void toJson(v writer, WmItem wmItem) throws IOException {
        WmItem wmItem2 = wmItem;
        kotlin.jvm.internal.l.f(writer, "writer");
        if (wmItem2 == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("watermarkId");
        l<String> lVar = this.b;
        lVar.toJson(writer, wmItem2.f18328a);
        writer.f("name");
        lVar.toJson(writer, wmItem2.b);
        writer.f("contentNameIds");
        l<List<String>> lVar2 = this.f18341c;
        lVar2.toJson(writer, wmItem2.f18329c);
        writer.f("validFrom");
        Long lValueOf = Long.valueOf(wmItem2.d);
        l<Long> lVar3 = this.d;
        lVar3.toJson(writer, lValueOf);
        writer.f("validTo");
        lVar3.toJson(writer, Long.valueOf(wmItem2.e));
        writer.f("imgUrl");
        lVar.toJson(writer, wmItem2.f18330f);
        writer.f("resUrl");
        lVar.toJson(writer, wmItem2.f18331g);
        writer.f("watermarkItemTranslate");
        lVar.toJson(writer, wmItem2.f18332h);
        writer.f("downloadSilently");
        this.e.toJson(writer, Boolean.valueOf(wmItem2.f18333i));
        writer.f("supportDeviceList");
        lVar2.toJson(writer, wmItem2.f18334j);
        writer.f("unSupportDeviceList");
        lVar2.toJson(writer, wmItem2.f18335k);
        writer.f("supportRegions");
        lVar2.toJson(writer, wmItem2.f18336l);
        writer.f("unSupportRegions");
        lVar2.toJson(writer, wmItem2.f18337m);
        writer.f("minWmVer");
        Float fValueOf = Float.valueOf(wmItem2.f18338n);
        l<Float> lVar4 = this.f18342f;
        lVar4.toJson(writer, fValueOf);
        writer.f("minMiviPlgVer");
        lVar4.toJson(writer, Float.valueOf(wmItem2.f18339o));
        writer.e();
    }

    public final String toString() {
        return C0644w3.h(28, "GeneratedJsonAdapter(WmItem)");
    }
}

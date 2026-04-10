package com.xiaomi.camera.cloudfilter.entity;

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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudfilter/entity/CloudFilter;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "intAdapter", "", "stringAdapter", "", "listOfStringAdapter", "", "constructorRef", "Ljava/lang/reflect/Constructor;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CloudFilterJsonAdapter extends l<CloudFilter> {
    private volatile Constructor<CloudFilter> constructorRef;
    private final l<Integer> intAdapter;
    private final l<List<String>> listOfStringAdapter;
    private final q.a options;
    private final l<String> stringAdapter;

    public CloudFilterJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.options = q.a.a("filterId", "imgUrl", "newImgUrl", "initValue", "renderType", "extra", "resUrl", "name", "nameId", "isLeicaFilter", "filterType", "filterTypeIconUrl", "supportDeviceList", "unSupportDeviceList");
        Class cls = Integer.TYPE;
        Xe.y yVar = Xe.y.f10170a;
        this.intAdapter = moshi.b(cls, yVar, "filterId");
        this.stringAdapter = moshi.b(String.class, yVar, "imgUrl");
        this.listOfStringAdapter = moshi.b(B.d(List.class, String.class), yVar, "supportDeviceList");
    }

    public String toString() {
        return C0644w3.h(33, "GeneratedJsonAdapter(CloudFilter)");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: fromJson(LP8/q;)Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // P8.l
    public CloudFilter fromJson(q reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        String strFromJson = null;
        int i10 = -1;
        Integer numFromJson = 0;
        String strFromJson2 = null;
        List<String> listFromJson = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        String strFromJson8 = null;
        String strFromJson9 = null;
        String strFromJson10 = null;
        String strFromJson11 = null;
        List<String> listFromJson2 = null;
        while (reader.e()) {
            List<String> list = listFromJson;
            switch (reader.q(this.options)) {
                case -1:
                    reader.s();
                    reader.t();
                    break;
                case 0:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        throw c.j("filterId", "filterId", reader);
                    }
                    i10 &= -2;
                    break;
                    break;
                case 1:
                    strFromJson4 = this.stringAdapter.fromJson(reader);
                    if (strFromJson4 == null) {
                        throw c.j("imgUrl", "imgUrl", reader);
                    }
                    i10 &= -3;
                    break;
                    break;
                case 2:
                    strFromJson5 = this.stringAdapter.fromJson(reader);
                    if (strFromJson5 == null) {
                        throw c.j("newImgUrl", "newImgUrl", reader);
                    }
                    i10 &= -5;
                    break;
                    break;
                case 3:
                    strFromJson6 = this.stringAdapter.fromJson(reader);
                    if (strFromJson6 == null) {
                        throw c.j("initValue", "initValue", reader);
                    }
                    i10 &= -9;
                    break;
                    break;
                case 4:
                    strFromJson7 = this.stringAdapter.fromJson(reader);
                    if (strFromJson7 == null) {
                        throw c.j("renderType", "renderType", reader);
                    }
                    i10 &= -17;
                    break;
                    break;
                case 5:
                    strFromJson8 = this.stringAdapter.fromJson(reader);
                    if (strFromJson8 == null) {
                        throw c.j("extra", "extra", reader);
                    }
                    i10 &= -33;
                    break;
                    break;
                case 6:
                    strFromJson9 = this.stringAdapter.fromJson(reader);
                    if (strFromJson9 == null) {
                        throw c.j("resUrl", "resUrl", reader);
                    }
                    i10 &= -65;
                    break;
                    break;
                case 7:
                    strFromJson10 = this.stringAdapter.fromJson(reader);
                    if (strFromJson10 == null) {
                        throw c.j("name", "name", reader);
                    }
                    i10 &= -129;
                    break;
                    break;
                case 8:
                    strFromJson11 = this.stringAdapter.fromJson(reader);
                    if (strFromJson11 == null) {
                        throw c.j("nameId", "nameId", reader);
                    }
                    i10 &= -257;
                    break;
                    break;
                case 9:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        throw c.j("isLeicaFilter", "isLeicaFilter", reader);
                    }
                    i10 &= -513;
                    break;
                    break;
                case 10:
                    strFromJson2 = this.stringAdapter.fromJson(reader);
                    if (strFromJson2 == null) {
                        throw c.j("filterType", "filterType", reader);
                    }
                    i10 &= -1025;
                    break;
                    break;
                case 11:
                    strFromJson3 = this.stringAdapter.fromJson(reader);
                    if (strFromJson3 == null) {
                        throw c.j("filterTypeIconUrl", "filterTypeIconUrl", reader);
                    }
                    i10 &= -2049;
                    break;
                    break;
                case 12:
                    listFromJson = this.listOfStringAdapter.fromJson(reader);
                    if (listFromJson == null) {
                        throw c.j("supportDeviceList", "supportDeviceList", reader);
                    }
                    i10 &= -4097;
                    continue;
                    break;
                case 13:
                    listFromJson2 = this.listOfStringAdapter.fromJson(reader);
                    if (listFromJson2 == null) {
                        throw c.j("unSupportDeviceList", "unSupportDeviceList", reader);
                    }
                    i10 &= -8193;
                    break;
                    break;
            }
            listFromJson = list;
        }
        List<String> list2 = listFromJson;
        reader.d();
        if (i10 == -16384) {
            int iIntValue = numFromJson.intValue();
            kotlin.jvm.internal.l.d(strFromJson4, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson5, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson6, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson7, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson8, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson9, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson10, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson11, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson2, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson3, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(list2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            List<String> list3 = listFromJson2;
            kotlin.jvm.internal.l.d(list3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            return new CloudFilter(iIntValue, strFromJson4, strFromJson5, strFromJson6, strFromJson7, strFromJson8, strFromJson9, strFromJson10, strFromJson11, strFromJson, strFromJson2, strFromJson3, list2, list3);
        }
        String str = strFromJson3;
        Constructor<CloudFilter> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = Integer.TYPE;
            declaredConstructor = CloudFilter.class.getDeclaredConstructor(cls, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, List.class, List.class, cls, c.f8027c);
            this.constructorRef = declaredConstructor;
            kotlin.jvm.internal.l.e(declaredConstructor, "also(...)");
        }
        CloudFilter cloudFilterNewInstance = declaredConstructor.newInstance(numFromJson, strFromJson4, strFromJson5, strFromJson6, strFromJson7, strFromJson8, strFromJson9, strFromJson10, strFromJson11, strFromJson, strFromJson2, str, list2, listFromJson2, Integer.valueOf(i10), null);
        kotlin.jvm.internal.l.e(cloudFilterNewInstance, "newInstance(...)");
        return cloudFilterNewInstance;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: toJson(LP8/v;Ljava/lang/Object;)V */
    @Override // P8.l
    public void toJson(v writer, CloudFilter cloudFilter) throws IOException {
        kotlin.jvm.internal.l.f(writer, "writer");
        if (cloudFilter == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("filterId");
        this.intAdapter.toJson(writer, Integer.valueOf(cloudFilter.getFilterId()));
        writer.f("imgUrl");
        this.stringAdapter.toJson(writer, cloudFilter.getImgUrl());
        writer.f("newImgUrl");
        this.stringAdapter.toJson(writer, cloudFilter.getNewImgUrl());
        writer.f("initValue");
        this.stringAdapter.toJson(writer, cloudFilter.getInitValue());
        writer.f("renderType");
        this.stringAdapter.toJson(writer, cloudFilter.getRenderType());
        writer.f("extra");
        this.stringAdapter.toJson(writer, cloudFilter.getExtra());
        writer.f("resUrl");
        this.stringAdapter.toJson(writer, cloudFilter.getResUrl());
        writer.f("name");
        this.stringAdapter.toJson(writer, cloudFilter.getName());
        writer.f("nameId");
        this.stringAdapter.toJson(writer, cloudFilter.getNameId());
        writer.f("isLeicaFilter");
        this.stringAdapter.toJson(writer, cloudFilter.isLeicaFilter());
        writer.f("filterType");
        this.stringAdapter.toJson(writer, cloudFilter.getFilterType());
        writer.f("filterTypeIconUrl");
        this.stringAdapter.toJson(writer, cloudFilter.getFilterTypeIconUrl());
        writer.f("supportDeviceList");
        this.listOfStringAdapter.toJson(writer, cloudFilter.getSupportDeviceList());
        writer.f("unSupportDeviceList");
        this.listOfStringAdapter.toJson(writer, cloudFilter.getUnSupportDeviceList());
        writer.e();
    }
}

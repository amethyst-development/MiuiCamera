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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0011\u001a\u00020\nH\u0016J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/DataFilterJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudfilter/entity/DataFilter;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "", "intAdapter", "", "listOfIntAdapter", "", "constructorRef", "Ljava/lang/reflect/Constructor;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DataFilterJsonAdapter extends l<DataFilter> {
    private volatile Constructor<DataFilter> constructorRef;
    private final l<Integer> intAdapter;
    private final l<List<Integer>> listOfIntAdapter;
    private final q.a options;
    private final l<String> stringAdapter;

    public DataFilterJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.options = q.a.a("moduleName", "categoryType", "moduleType", "frontFilterList", "backFilterList");
        Xe.y yVar = Xe.y.f10170a;
        this.stringAdapter = moshi.b(String.class, yVar, "moduleName");
        this.intAdapter = moshi.b(Integer.TYPE, yVar, "categoryType");
        this.listOfIntAdapter = moshi.b(B.d(List.class, Integer.class), yVar, "frontFilterList");
    }

    public String toString() {
        return C0644w3.h(32, "GeneratedJsonAdapter(DataFilter)");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: fromJson(LP8/q;)Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // P8.l
    public DataFilter fromJson(q reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        String strFromJson = null;
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        List<Integer> listFromJson = null;
        List<Integer> listFromJson2 = null;
        int i10 = -1;
        while (reader.e()) {
            int iQ = reader.q(this.options);
            if (iQ == -1) {
                reader.s();
                reader.t();
            } else if (iQ == 0) {
                strFromJson = this.stringAdapter.fromJson(reader);
                if (strFromJson == null) {
                    throw c.j("moduleName", "moduleName", reader);
                }
            } else if (iQ == 1) {
                numFromJson = this.intAdapter.fromJson(reader);
                if (numFromJson == null) {
                    throw c.j("categoryType", "categoryType", reader);
                }
            } else if (iQ == 2) {
                numFromJson2 = this.intAdapter.fromJson(reader);
                if (numFromJson2 == null) {
                    throw c.j("moduleType", "moduleType", reader);
                }
            } else if (iQ == 3) {
                listFromJson = this.listOfIntAdapter.fromJson(reader);
                if (listFromJson == null) {
                    throw c.j("frontFilterList", "frontFilterList", reader);
                }
                i10 &= -9;
            } else if (iQ == 4) {
                listFromJson2 = this.listOfIntAdapter.fromJson(reader);
                if (listFromJson2 == null) {
                    throw c.j("backFilterList", "backFilterList", reader);
                }
                i10 &= -17;
            } else {
                continue;
            }
        }
        reader.d();
        if (i10 == -25) {
            if (strFromJson == null) {
                throw c.e("moduleName", "moduleName", reader);
            }
            if (numFromJson == null) {
                throw c.e("categoryType", "categoryType", reader);
            }
            int iIntValue = numFromJson.intValue();
            if (numFromJson2 == null) {
                throw c.e("moduleType", "moduleType", reader);
            }
            int iIntValue2 = numFromJson2.intValue();
            kotlin.jvm.internal.l.d(listFromJson, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
            kotlin.jvm.internal.l.d(listFromJson2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
            return new DataFilter(strFromJson, iIntValue, iIntValue2, listFromJson, listFromJson2);
        }
        Constructor<DataFilter> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = Integer.TYPE;
            declaredConstructor = DataFilter.class.getDeclaredConstructor(String.class, cls, cls, List.class, List.class, cls, c.f8027c);
            this.constructorRef = declaredConstructor;
            kotlin.jvm.internal.l.e(declaredConstructor, "also(...)");
        }
        if (strFromJson == null) {
            throw c.e("moduleName", "moduleName", reader);
        }
        if (numFromJson == null) {
            throw c.e("categoryType", "categoryType", reader);
        }
        if (numFromJson2 == null) {
            throw c.e("moduleType", "moduleType", reader);
        }
        DataFilter dataFilterNewInstance = declaredConstructor.newInstance(strFromJson, numFromJson, numFromJson2, listFromJson, listFromJson2, Integer.valueOf(i10), null);
        kotlin.jvm.internal.l.e(dataFilterNewInstance, "newInstance(...)");
        return dataFilterNewInstance;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: toJson(LP8/v;Ljava/lang/Object;)V */
    @Override // P8.l
    public void toJson(v writer, DataFilter dataFilter) throws IOException {
        kotlin.jvm.internal.l.f(writer, "writer");
        if (dataFilter == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("moduleName");
        this.stringAdapter.toJson(writer, dataFilter.getModuleName());
        writer.f("categoryType");
        this.intAdapter.toJson(writer, Integer.valueOf(dataFilter.getCategoryType()));
        writer.f("moduleType");
        this.intAdapter.toJson(writer, Integer.valueOf(dataFilter.getModuleType()));
        writer.f("frontFilterList");
        this.listOfIntAdapter.toJson(writer, dataFilter.getFrontFilterList());
        writer.f("backFilterList");
        this.listOfIntAdapter.toJson(writer, dataFilter.getBackFilterList());
        writer.e();
    }
}

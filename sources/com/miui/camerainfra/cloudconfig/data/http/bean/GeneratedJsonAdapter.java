package com.miui.camerainfra.cloudconfig.data.http.bean;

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

/* JADX INFO: renamed from: com.miui.camerainfra.cloudconfig.data.http.bean.BizCloudConfigBeanJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/miui/camerainfra/cloudconfig/data/http/bean/BizCloudConfigBeanJsonAdapter;", "LP8/l;", "Lcom/miui/camerainfra/cloudconfig/data/http/bean/BizCloudConfigBean;", "LP8/y;", "moshi", "<init>", "(LP8/y;)V", "cloud-config-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class GeneratedJsonAdapter extends l<BizCloudConfigBean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q.a f18065a;
    public final l<String> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<Long> f18066c;
    public final l<List<Condition>> d;
    public volatile Constructor<BizCloudConfigBean> e;

    public GeneratedJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.f18065a = q.a.a("moduleKey", "version", "ruleId", "itemKey", "conditionList", "content");
        Xe.y yVar = Xe.y.f10170a;
        this.b = moshi.b(String.class, yVar, "moduleKey");
        this.f18066c = moshi.b(Long.TYPE, yVar, "version");
        this.d = moshi.b(B.d(List.class, Condition.class), yVar, "conditionList");
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // P8.l
    public final BizCloudConfigBean fromJson(q reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        int i10 = -1;
        Long lFromJson = 0L;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        List<Condition> listFromJson = null;
        String strFromJson4 = null;
        while (reader.e()) {
            switch (reader.q(this.f18065a)) {
                case -1:
                    reader.s();
                    reader.t();
                    break;
                case 0:
                    strFromJson = this.b.fromJson(reader);
                    if (strFromJson == null) {
                        throw c.j("moduleKey", "moduleKey", reader);
                    }
                    i10 &= -2;
                    break;
                    break;
                case 1:
                    lFromJson = this.f18066c.fromJson(reader);
                    if (lFromJson == null) {
                        throw c.j("version", "version", reader);
                    }
                    i10 &= -3;
                    break;
                    break;
                case 2:
                    strFromJson2 = this.b.fromJson(reader);
                    if (strFromJson2 == null) {
                        throw c.j("ruleId", "ruleId", reader);
                    }
                    i10 &= -5;
                    break;
                    break;
                case 3:
                    strFromJson3 = this.b.fromJson(reader);
                    if (strFromJson3 == null) {
                        throw c.j("itemKey", "itemKey", reader);
                    }
                    i10 &= -9;
                    break;
                    break;
                case 4:
                    listFromJson = this.d.fromJson(reader);
                    if (listFromJson == null) {
                        throw c.j("conditionList", "conditionList", reader);
                    }
                    i10 &= -17;
                    break;
                    break;
                case 5:
                    strFromJson4 = this.b.fromJson(reader);
                    if (strFromJson4 == null) {
                        throw c.j("content", "content", reader);
                    }
                    i10 &= -33;
                    break;
                    break;
            }
        }
        reader.d();
        if (i10 == -64) {
            kotlin.jvm.internal.l.d(strFromJson, "null cannot be cast to non-null type kotlin.String");
            long jLongValue = lFromJson.longValue();
            kotlin.jvm.internal.l.d(strFromJson2, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(strFromJson3, "null cannot be cast to non-null type kotlin.String");
            kotlin.jvm.internal.l.d(listFromJson, "null cannot be cast to non-null type kotlin.collections.List<com.miui.camerainfra.cloudconfig.data.http.bean.Condition>");
            kotlin.jvm.internal.l.d(strFromJson4, "null cannot be cast to non-null type kotlin.String");
            return new BizCloudConfigBean(strFromJson, jLongValue, strFromJson2, strFromJson3, listFromJson, strFromJson4);
        }
        Constructor<BizCloudConfigBean> declaredConstructor = this.e;
        if (declaredConstructor == null) {
            declaredConstructor = BizCloudConfigBean.class.getDeclaredConstructor(String.class, Long.TYPE, String.class, String.class, List.class, String.class, Integer.TYPE, c.f8027c);
            this.e = declaredConstructor;
            kotlin.jvm.internal.l.e(declaredConstructor, "BizCloudConfigBean::clas…his.constructorRef = it }");
        }
        BizCloudConfigBean bizCloudConfigBeanNewInstance = declaredConstructor.newInstance(strFromJson, lFromJson, strFromJson2, strFromJson3, listFromJson, strFromJson4, Integer.valueOf(i10), null);
        kotlin.jvm.internal.l.e(bizCloudConfigBeanNewInstance, "localConstructor.newInst…torMarker */ null\n      )");
        return bizCloudConfigBeanNewInstance;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
    @Override // P8.l
    public final void toJson(v writer, BizCloudConfigBean bizCloudConfigBean) throws IOException {
        BizCloudConfigBean bizCloudConfigBean2 = bizCloudConfigBean;
        kotlin.jvm.internal.l.f(writer, "writer");
        if (bizCloudConfigBean2 == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("moduleKey");
        String str = bizCloudConfigBean2.f18062a;
        l<String> lVar = this.b;
        lVar.toJson(writer, str);
        writer.f("version");
        this.f18066c.toJson(writer, Long.valueOf(bizCloudConfigBean2.b));
        writer.f("ruleId");
        lVar.toJson(writer, bizCloudConfigBean2.f18063c);
        writer.f("itemKey");
        lVar.toJson(writer, bizCloudConfigBean2.d);
        writer.f("conditionList");
        this.d.toJson(writer, bizCloudConfigBean2.e);
        writer.f("content");
        lVar.toJson(writer, bizCloudConfigBean2.f18064f);
        writer.e();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("GeneratedJsonAdapter(BizCloudConfigBean)");
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}

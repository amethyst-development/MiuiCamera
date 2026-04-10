package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import A.C0644w3;
import P8.B;
import P8.l;
import P8.q;
import P8.v;
import P8.y;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000f\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/ModeAbilityJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/ModeAbility;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "nullableStringAdapter", "", "nullableListOfStringAdapter", "", "nullableSupportSizeObjectAdapter", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/SupportSizeObject;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModeAbilityJsonAdapter extends l<ModeAbility> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q.a f18299a;
    public final l<String> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<List<String>> f18300c;
    public final l<SupportSizeObject> d;

    public ModeAbilityJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.f18299a = q.a.a("roleName", "supportFunctionList", "supportSizeObject");
        Xe.y yVar = Xe.y.f10170a;
        this.b = moshi.b(String.class, yVar, "roleName");
        this.f18300c = moshi.b(B.d(List.class, String.class), yVar, "supportFunctionList");
        this.d = moshi.b(SupportSizeObject.class, yVar, "supportSizeObject");
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // P8.l
    public final ModeAbility fromJson(q reader) throws IOException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        String strFromJson = null;
        List<String> listFromJson = null;
        SupportSizeObject supportSizeObjectFromJson = null;
        while (reader.e()) {
            int iQ = reader.q(this.f18299a);
            if (iQ == -1) {
                reader.s();
                reader.t();
            } else if (iQ == 0) {
                strFromJson = this.b.fromJson(reader);
            } else if (iQ == 1) {
                listFromJson = this.f18300c.fromJson(reader);
            } else if (iQ == 2) {
                supportSizeObjectFromJson = this.d.fromJson(reader);
            }
        }
        reader.d();
        return new ModeAbility(strFromJson, listFromJson, supportSizeObjectFromJson);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
    @Override // P8.l
    public final void toJson(v writer, ModeAbility modeAbility) throws IOException {
        ModeAbility modeAbility2 = modeAbility;
        kotlin.jvm.internal.l.f(writer, "writer");
        if (modeAbility2 == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("roleName");
        this.b.toJson(writer, modeAbility2.f18297a);
        writer.f("supportFunctionList");
        this.f18300c.toJson(writer, modeAbility2.b);
        writer.f("supportSizeObject");
        this.d.toJson(writer, modeAbility2.f18298c);
        writer.e();
    }

    public final String toString() {
        return C0644w3.h(33, "GeneratedJsonAdapter(ModeAbility)");
    }
}

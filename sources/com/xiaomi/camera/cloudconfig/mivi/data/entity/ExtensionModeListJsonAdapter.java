package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import A.C0644w3;
import P8.B;
import P8.l;
import P8.q;
import P8.v;
import P8.y;
import Q8.c;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/ExtensionModeListJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/ExtensionModeList;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "nullableListOfStringAdapter", "", "", "nullableListOfModeAbilityAdapter", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/ModeAbility;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExtensionModeListJsonAdapter extends l<ExtensionModeList> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q.a f18285a;
    public final l<List<String>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<List<ModeAbility>> f18286c;

    public ExtensionModeListJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.f18285a = q.a.a("mode", "modeAbility");
        c.b bVarD = B.d(List.class, String.class);
        Xe.y yVar = Xe.y.f10170a;
        this.b = moshi.b(bVarD, yVar, "mode");
        this.f18286c = moshi.b(B.d(List.class, ModeAbility.class), yVar, "modeAbility");
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // P8.l
    public final ExtensionModeList fromJson(q reader) throws IOException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        List<String> listFromJson = null;
        List<ModeAbility> listFromJson2 = null;
        while (reader.e()) {
            int iQ = reader.q(this.f18285a);
            if (iQ == -1) {
                reader.s();
                reader.t();
            } else if (iQ == 0) {
                listFromJson = this.b.fromJson(reader);
            } else if (iQ == 1) {
                listFromJson2 = this.f18286c.fromJson(reader);
            }
        }
        reader.d();
        return new ExtensionModeList(listFromJson, listFromJson2);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
    @Override // P8.l
    public final void toJson(v writer, ExtensionModeList extensionModeList) throws IOException {
        ExtensionModeList extensionModeList2 = extensionModeList;
        kotlin.jvm.internal.l.f(writer, "writer");
        if (extensionModeList2 == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("mode");
        this.b.toJson(writer, extensionModeList2.f18284a);
        writer.f("modeAbility");
        this.f18286c.toJson(writer, extensionModeList2.b);
        writer.e();
    }

    public final String toString() {
        return C0644w3.h(39, "GeneratedJsonAdapter(ExtensionModeList)");
    }
}

package com.xiaomi.camera.cloudfilter.entity;

import A.C0644w3;
import P8.l;
import P8.q;
import P8.v;
import P8.y;
import Q8.c;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/CategoryFilterJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudfilter/entity/CategoryFilter;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "intAdapter", "", "stringAdapter", "", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CategoryFilterJsonAdapter extends l<CategoryFilter> {
    private final l<Integer> intAdapter;
    private final q.a options;
    private final l<String> stringAdapter;

    public CategoryFilterJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.options = q.a.a(TtmlNode.ATTR_ID, "name", "nameId");
        Class cls = Integer.TYPE;
        Xe.y yVar = Xe.y.f10170a;
        this.intAdapter = moshi.b(cls, yVar, TtmlNode.ATTR_ID);
        this.stringAdapter = moshi.b(String.class, yVar, "name");
    }

    public String toString() {
        return C0644w3.h(36, "GeneratedJsonAdapter(CategoryFilter)");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: fromJson(LP8/q;)Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // P8.l
    public CategoryFilter fromJson(q reader) throws IOException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        Integer numFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (reader.e()) {
            int iQ = reader.q(this.options);
            if (iQ == -1) {
                reader.s();
                reader.t();
            } else if (iQ == 0) {
                numFromJson = this.intAdapter.fromJson(reader);
                if (numFromJson == null) {
                    throw c.j(TtmlNode.ATTR_ID, TtmlNode.ATTR_ID, reader);
                }
            } else if (iQ == 1) {
                strFromJson = this.stringAdapter.fromJson(reader);
                if (strFromJson == null) {
                    throw c.j("name", "name", reader);
                }
            } else if (iQ == 2 && (strFromJson2 = this.stringAdapter.fromJson(reader)) == null) {
                throw c.j("nameId", "nameId", reader);
            }
        }
        reader.d();
        if (numFromJson == null) {
            throw c.e(TtmlNode.ATTR_ID, TtmlNode.ATTR_ID, reader);
        }
        int iIntValue = numFromJson.intValue();
        if (strFromJson == null) {
            throw c.e("name", "name", reader);
        }
        if (strFromJson2 != null) {
            return new CategoryFilter(iIntValue, strFromJson, strFromJson2);
        }
        throw c.e("nameId", "nameId", reader);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: toJson(LP8/v;Ljava/lang/Object;)V */
    @Override // P8.l
    public void toJson(v writer, CategoryFilter categoryFilter) throws IOException {
        kotlin.jvm.internal.l.f(writer, "writer");
        if (categoryFilter == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f(TtmlNode.ATTR_ID);
        this.intAdapter.toJson(writer, Integer.valueOf(categoryFilter.getId()));
        writer.f("name");
        this.stringAdapter.toJson(writer, categoryFilter.getName());
        writer.f("nameId");
        this.stringAdapter.toJson(writer, categoryFilter.getNameId());
        writer.e();
    }
}

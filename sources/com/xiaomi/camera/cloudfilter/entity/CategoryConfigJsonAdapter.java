package com.xiaomi.camera.cloudfilter.entity;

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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/CategoryConfigJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudfilter/entity/CategoryConfig;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "", "listOfCategoryFilterAdapter", "", "Lcom/xiaomi/camera/cloudfilter/entity/CategoryFilter;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CategoryConfigJsonAdapter extends l<CategoryConfig> {
    private final l<List<CategoryFilter>> listOfCategoryFilterAdapter;
    private final q.a options;
    private final l<String> stringAdapter;

    public CategoryConfigJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.options = q.a.a("translation", "categoryList");
        Xe.y yVar = Xe.y.f10170a;
        this.stringAdapter = moshi.b(String.class, yVar, "translation");
        this.listOfCategoryFilterAdapter = moshi.b(B.d(List.class, CategoryFilter.class), yVar, "categoryList");
    }

    public String toString() {
        return C0644w3.h(36, "GeneratedJsonAdapter(CategoryConfig)");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: fromJson(LP8/q;)Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // P8.l
    public CategoryConfig fromJson(q reader) throws IOException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        String strFromJson = null;
        List<CategoryFilter> listFromJson = null;
        while (reader.e()) {
            int iQ = reader.q(this.options);
            if (iQ == -1) {
                reader.s();
                reader.t();
            } else if (iQ == 0) {
                strFromJson = this.stringAdapter.fromJson(reader);
                if (strFromJson == null) {
                    throw c.j("translation", "translation", reader);
                }
            } else if (iQ == 1 && (listFromJson = this.listOfCategoryFilterAdapter.fromJson(reader)) == null) {
                throw c.j("categoryList", "categoryList", reader);
            }
        }
        reader.d();
        if (strFromJson == null) {
            throw c.e("translation", "translation", reader);
        }
        if (listFromJson != null) {
            return new CategoryConfig(strFromJson, listFromJson);
        }
        throw c.e("categoryList", "categoryList", reader);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: toJson(LP8/v;Ljava/lang/Object;)V */
    @Override // P8.l
    public void toJson(v writer, CategoryConfig categoryConfig) throws IOException {
        kotlin.jvm.internal.l.f(writer, "writer");
        if (categoryConfig == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("translation");
        this.stringAdapter.toJson(writer, categoryConfig.getTranslation());
        writer.f("categoryList");
        this.listOfCategoryFilterAdapter.toJson(writer, categoryConfig.getCategoryList());
        writer.e();
    }
}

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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterDataJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterData;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "categoryConfigAdapter", "Lcom/xiaomi/camera/cloudfilter/entity/CategoryConfig;", "filterConfigAdapter", "Lcom/xiaomi/camera/cloudfilter/entity/FilterConfig;", "moduleConfigAdapter", "Lcom/xiaomi/camera/cloudfilter/entity/ModuleConfig;", "listOfDataFilterAdapter", "", "Lcom/xiaomi/camera/cloudfilter/entity/DataFilter;", "toString", "", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CloudFilterDataJsonAdapter extends l<CloudFilterData> {
    private final l<CategoryConfig> categoryConfigAdapter;
    private final l<FilterConfig> filterConfigAdapter;
    private final l<List<DataFilter>> listOfDataFilterAdapter;
    private final l<ModuleConfig> moduleConfigAdapter;
    private final q.a options;

    public CloudFilterDataJsonAdapter(y moshi) {
        kotlin.jvm.internal.l.f(moshi, "moshi");
        this.options = q.a.a("categoryConfig", "filterConfig", "moduleConfig", "data");
        Xe.y yVar = Xe.y.f10170a;
        this.categoryConfigAdapter = moshi.b(CategoryConfig.class, yVar, "categoryConfig");
        this.filterConfigAdapter = moshi.b(FilterConfig.class, yVar, "filterConfig");
        this.moduleConfigAdapter = moshi.b(ModuleConfig.class, yVar, "moduleConfig");
        this.listOfDataFilterAdapter = moshi.b(B.d(List.class, DataFilter.class), yVar, "data");
    }

    public String toString() {
        return C0644w3.h(37, "GeneratedJsonAdapter(CloudFilterData)");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: fromJson(LP8/q;)Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // P8.l
    public CloudFilterData fromJson(q reader) throws IOException {
        kotlin.jvm.internal.l.f(reader, "reader");
        reader.b();
        CategoryConfig categoryConfigFromJson = null;
        FilterConfig filterConfigFromJson = null;
        ModuleConfig moduleConfigFromJson = null;
        List<DataFilter> listFromJson = null;
        while (reader.e()) {
            int iQ = reader.q(this.options);
            if (iQ == -1) {
                reader.s();
                reader.t();
            } else if (iQ == 0) {
                categoryConfigFromJson = this.categoryConfigAdapter.fromJson(reader);
                if (categoryConfigFromJson == null) {
                    throw c.j("categoryConfig", "categoryConfig", reader);
                }
            } else if (iQ == 1) {
                filterConfigFromJson = this.filterConfigAdapter.fromJson(reader);
                if (filterConfigFromJson == null) {
                    throw c.j("filterConfig", "filterConfig", reader);
                }
            } else if (iQ == 2) {
                moduleConfigFromJson = this.moduleConfigAdapter.fromJson(reader);
                if (moduleConfigFromJson == null) {
                    throw c.j("moduleConfig", "moduleConfig", reader);
                }
            } else if (iQ == 3 && (listFromJson = this.listOfDataFilterAdapter.fromJson(reader)) == null) {
                throw c.j("data_", "data", reader);
            }
        }
        reader.d();
        if (categoryConfigFromJson == null) {
            throw c.e("categoryConfig", "categoryConfig", reader);
        }
        if (filterConfigFromJson == null) {
            throw c.e("filterConfig", "filterConfig", reader);
        }
        if (moduleConfigFromJson == null) {
            throw c.e("moduleConfig", "moduleConfig", reader);
        }
        if (listFromJson != null) {
            return new CloudFilterData(categoryConfigFromJson, filterConfigFromJson, moduleConfigFromJson, listFromJson);
        }
        throw c.e("data_", "data", reader);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: toJson(LP8/v;Ljava/lang/Object;)V */
    @Override // P8.l
    public void toJson(v writer, CloudFilterData cloudFilterData) throws IOException {
        kotlin.jvm.internal.l.f(writer, "writer");
        if (cloudFilterData == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.f("categoryConfig");
        this.categoryConfigAdapter.toJson(writer, cloudFilterData.getCategoryConfig());
        writer.f("filterConfig");
        this.filterConfigAdapter.toJson(writer, cloudFilterData.getFilterConfig());
        writer.f("moduleConfig");
        this.moduleConfigAdapter.toJson(writer, cloudFilterData.getModuleConfig());
        writer.f("data");
        this.listOfDataFilterAdapter.toJson(writer, cloudFilterData.getData());
        writer.e();
    }
}

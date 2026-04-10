package com.miui.camerainfra.debug.cloudconfig.data;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/miui/camerainfra/debug/cloudconfig/data/DebugCloudConfigBean;", "Landroid/os/Parcelable;", "debug-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DebugCloudConfigBean implements Parcelable {
    public static final Parcelable.Creator<DebugCloudConfigBean> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18082a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18083c;

    public static final class a implements Parcelable.Creator<DebugCloudConfigBean> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DebugCloudConfigBean createFromParcel(Parcel parcel) {
            l.f(parcel, "parcel");
            return new DebugCloudConfigBean(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DebugCloudConfigBean[] newArray(int i10) {
            return new DebugCloudConfigBean[i10];
        }
    }

    public DebugCloudConfigBean(String moduleKey, String itemKey, String content) {
        l.f(moduleKey, "moduleKey");
        l.f(itemKey, "itemKey");
        l.f(content, "content");
        this.f18082a = moduleKey;
        this.b = itemKey;
        this.f18083c = content;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i10) {
        l.f(out, "out");
        out.writeString(this.f18082a);
        out.writeString(this.b);
        out.writeString(this.f18083c);
    }
}

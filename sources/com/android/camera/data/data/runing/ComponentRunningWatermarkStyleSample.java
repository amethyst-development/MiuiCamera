package com.android.camera.data.data.runing;

import androidx.annotation.Keep;
import com.android.camera.data.data.a;
import com.android.camera.data.data.c;
import com.android.camera.data.data.d;
import com.android.camera.data.data.l;
import com.android.camera.jacoco.JacocoForceIgnore;
import f0.s0;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0017J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0016J\u0006\u0010\u0012\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bJ\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0016¨\u0006\u0019"}, d2 = {"Lcom/android/camera/data/data/runing/ComponentRunningWatermarkStyleSample;", "Lcom/android/camera/data/data/ComponentData;", "Lcom/android/camera/data/data/DataPluginClear;", "dataItemRunning", "Lcom/android/camera/data/data/runing/DataItemRunning;", "<init>", "(Lcom/android/camera/data/data/runing/DataItemRunning;)V", "getTag", "", "getDisplayTitleString", "", "getKey", "mode", "getDefaultValue", "currentMode", "getItems", "", "Lcom/android/camera/data/data/ComponentDataItem;", "getWatermarkStyleSample", "setWatermarkStyleSample", "", "stylePath", "clear", "v", "Lcom/android/camera/data/data/ClearData;", "component_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ComponentRunningWatermarkStyleSample extends c implements l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentRunningWatermarkStyleSample(s0 dataItemRunning) {
        super(dataItemRunning);
        kotlin.jvm.internal.l.f(dataItemRunning, "dataItemRunning");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: clear(Ljava/lang/Object;)V */
    @Override // com.android.camera.data.data.l
    public void clear(a v2) {
        kotlin.jvm.internal.l.f(v2, "v");
    }

    @Override // com.android.camera.data.data.c
    public String getDefaultValue(int currentMode) {
        return "";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public List<d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public String getKey(int mode) {
        return "pref_watermark_style_sample";
    }

    @Override // com.android.camera.data.data.c
    public String getTag() {
        return "ComponentRunningWatermarkStyleSample";
    }

    public final String getWatermarkStyleSample() {
        String strL = this.mParentDataItem.l("pref_watermark_style_sample", "");
        kotlin.jvm.internal.l.e(strL, "getString(...)");
        return strL;
    }

    public final void setWatermarkStyleSample(String stylePath) {
        kotlin.jvm.internal.l.f(stylePath, "stylePath");
        this.mParentDataItem.q("pref_watermark_style_sample", stylePath);
    }
}

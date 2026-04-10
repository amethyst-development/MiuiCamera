package f0;

import A.C0581k;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.camera.basic.Global;
import f0.w0;
import java.util.ArrayList;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends com.android.camera.data.data.c implements w0, com.android.camera.data.data.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21906a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21907c;
    public int d;
    public int e;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        w0.a aVar2 = aVar;
        int i10 = aVar2.d;
        this.f21906a = i10 == 0 || i10 == 8;
        if (this.b == 0.0f || aVar2.e == 4) {
            this.b = Global.getApplication().getResources().getDimensionPixelSize(O9.b.video_prompter_adjust_default_text_size);
            this.d = 24;
            this.f21907c = 16;
            this.e = 14;
        }
    }

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        this.b = 0.0f;
        this.f21907c = 0;
        this.d = 0;
        this.e = 0;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return Boolean.toString(false);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        return new ArrayList();
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (i10 == 162) {
            return "pref_video_prompter_key";
        }
        com.android.camera.data.data.o.O(i10);
        com.android.camera.data.data.o.R(i10);
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningVideoPrompter";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.K4() && i10 == 162 && this.f21906a && !((Boolean) T3.a.impl().map(new C0581k(10)).orElse(Boolean.FALSE)).booleanValue()) {
            return com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(i10));
        }
        return false;
    }
}

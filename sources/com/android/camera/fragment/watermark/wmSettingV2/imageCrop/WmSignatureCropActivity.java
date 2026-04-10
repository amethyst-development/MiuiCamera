package com.android.camera.fragment.watermark.wmSettingV2.imageCrop;

import Xb.C1116f;
import Xb.u;
import android.os.Bundle;
import com.android.camera.R;
import com.xiaomi.cam.watermark.b;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AppCompatActivity;
import n9.C3012E;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/imageCrop/WmSignatureCropActivity;", "Lmiuix/appcompat/app/AppCompatActivity;", "<init>", "()V", "watermarkItem", "Lcom/xiaomi/cam/watermark/WatermarkItem;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmSignatureCropActivity extends AppCompatActivity {
    public final b e = C3012E.f26691a.a();

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.e6z);
        if (!M9.b.a(this)) {
            finish();
            return;
        }
        if (C1116f.n(getIntent())) {
            setShowWhenLocked(true);
        }
        WmFragmentSignatureCrop wmFragmentSignatureCrop = new WmFragmentSignatureCrop();
        u.b(getSupportFragmentManager(), R.id.crop_layout_root, wmFragmentSignatureCrop, wmFragmentSignatureCrop.getTag());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        b bVar = this.e;
        String strZ = bVar != null ? bVar.z() : null;
        b bVarA = C3012E.f26691a.a();
        if (l.a(strZ, bVarA != null ? bVarA.z() : null)) {
            return;
        }
        finish();
    }
}

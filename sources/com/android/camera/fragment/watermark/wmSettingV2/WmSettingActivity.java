package com.android.camera.fragment.watermark.wmSettingV2;

import I2.InterfaceC0884a;
import V3.j1;
import We.s;
import android.content.Context;
import android.util.SparseArray;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.android.camera.R;
import com.android.camera.fragment.settings.PreferenceExtraActivity;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.DialogStatusData;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog.TextEditDialog;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu.TextStatusData;
import com.android.camera.log.Log;
import com.xiaomi.cam.watermark.b;
import com.xiaomi.camera.basic.Global;
import miuix.appcompat.app.m;
import n9.C3012E;
import org.json.JSONException;
import r5.c;

/* JADX INFO: loaded from: classes2.dex */
public class WmSettingActivity extends PreferenceExtraActivity implements InterfaceC0884a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WmSettingPreviewFragment f15128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WmSettingFragment f15129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SparseArray<DialogStatusData> f15130j = new SparseArray<>();

    @Override // I2.InterfaceC0884a
    public final void Af() {
        SparseArray<DialogStatusData> sparseArray = this.f15130j;
        DialogStatusData dialogStatusData = sparseArray.get(0);
        if (dialogStatusData == null) {
            dialogStatusData = new DialogStatusData();
            dialogStatusData.f15333a = -1;
            dialogStatusData.b = 0.0f;
            dialogStatusData.f15334c = false;
            dialogStatusData.d = false;
            dialogStatusData.e = false;
            dialogStatusData.f15335f = false;
            dialogStatusData.f15281j = 1.0f;
            dialogStatusData.f15282k = 0.0f;
            dialogStatusData.f15279h = 0.0f;
            dialogStatusData.f15280i = 0.0f;
            dialogStatusData.f15286o = new TextStatusData[0];
            sparseArray.put(0, dialogStatusData);
        }
        String string = Global.getContext().getString(R.string.gp3);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("fragment:text_edit");
        if (fragmentFindFragmentByTag != null) {
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
        }
        fragmentTransactionBeginTransaction.addToBackStack(null);
        TextEditDialog textEditDialog = new TextEditDialog(dialogStatusData, string);
        textEditDialog.f15303m = this;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (textEditDialog.f15288a) {
            return;
        }
        try {
            if (supportFragmentManager != null) {
                textEditDialog.f15288a = true;
                textEditDialog.show(supportFragmentManager, "fragment:text_edit");
            } else {
                Log.e("GalleryDialogFragment", "null FragmentManager", new Object[0]);
            }
        } catch (IllegalStateException e) {
            Log.w("GalleryDialogFragment", "%s : showAllowingStateLoss ignore:%s", TextEditDialog.class.getCanonicalName(), e);
        }
    }

    @Override // com.android.camera.fragment.settings.BasePreferenceActivity
    public final void Ki() {
        setContentView(R.layout.e70);
        j1.A9();
        if (c.f(this)) {
            this.f14550f = getIntent().getIntExtra("from_where", 0);
            this.f15128h = new WmSettingPreviewFragment();
            getSupportFragmentManager().beginTransaction().replace(R.id.preview_container, this.f15128h).commit();
            this.f15129i = new WmSettingFragment();
            getSupportFragmentManager().beginTransaction().replace(R.id.settings_container, this.f15129i).commit();
            m mVar = this.b;
            if (mVar.getActionBar() != null) {
                mVar.getActionBar().setTitle("");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // I2.InterfaceC0884a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T4(boolean z4) throws JSONException {
        Log.d("WmSettingActivity", "onUpdatePreview: ", new Object[0]);
        WmSettingPreviewFragment wmSettingPreviewFragment = this.f15128h;
        if (wmSettingPreviewFragment != null) {
            Context context = wmSettingPreviewFragment.getContext();
            if (context != null) {
                ImageView imageView = wmSettingPreviewFragment.f15158a;
                s sVar = null;
                if (imageView != null) {
                    b bVarA = C3012E.f26691a.a();
                    imageView.setImageBitmap(bVarA != null ? bVarA.t(context) : null);
                    sVar = s.f9920a;
                }
                if (sVar == null) {
                    Log.w("WmSettingPreviewFragment", "handlePreviewUpdate -> context == null", new Object[0]);
                }
            }
        }
        if (z4) {
            C3012E.f26691a.a().I();
        }
    }
}

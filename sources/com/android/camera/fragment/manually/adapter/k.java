package com.android.camera.fragment.manually.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import androidx.core.math.MathUtils;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import i2.InterfaceC2752h;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class k extends b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2752h f14359a;
    public final com.android.camera.data.data.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f14360c;
    public int d = -1;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f14361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f14362g;

    public k(Context context, com.android.camera.data.data.c cVar, int i10, InterfaceC2752h interfaceC2752h) {
        this.f14362g = context;
        this.b = cVar;
        this.f14361f = i10;
        this.f14359a = interfaceC2752h;
        cVar.getDisplayTitleString();
        this.e = SessionDescription.SUPPORTED_SDP_VERSION;
        ArrayList arrayList = new ArrayList(cVar.getItems());
        this.f14360c = arrayList;
        if (!arrayList.isEmpty() && (cVar.getDisplayTitleString() == R.string.g_d || cVar.getDisplayTitleString() == R.string.geb || cVar.getDisplayTitleString() == R.string.g8o)) {
            this.f14360c.remove(0);
        }
        initStyle(context);
        this.mCurrentValue = cVar.getComponentValue(i10);
    }

    public final String d(int i10) {
        ArrayList arrayList = this.f14360c;
        if (arrayList == null || arrayList.isEmpty()) {
            Log.d("ExtraHorizontalListAdapter", "Error change value, items is " + arrayList, new Object[0]);
            return this.mCurrentValue;
        }
        int iClamp = MathUtils.clamp(i10, -1, getCount() - 1);
        int i11 = this.d;
        if (i11 == iClamp) {
            return this.mCurrentValue;
        }
        performValueChangedVibrator(i11, iClamp);
        this.d = iClamp;
        return mapPositionToValue(iClamp);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public final void draw(int i10, Canvas canvas, boolean z4, int i11, float f10, int i12) {
        float f11;
        super.draw(i10, canvas, z4, i11, f10, i12);
        if (z4) {
            drawText(canvas, true, e(i10));
            f11 = this.mLineSelectWidth;
        } else if (isStopPoint(i10)) {
            drawText(canvas, false, e(i10));
            f11 = this.mLineStopPointWidth;
        } else {
            f11 = this.mLineWidth;
        }
        drawLine(i10, canvas, z4, f11);
    }

    public final String e(int i10) {
        ArrayList arrayList = this.f14360c;
        if (arrayList != null && !arrayList.isEmpty() && i10 <= this.f14360c.size() - 1) {
            com.android.camera.data.data.d dVar = (com.android.camera.data.data.d) this.f14360c.get(i10);
            return TextUtils.isEmpty(dVar.f12802n) ? this.f14362g.getResources().getString(dVar.f12799k) : dVar.f12802n;
        }
        Log.d("ExtraHorizontalListAdapter", "getText fail cause " + this.f14360c + ", index is " + i10, new Object[0]);
        return "";
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public int getCount() {
        return this.f14360c.size();
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public boolean isStopPoint(int i10) {
        int i11;
        int count = getCount();
        int displayTitleString = this.b.getDisplayTitleString();
        if (i10 == 0 || i10 == count - 1) {
            return true;
        }
        switch (displayTitleString) {
            case R.string.g8o /* 2132020238 */:
            case R.string.g8s /* 2132020243 */:
                if (i10 % 3 != 0) {
                    break;
                }
                break;
            case R.string.g_d /* 2132020335 */:
            case R.string.geb /* 2132020734 */:
                if (i10 != 0) {
                    int i12 = count / 3;
                    if (i10 != i12 - 1 && i10 != (i12 * 2) - 1 && i10 != i11) {
                        break;
                    }
                }
                break;
            case R.string.g_w /* 2132020370 */:
                if (i10 % (i11 / 4) != 0) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    @JacocoForceIgnore
    public final void onChangeValue(String str, int i10) {
    }

    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public void onCustomWheelScroll(boolean z4) {
        String str = this.mCurrentValue;
        if (str == null) {
            this.d = -1;
            this.mCurrentValue = this.e;
        } else {
            this.d = (int) mapValueToPosition(str);
        }
        String strD = d(z4 ? this.d + 1 : this.d - 1);
        if (strD == null || strD.equals(this.mCurrentValue)) {
            return;
        }
        this.b.setComponentValue(this.f14361f, strD);
        InterfaceC2752h interfaceC2752h = this.f14359a;
        if (interfaceC2752h != null) {
            interfaceC2752h.onManuallyDataChanged(this.b, this.mCurrentValue, strD, false, this.f14361f, 1);
        }
        this.mCurrentValue = strD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public final void onPositionSelect(View view, float f10, int i10, int i11, int i12) {
        int iRound = Math.round(f10);
        String str = this.mCurrentValue;
        if (str == null) {
            this.d = -1;
            this.mCurrentValue = this.e;
        } else {
            this.d = (int) mapValueToPosition(str);
        }
        String strD = d(iRound);
        if (strD == null || strD.equals(this.mCurrentValue)) {
            return;
        }
        this.b.setComponentValue(this.f14361f, strD);
        InterfaceC2752h interfaceC2752h = this.f14359a;
        if (interfaceC2752h != null) {
            interfaceC2752h.onManuallyDataChanged(this.b, this.mCurrentValue, strD, false, this.f14361f, i12);
        }
        this.mCurrentValue = strD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapPositionToValue(F)Ljava/lang/Object; */
    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    @JacocoForceIgnore
    public String mapPositionToValue(float f10) {
        ArrayList arrayList = this.f14360c;
        if (arrayList == null || arrayList.isEmpty()) {
            return "";
        }
        int iClamp = MathUtils.clamp(Math.round(f10), -1, getCount() - 1);
        int displayTitleString = this.b.getDisplayTitleString();
        if (displayTitleString == R.string.g_d || displayTitleString == R.string.geb) {
            return f10 == -1.0f ? this.e : ((com.android.camera.data.data.d) this.f14360c.get(iClamp)).f12804p;
        }
        ArrayList arrayList2 = this.f14360c;
        return ((com.android.camera.data.data.d) (f10 == -1.0f ? arrayList2.get(0) : arrayList2.get(iClamp))).f12804p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapValueToPosition(Ljava/lang/Object;)F */
    @Override // com.android.camera.fragment.manually.adapter.b
    public float mapValueToPosition(String str) {
        int displayTitleString = this.b.getDisplayTitleString();
        if ((displayTitleString == R.string.g_d || displayTitleString == R.string.geb) && this.e.equals(str)) {
            return -1.0f;
        }
        int count = getCount();
        for (int i10 = 0; i10 < count; i10++) {
            if (str.equals(((com.android.camera.data.data.d) this.f14360c.get(i10)).f12804p)) {
                return i10;
            }
        }
        return -1.0f;
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public final void onPositionSelect(View view, float f10, int i10, int i11) {
        onPositionSelect(view, f10, i10, i11, 1);
    }
}

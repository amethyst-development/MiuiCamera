package A;

import android.text.TextUtils;
import android.util.Pair;
import com.android.camera.Camera;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity;
import com.xiaomi.microfilm.dualcam.mode.DualVideoGridModule;
import io.reactivex.functions.Consumer;
import j6.C2802g;
import java.util.LinkedList;

/* JADX INFO: renamed from: A.i2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0574i2 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f318a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0574i2(Object obj, int i10) {
        this.f318a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        N3.a aVarRf;
        Object obj2 = this.b;
        switch (this.f318a) {
            case 0:
                Camera.yj((Camera) obj2, (Throwable) obj);
                break;
            case 1:
                int i10 = WmSettingFragment.f15131B0;
                WmSettingFragment wmSettingFragment = (WmSettingFragment) obj2;
                wmSettingFragment.getClass();
                if ((((Boolean) obj).booleanValue() || !C2802g.d()) && (aVarRf = wmSettingFragment.rf()) != null) {
                    N3.d.m(aVarRf.G6(wmSettingFragment), wmSettingFragment);
                }
                break;
            case 2:
                ((K2.c) obj2).invoke(obj);
                break;
            case 3:
                ((Cg.f) obj2).invoke(obj);
                break;
            case 4:
                Pair pair = (Pair) obj;
                int i11 = WatermarkEditActivity.f18505n;
                WatermarkEditActivity watermarkEditActivity = (WatermarkEditActivity) obj2;
                watermarkEditActivity.getClass();
                String str = (String) pair.first;
                if (!((Boolean) pair.second).booleanValue()) {
                    String strQi = watermarkEditActivity.Qi(str);
                    if (!TextUtils.isEmpty(strQi)) {
                        LinkedList linkedList = watermarkEditActivity.e;
                        linkedList.remove(strQi);
                        linkedList.add(0, strQi);
                        int size = linkedList.size();
                        if (size >= 10) {
                            linkedList.subList(10, size).clear();
                        }
                        watermarkEditActivity.Ri(watermarkEditActivity.f18506f.toJson(linkedList));
                    }
                    watermarkEditActivity.ri();
                } else {
                    b4.e(watermarkEditActivity, watermarkEditActivity.getString(Sa.h.custom_content_unavailable_alert), false);
                }
                break;
            case 5:
                ((FragmentTopAlert) obj2).lambda$getLiveMasterMusicHintLayout$4((Throwable) obj);
                break;
            case 6:
                ((DualVideoGridModule) obj2).lambda$releaseRemote$2((Long) obj);
                break;
            default:
                ((K2.c) obj2).invoke(obj);
                break;
        }
    }
}

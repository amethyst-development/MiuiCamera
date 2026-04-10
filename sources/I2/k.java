package I2;

import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryPreference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import n9.C3009B;
import n9.C3012E;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WmGalleryPreference f3675a;

    public k(WmGalleryPreference wmGalleryPreference) {
        this.f3675a = wmGalleryPreference;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        final int i10 = Calendar.getInstance().get(13);
        final int i11 = Calendar.getInstance().get(12);
        Iterator it = ((ArrayList) C3012E.f26691a.h()).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            final WmGalleryPreference wmGalleryPreference = this.f3675a;
            if (!zHasNext) {
                wmGalleryPreference.f15127y = i10;
                wmGalleryPreference.f15103V = i11;
                wmGalleryPreference.f15122s.postDelayed(this, 1000L);
                return;
            }
            for (final com.xiaomi.cam.watermark.b bVar : ((C3009B) it.next()).b) {
                if (bVar.v() != null) {
                    TimeUnit timeUnitV = bVar.v();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    if (timeUnitV.equals(timeUnit)) {
                        WmGalleryPreference.h(wmGalleryPreference, bVar, i10, timeUnit);
                    } else if (bVar.v() != null) {
                        TimeUnit timeUnitV2 = bVar.v();
                        TimeUnit timeUnit2 = TimeUnit.MINUTES;
                        if (timeUnitV2.equals(timeUnit2)) {
                            WmGalleryPreference.h(wmGalleryPreference, bVar, i11, timeUnit2);
                        }
                    }
                }
                wmGalleryPreference.getClass();
                bVar.f18248f.o().forEach(new BiConsumer() { // from class: I2.f
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj, Object obj2) {
                        String str = (String) obj;
                        String str2 = (String) obj2;
                        WmGalleryPreference wmGalleryPreference2 = wmGalleryPreference;
                        wmGalleryPreference2.getClass();
                        String strSubstring = str.substring(str.lastIndexOf(95) + 1);
                        if (str2 == null || !str2.equals("time")) {
                            return;
                        }
                        com.xiaomi.cam.watermark.b bVar2 = bVar;
                        if (bVar2.u(strSubstring) != null) {
                            if (bVar2.u(strSubstring) != null && bVar2.u(strSubstring).equals(TimeUnit.SECONDS)) {
                                if (wmGalleryPreference2.f15127y != i10) {
                                    bVar2.X(System.currentTimeMillis(), strSubstring);
                                    wmGalleryPreference2.l(bVar2, true);
                                    return;
                                }
                                return;
                            }
                            if (bVar2.u(strSubstring) == null || !bVar2.u(strSubstring).equals(TimeUnit.MINUTES) || wmGalleryPreference2.f15103V == i11) {
                                return;
                            }
                            bVar2.X(System.currentTimeMillis(), strSubstring);
                            wmGalleryPreference2.l(bVar2, true);
                        }
                    }
                });
            }
        }
    }
}

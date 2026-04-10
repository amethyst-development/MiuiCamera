package A;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
@JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
public final class Z2 {
    public static void a(FragmentActivity fragmentActivity) {
        TextView textView;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d() && (textView = (TextView) fragmentActivity.findViewById(R.id.on_screen_tips)) != null && textView.getVisibility() == 0) {
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new W2(textView, 0));
        }
    }

    public static void b(final int i10, final int i11, final FragmentActivity fragmentActivity) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d()) {
            final String string = (C3290b.b() || Q1.e.c().d()) ? fragmentActivity.getResources().getString(R.string.gkf) : fragmentActivity.getResources().getString(R.string.gkg);
            Log.d("FoldTipUtils", "showFlodTips: text=" + ((Object) string) + ", degree=" + i10, new Object[0]);
            View viewFindViewById = fragmentActivity.findViewById(R.id.screen_hint);
            if (viewFindViewById == null) {
                viewFindViewById = ((ViewStub) fragmentActivity.findViewById(R.id.screen_hint_stub)).inflate();
            }
            final View view = viewFindViewById;
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: A.U2
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter singleEmitter) {
                    final View view2 = view;
                    TextView textView = (TextView) view2.findViewById(R.id.on_screen_tips);
                    textView.setText(string);
                    final int i12 = com.android.camera.module.L.f15593a;
                    int iM = com.android.camera.data.data.v.x(i12) ? C3290b.m(true) : 0;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    boolean zB = C3290b.b();
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    int i13 = i11;
                    if (zB) {
                        layoutParams.topMargin = fragmentActivity2.getResources().getDimensionPixelSize(R.dimen.dsy) + C3290b.G() + iM + i13;
                    } else {
                        Optional<V3.c1> optionalImpl = V3.c1.impl();
                        boolean zH = com.android.camera.module.L.h(i12);
                        final int i14 = i10;
                        if (zH) {
                            optionalImpl.ifPresent(new Consumer() { // from class: A.X2
                                @Override // java.util.function.Consumer
                                public final void accept(Object obj) {
                                    ((V3.c1) obj).initLandscapeTopTipLayout(view2.findViewById(R.id.on_screen_tips_root), i12, i14);
                                }
                            });
                            layoutParams.topMargin = fragmentActivity2.getResources().getDimensionPixelSize(R.dimen.dsy) + iM;
                        } else if (C3294f.z() && com.android.camera.module.L.b(i12)) {
                            optionalImpl.ifPresent(new Consumer() { // from class: A.Y2
                                @Override // java.util.function.Consumer
                                public final void accept(Object obj) {
                                    ((V3.c1) obj).initLandscapeTopTipLayout(view2.findViewById(R.id.on_screen_tips_root), i12, i14);
                                }
                            });
                            if (FragmentTopAlert.isLeftBothLandScape(i14)) {
                                layoutParams.topMargin = fragmentActivity2.getResources().getDimensionPixelSize(R.dimen.dsy) + iM;
                            } else {
                                layoutParams.topMargin = 0;
                            }
                        } else {
                            FragmentTopAlert.initPortraitTopTipLayout(fragmentActivity2.findViewById(R.id.on_screen_tips_root), i12);
                            layoutParams.topMargin = i13;
                        }
                    }
                    textView.setLayoutParams(layoutParams);
                    Folme.useAt(textView).visible().setHide().show(new AnimConfig().setEase(16, 300.0f));
                    singleEmitter.onSuccess(textView);
                }
            });
            Scheduler scheduler = CameraSchedulers.sMainThreadScheduler;
            singleCreate.subscribeOn(scheduler).delay(com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, TimeUnit.MILLISECONDS, scheduler).subscribe(new V2());
        }
    }
}

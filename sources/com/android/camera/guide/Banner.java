package com.android.camera.guide;

import S3.g;
import Xb.I;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.android.camera.R;
import com.android.camera.features.mode.capture.p;
import com.android.camera.features.mode.capture.w;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import d3.m;
import d3.n;
import java.lang.ref.WeakReference;
import java.util.Optional;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public class Banner extends FrameLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f15393l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d3.b f15394a;
    public final ViewPager2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Button f15395c;
    public a d;
    public Indicator e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BannerAdapter f15396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f15397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f15399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f15400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f15401k;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<Banner> f15402a;

        public a(Banner banner) {
            this.f15402a = new WeakReference<>(banner);
        }

        @Override // java.lang.Runnable
        public final void run() {
            int itemCount;
            Banner banner = this.f15402a.get();
            if (banner != null) {
                if ((banner.getBannerConfig().f20646c || banner.getBannerConfig().b) && (itemCount = banner.getItemCount()) != 0) {
                    int currentItem = banner.getCurrentItem();
                    if (banner.getBannerConfig().f20646c) {
                        currentItem = (currentItem + 1) % itemCount;
                    } else if (banner.getBannerConfig().b) {
                        currentItem = Math.min(currentItem + 1, itemCount - 1);
                    }
                    banner.getViewPager2().setCurrentItem(currentItem, true);
                    a aVar = banner.d;
                    banner.f15394a.getClass();
                    banner.postDelayed(aVar, 5000);
                }
            }
        }
    }

    public class b extends ViewPager2.OnPageChangeCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15403a = -1;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f15404c;

        public b() {
            this.f15404c = I.b(Banner.this.getContext());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageScrollStateChanged(int i10) {
            Banner banner = Banner.this;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    }
                } else if (banner.getHandler().hasCallbacks(banner.d)) {
                    banner.g();
                }
                this.b = true;
            } else {
                this.b = false;
                int i11 = this.f15403a;
                if (i11 != -1 && banner.f15394a.f20646c) {
                    if (i11 == 0) {
                        banner.getViewPager2().setCurrentItem(banner.getRealCount(), false);
                    } else if (i11 == banner.getItemCount() - 1) {
                        banner.getViewPager2().setCurrentItem((banner.f15394a.f20646c ? 2 : 0) / 2, false);
                    }
                }
            }
            Indicator indicator = banner.e;
            if (indicator != null) {
                indicator.onPageScrollStateChanged(i10);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageScrolled(int i10, float f10, int i11) {
            boolean z4 = this.f15404c;
            Banner banner = Banner.this;
            boolean z7 = banner.f15394a.f20646c;
            int currentItem = z7 ? z4 ? banner.getCurrentItem() - 1 : d3.b.a(i10, banner.getRealCount(), z7) : banner.getCurrentItem();
            if (banner.e != null) {
                if (currentItem == banner.getCurrentItem() - 1 || z4) {
                    banner.e.onPageScrolled(currentItem, f10, i11);
                }
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageSelected(int i10) {
            if (this.b) {
                boolean z4 = i10 > this.f15403a;
                boolean z7 = this.f15404c;
                boolean z10 = z4 ^ z7;
                this.f15403a = i10;
                Banner banner = Banner.this;
                boolean z11 = banner.f15394a.f20646c;
                int currentItem = z11 ? z7 ? banner.getCurrentItem() - 1 : d3.b.a(i10, banner.getRealCount(), z11) : banner.getCurrentItem();
                Indicator indicator = banner.e;
                if (indicator != null) {
                    indicator.onPageSelected(currentItem);
                }
                if (banner.f15394a.f20645a) {
                    banner.h();
                    banner.getAdapter().g(i10, z10, null);
                }
            }
        }
    }

    public Banner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f15398h = 0;
        this.f15397g = new b();
        this.d = new a(this);
        d3.b bVar = new d3.b();
        bVar.b = true;
        this.f15394a = bVar;
        ViewPager2 viewPager2 = new ViewPager2(context);
        this.b = viewPager2;
        viewPager2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.b.setOffscreenPageLimit(2);
        this.b.registerOnPageChangeCallback(this.f15397g);
        ViewPager2 viewPager22 = this.b;
        this.f15394a.getClass();
        viewPager22.setOrientation(0);
        this.b.setImportantForAccessibility(2);
        addView(this.b);
        ViewPager2 viewPager23 = this.b;
        ScrollSpeedManager scrollSpeedManager = new ScrollSpeedManager(viewPager23.getContext(), viewPager23.getOrientation(), false);
        scrollSpeedManager.f15429a = 600;
        ((RecyclerView) viewPager23.getChildAt(0)).setLayoutManager(scrollSpeedManager);
        scrollSpeedManager.b(ViewPager2.class, viewPager23);
        scrollSpeedManager.a(viewPager23, "mPageTransformerAdapter");
        scrollSpeedManager.a(viewPager23, "mScrollEventAdapter");
    }

    public static void a(Banner banner, MotionEvent motionEvent, m mVar) {
        if (banner.f15394a.f20646c || banner.getCurrentItem() == banner.getItemCount() - 1) {
            mVar.onBackEvent(6);
        } else {
            super.dispatchTouchEvent(motionEvent);
        }
    }

    public final void b() {
        Log.d("Banner", "destroy: ", new Object[0]);
        if (getViewPager2() != null && this.f15397g != null) {
            getViewPager2().unregisterOnPageChangeCallback(this.f15397g);
            this.f15397g = null;
        }
        f();
        this.d = null;
    }

    public final void c(BannerAdapter bannerAdapter) {
        this.f15396f = bannerAdapter;
        this.b.setAdapter(bannerAdapter);
        getViewPager2().setCurrentItem((this.f15394a.f20646c ? 2 : 0) / 2, false);
        this.f15394a.b = this.f15396f.e() > 1;
    }

    public final void d(Indicator indicator) {
        this.e = indicator;
        if (indicator == null) {
            return;
        }
        addView(indicator.getView());
        if (this.e != null) {
            this.e.H9(getRealCount(), d3.b.a(getCurrentItem(), getRealCount(), this.f15394a.f20646c));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f15401k = false;
            this.f15399i = motionEvent.getRawX();
            this.f15400j = motionEvent.getRawY();
        } else if (actionMasked == 1) {
            if (!this.f15401k) {
                LogU.i("Banner", "destroy");
                m.impl().ifPresent(new w(1, this, motionEvent));
                Optional optionalD = g.a.f8386a.d(n.class);
                l.e(optionalD, "getAttachProtocol2(...)");
                optionalD.ifPresent(new p(25));
                return false;
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3 || actionMasked == 6) {
            }
        } else if (Math.abs(motionEvent.getRawX() - this.f15399i) > 5.0f || Math.abs(motionEvent.getRawY() - this.f15400j) > 5.0f) {
            this.f15401k = true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        Log.d("Banner", "start: isAutoLoop: " + this.f15394a.f20646c + ", isAutoSwitch: " + this.f15394a.b, new Object[0]);
        if (this.f15398h == 1) {
            return;
        }
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        d3.b bVar = this.f15394a;
        if (bVar.f20646c || bVar.b) {
            removeCallbacks(this.d);
            a aVar = this.d;
            this.f15394a.getClass();
            postDelayed(aVar, 5000);
        }
        this.f15398h = 1;
    }

    public final void f() {
        Log.d("Banner", "stop: isAutoLoop: " + this.f15394a.f20646c + ", isAutoSwitch: " + this.f15394a.b, new Object[0]);
        g();
        setVisibility(8);
    }

    public final void g() {
        if (this.f15398h == 1) {
            d3.b bVar = this.f15394a;
            if (bVar.f20646c || bVar.b) {
                removeCallbacks(this.d);
            }
        }
        this.f15398h = 2;
    }

    public BannerAdapter getAdapter() {
        return this.f15396f;
    }

    public d3.b getBannerConfig() {
        return this.f15394a;
    }

    public int getCurrentItem() {
        return getViewPager2().getCurrentItem();
    }

    public int getItemCount() {
        if (getAdapter() != null) {
            return getAdapter().getItemCount();
        }
        return 0;
    }

    public int getRealCount() {
        if (getAdapter() != null) {
            return getAdapter().e();
        }
        return 0;
    }

    public ViewPager2 getViewPager2() {
        return this.b;
    }

    public final void h() {
        Button button = this.f15395c;
        if (button == null || this.f15394a.f20646c) {
            return;
        }
        button.setText(getResources().getString(getCurrentItem() == getItemCount() + (-1) ? R.string.f5_ : R.string.f5a));
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return true;
    }
}

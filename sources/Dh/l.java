package Dh;

import Dh.e;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Collection;
import miuix.animation.Folme;
import miuix.animation.FolmeEase;
import miuix.animation.FolmeObject;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Rect f2064a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2065c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f2067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2071k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f2072l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f2073m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2074n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2075o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f2076p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ e.d f2077q;

    public class a extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f2078a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f2079c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f2080f;

        public a(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f2078a = i10;
            this.b = i11;
            this.f2079c = i12;
            this.d = i13;
            this.e = i14;
            this.f2080f = i15;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            super.onCancel(obj);
            e eVar = e.this;
            eVar.f2001j0.f2031r = false;
            e.d dVar = eVar.f2002k0;
            if (dVar != null) {
                dVar.f2031r = false;
            }
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            e eVar = e.this;
            eVar.f2001j0.f2031r = false;
            e.d dVar = eVar.f2002k0;
            if (dVar != null) {
                dVar.f2031r = false;
            }
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            super.onUpdate(obj, collection);
            UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, "fraction");
            if (updateInfoFindByName != null) {
                float floatValue = updateInfoFindByName.getFloatValue();
                l lVar = l.this;
                int i10 = (int) (((0 - r0) * floatValue) + lVar.f2065c);
                int i11 = (int) (((0 - r1) * floatValue) + lVar.d);
                int i12 = (int) (((lVar.f2066f - r2) * floatValue) + lVar.e);
                int i13 = (int) (((lVar.f2068h - r3) * floatValue) + lVar.f2067g);
                e.d dVar = lVar.f2077q;
                e.this.f2005n0.b(i10, i11, i12, i13);
                e.this.f2005n0.a();
                int i14 = (int) (((lVar.f2070j - r0) * floatValue) + lVar.f2069i);
                int i15 = (int) (((lVar.f2072l - r0) * floatValue) + lVar.f2071k);
                int i16 = (int) (((lVar.f2074n - r0) * floatValue) + lVar.f2073m);
                e.this.f2006o0.b(i14, i15, i16, (int) (((lVar.f2076p - r0) * floatValue) + lVar.f2075o));
                e.this.f2006o0.a();
                int i17 = (int) (((this.b - r14) * floatValue) + this.f2078a);
                int i18 = (int) (((this.d - r14) * floatValue) + this.f2079c);
                int i19 = this.e;
                dVar.f2022i.a(i14, i15, i16, (int) (((this.f2080f - i19) * floatValue) + i19), i17, i18);
            }
        }
    }

    public l(e.d dVar, Rect rect, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23) {
        this.f2077q = dVar;
        this.f2064a = rect;
        this.b = view;
        this.f2065c = i10;
        this.d = i11;
        this.e = i12;
        this.f2066f = i13;
        this.f2067g = i14;
        this.f2068h = i15;
        this.f2069i = i16;
        this.f2070j = i17;
        this.f2071k = i18;
        this.f2072l = i19;
        this.f2073m = i20;
        this.f2074n = i21;
        this.f2075o = i22;
        this.f2076p = i23;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        e.d dVar = this.f2077q;
        View viewFindViewById = dVar.f2017a.findViewById(C3113a.h.tag_secondary_popup_menu_item_head);
        if (viewFindViewById == null) {
            return false;
        }
        dVar.f2017a.getViewTreeObserver().removeOnPreDrawListener(this);
        viewFindViewById.sendAccessibilityEvent(8);
        dVar.f2025l = this.f2064a.height();
        View view = this.b;
        dVar.f2026m = view.getPaddingTop();
        dVar.f2027n = view.getPaddingBottom();
        dVar.f2028o = viewFindViewById.getHeight();
        dVar.f2029p = viewFindViewById.getPaddingTop();
        int paddingBottom = viewFindViewById.getPaddingBottom();
        dVar.f2030q = paddingBottom;
        int i10 = dVar.f2025l;
        int i11 = dVar.f2028o;
        int i12 = dVar.f2026m;
        int i13 = dVar.f2029p;
        int i14 = dVar.f2027n;
        dVar.f2024k = viewFindViewById;
        AnimConfig animConfigAddListeners = new AnimConfig().addListeners(new a(i12, i13, i14, paddingBottom, i10, i11));
        e.f.a aVar = e.f.f2035g;
        animConfigAddListeners.setSpecial(aVar, FolmeEase.spring(0.95f, 0.2f), new float[0]);
        Folme.use((FolmeObject) dVar.f2022i);
        float f10 = dVar.f2022i.d;
        float f11 = e.this.f2007p0;
        dVar.f2017a.setCornerRadius(f10);
        AnimState animStateAdd = new AnimState().add("fraction", 1.0f).add(e.f.f2036h, f11).add(aVar, dVar.f2017a.getLayoutDirection() == 1 ? 90.0f : -90.0f);
        dVar.f2022i.f2041f.resetTo("fraction", Float.valueOf(0.0f));
        dVar.f2022i.f2041f.to(animStateAdd, animConfigAddListeners);
        return false;
    }
}

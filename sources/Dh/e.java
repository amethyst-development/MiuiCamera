package Dh;

import A.RunnableC0621s0;
import A.Z;
import Dh.e;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import miuix.animation.Folme;
import miuix.animation.FolmeEase;
import miuix.animation.FolmeObject;
import miuix.animation.IStateStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.ViewProperty;
import miuix.smooth.SmoothContainerDrawable2;
import miuix.smooth.SmoothFrameLayout2;
import miuix.view.HapticCompat;
import oh.C3113a;
import ri.C3283b;
import ri.InterfaceC3282a;
import si.C3357a;
import ui.C3436d;
import ui.C3440h;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends C3440h {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final /* synthetic */ int f1999u0 = 0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public C0026e f2000i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final d f2001j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public d f2002k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Rect f2003l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public FrameLayout f2004m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public b f2005n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public b f2006o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final float f2007p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public c f2008q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public View f2009r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f2010s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f2011t0;

    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:103:0x0164 A[PHI: r14
          0x0164: PHI (r14v12 int) = (r14v8 int), (r14v9 int) binds: [B:102:0x0162, B:107:0x0170] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:125:0x01ac  */
        /* JADX WARN: Removed duplicated region for block: B:137:0x01d1  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x01d3  */
        /* JADX WARN: Removed duplicated region for block: B:141:0x01e2  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x00ef  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x00fb  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x010a  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x010f  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x0112  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x0149 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:96:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x0150  */
        @Override // android.widget.AdapterView.OnItemClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            final BaseAdapter baseAdapter;
            d dVar;
            ListAdapter listAdapter;
            BaseAdapter baseAdapter2;
            Ch.e eVar;
            ArrayList arrayList;
            miuix.appcompat.internal.view.menu.f fVar;
            char c6;
            boolean z4;
            Ch.i iVar;
            miuix.appcompat.internal.view.menu.f fVar2;
            HashMap map;
            int i11;
            int i12;
            int i13;
            BaseAdapter baseAdapter3;
            e eVar2 = e.this;
            ListAdapter listAdapter2 = eVar2.f2001j0.b;
            Ch.h hVar = null;
            if (listAdapter2 instanceof Ch.e) {
                int i14 = (int) j10;
                BaseAdapter baseAdapter4 = (BaseAdapter) ((Ch.e) listAdapter2).e.get(Integer.valueOf(i14));
                Ch.e eVar3 = (Ch.e) eVar2.f2001j0.b;
                Ch.h hVarA = eVar3 != null ? eVar3.a(i10) : null;
                Ch.i iVar2 = hVarA instanceof Ch.i ? (Ch.i) hVarA : null;
                if (iVar2 == null || iVar2.f1819c || (arrayList = (eVar = (Ch.e) eVar2.f2001j0.b).d) == null || arrayList.size() == 0) {
                    baseAdapter2 = baseAdapter4;
                    baseAdapter = baseAdapter2;
                } else {
                    int i15 = 0;
                    while (true) {
                        if (i15 >= arrayList.size()) {
                            break;
                        }
                        Ch.h hVar2 = (Ch.h) arrayList.get(i15);
                        if (hVar2.b == i14) {
                            hVar = hVar2;
                            break;
                        }
                        i15++;
                    }
                    if (hVar != null && (fVar = hVar.f1818a) != null) {
                        Intent intent = fVar.f25443h;
                        int intExtra = fVar.b;
                        if (intent != null) {
                            intExtra = intent.getIntExtra("miuix:hyperMenu:groupId", intExtra);
                        }
                        ArrayList arrayList2 = (ArrayList) eVar.f1807f.get(Integer.valueOf(intExtra));
                        if (arrayList2 == null) {
                            z4 = false;
                            map = eVar.f1808g;
                            if (z4 && fVar.isCheckable()) {
                                int i16 = !eVar.f1809h ? i14 : i10;
                                Boolean bool = (Boolean) map.get(Integer.valueOf(i16));
                                if (!(!(hVar instanceof Ch.i) ? ((Ch.i) hVar).f1819c : false)) {
                                    map.put(Integer.valueOf(i16), Boolean.valueOf(bool == null ? !fVar.isChecked() : !bool.booleanValue()));
                                    boolean zEquals = Boolean.TRUE.equals(map.get(Integer.valueOf(i16)));
                                    if (fVar.isChecked() != zEquals) {
                                        fVar.setChecked(zEquals);
                                    }
                                }
                            }
                            if ((arrayList2 == null || z4) ? false : true) {
                                baseAdapter2 = baseAdapter4;
                                i11 = -1;
                            } else {
                                boolean z7 = eVar.f1809h;
                                int i17 = 0;
                                i11 = -1;
                                while (i17 < arrayList2.size()) {
                                    Ch.h hVar3 = (Ch.h) arrayList2.get(i17);
                                    if (hVar3 instanceof Ch.i) {
                                        Ch.i iVar3 = (Ch.i) hVar3;
                                        miuix.appcompat.internal.view.menu.f fVar3 = iVar3.f1818a;
                                        int i18 = iVar3.b;
                                        if (i18 == i14) {
                                            i11 = i17;
                                        }
                                        if (fVar3 != null) {
                                            baseAdapter3 = baseAdapter4;
                                            if (fVar3.isCheckable() && !iVar3.f1819c) {
                                                iVar3.d = i18 == i14 ? Ch.f.f1817c : Ch.f.b;
                                                fVar3.setChecked(iVar3.a());
                                            }
                                            if (z7) {
                                                int i19 = fVar3.f25439a;
                                                map.put(Integer.valueOf(i19), Boolean.valueOf(i19 == i14));
                                            }
                                        }
                                    } else {
                                        baseAdapter3 = baseAdapter4;
                                    }
                                    i17++;
                                    baseAdapter4 = baseAdapter3;
                                }
                                baseAdapter2 = baseAdapter4;
                            }
                            if (!z4 && i11 != -1 && arrayList2 != null && !eVar.f1809h) {
                                i12 = i10 - i11;
                                int size = ((arrayList2.size() + i10) - i11) - 1;
                                i13 = i12;
                                while (i13 >= i12 && i13 <= size) {
                                    map.put(Integer.valueOf(i13), Boolean.valueOf(i13 != i12 + i11));
                                    i13++;
                                }
                                break;
                            }
                            eVar.notifyDataSetChanged();
                        } else {
                            int[] iArr = {0, 0, 0};
                            for (int i20 = 0; i20 < arrayList2.size(); i20++) {
                                Ch.h hVar4 = (Ch.h) arrayList2.get(i20);
                                if ((hVar4 instanceof Ch.i) && (fVar2 = (iVar = (Ch.i) hVar4).f1818a) != null && fVar2.isVisible()) {
                                    if (iVar.f1819c) {
                                        iArr[0] = iArr[0] + 1;
                                    } else if (fVar2.isCheckable()) {
                                        iArr[2] = iArr[2] + 1;
                                    } else {
                                        iArr[1] = iArr[1] + 1;
                                    }
                                }
                            }
                            if (iArr[0] > 0) {
                                c6 = 2;
                                if (iArr[2] <= 0) {
                                }
                                z4 = true;
                                map = eVar.f1808g;
                                if (z4) {
                                    if (!eVar.f1809h) {
                                    }
                                    Boolean bool2 = (Boolean) map.get(Integer.valueOf(i16));
                                    if (!(!(hVar instanceof Ch.i) ? ((Ch.i) hVar).f1819c : false)) {
                                    }
                                }
                                if (arrayList2 == null) {
                                    if ((arrayList2 == null || z4) ? false : true) {
                                    }
                                    if (!z4) {
                                        i12 = i10 - i11;
                                        int size2 = ((arrayList2.size() + i10) - i11) - 1;
                                        i13 = i12;
                                        while (i13 >= i12) {
                                            map.put(Integer.valueOf(i13), Boolean.valueOf(i13 != i12 + i11));
                                            i13++;
                                        }
                                    }
                                    eVar.notifyDataSetChanged();
                                }
                            } else {
                                c6 = 2;
                            }
                            if (iArr[1] > 0 && iArr[c6] > 0) {
                                z4 = true;
                            }
                            map = eVar.f1808g;
                            if (z4) {
                            }
                        }
                    }
                    baseAdapter = baseAdapter2;
                }
            } else {
                baseAdapter = null;
            }
            if (eVar2.f2002k0 == null) {
                if (baseAdapter != null) {
                    eVar2.f2000i0 = new C0026e();
                    d dVar2 = eVar2.f2001j0;
                    SmoothFrameLayout2 smoothFrameLayout2 = dVar2.f2017a;
                    View viewFindViewById = smoothFrameLayout2.findViewById(C3113a.h.mask);
                    IStateStyle iStateStyleState = Folme.use((View) smoothFrameLayout2).state();
                    ViewProperty viewProperty = ViewProperty.SCALE_X;
                    Float fValueOf = Float.valueOf(0.95f);
                    ViewProperty viewProperty2 = ViewProperty.SCALE_Y;
                    Float fValueOf2 = Float.valueOf(0.95f);
                    AnimConfig animConfig = f.f2037i;
                    iStateStyleState.to(viewProperty, fValueOf, viewProperty2, fValueOf2, animConfig);
                    Folme.use(viewFindViewById).state().to(ViewProperty.AUTO_ALPHA, Float.valueOf(1.0f), animConfig);
                    C3283b c3283bClone = eVar2.d.clone();
                    Zh.h.b(view, c3283bClone.f28077q);
                    Rect rect = c3283bClone.f28077q;
                    int i21 = rect.left;
                    Rect rect2 = eVar2.f2003l0;
                    rect.left = i21 + rect2.left;
                    int i22 = rect.right;
                    int i23 = rect2.left;
                    rect.right = i22 + i23;
                    rect.top += rect2.top;
                    int i24 = rect.bottom;
                    int i25 = rect2.top;
                    rect.bottom = i24 + i25;
                    c3283bClone.f28076p.set(i23, i25, rect2.right, rect2.bottom);
                    d dVar3 = eVar2.new d(eVar2.f28905o, baseAdapter, eVar2.f2000i0, c3283bClone);
                    eVar2.f2002k0 = dVar3;
                    dVar3.a();
                    int width = dVar2.f2017a.getWidth();
                    d dVar4 = eVar2.f2002k0;
                    dVar4.f2021h = width;
                    dVar4.b(view, eVar2.f2004m0, eVar2.f2003l0, true);
                    SmoothFrameLayout2 smoothFrameLayout22 = dVar2.f2017a;
                    if (smoothFrameLayout22 != null) {
                        smoothFrameLayout22.setImportantForAccessibility(4);
                    }
                    String string = eVar2.f28905o.getResources().getString(C3113a.k.miuix_appcompat_accessibility_expand_state);
                    SmoothFrameLayout2 smoothFrameLayout23 = eVar2.f2001j0.f2017a;
                    if (smoothFrameLayout23 != null) {
                        smoothFrameLayout23.announceForAccessibility(string);
                    }
                    eVar2.f2002k0.f2019f = new AdapterView.OnItemClickListener() { // from class: Dh.c
                        @Override // android.widget.AdapterView.OnItemClickListener
                        public final void onItemClick(AdapterView adapterView2, View view2, int i26, long j11) {
                            int i27 = 2;
                            e.a aVar = this.f1997a;
                            aVar.getClass();
                            int id2 = view2.getId();
                            int i28 = C3113a.h.tag_secondary_popup_menu_item_head;
                            e eVar4 = e.this;
                            if (id2 == i28) {
                                e.B(eVar4);
                                return;
                            }
                            BaseAdapter baseAdapter5 = baseAdapter;
                            if (baseAdapter5 instanceof Ch.k) {
                                int i29 = e.f1999u0;
                                eVar4.getClass();
                                Ch.h hVarA2 = baseAdapter5 instanceof Ch.d ? ((Ch.d) baseAdapter5).a(i26) : null;
                                Ch.i iVar4 = hVarA2 instanceof Ch.i ? (Ch.i) hVarA2 : null;
                                if (iVar4 != null && !iVar4.e) {
                                    Ch.k kVar = (Ch.k) baseAdapter5;
                                    int i30 = (int) j11;
                                    ArrayList arrayList3 = kVar.f1803a;
                                    if (arrayList3 != null && arrayList3.size() > 2) {
                                        int i31 = ((Ch.h) kVar.f1803a.get(0)).b;
                                        Integer numValueOf = Integer.valueOf(i31);
                                        HashMap map2 = kVar.e;
                                        Boolean[] boolArr = (Boolean[]) map2.get(numValueOf);
                                        if (boolArr == null) {
                                            boolArr = new Boolean[kVar.f1803a.size() - 2];
                                        }
                                        int i32 = 0;
                                        while (i32 < kVar.f1803a.size()) {
                                            Ch.h hVar5 = (Ch.h) kVar.f1803a.get(i32);
                                            Ch.i iVar5 = hVar5 instanceof Ch.i ? (Ch.i) hVar5 : null;
                                            miuix.appcompat.internal.view.menu.f fVar4 = iVar5 != null ? iVar5.f1818a : null;
                                            if (fVar4 != null && fVar4.isCheckable() && !iVar5.e && i32 >= i27) {
                                                int i33 = i32 - 2;
                                                Boolean boolValueOf = Boolean.valueOf(iVar5.b == i30);
                                                boolArr[i33] = boolValueOf;
                                                iVar5.d = Boolean.TRUE.equals(boolValueOf) ? Ch.f.f1817c : Ch.f.b;
                                                fVar4.setChecked(iVar5.a());
                                            }
                                            i32++;
                                            i27 = 2;
                                        }
                                        map2.put(Integer.valueOf(i31), boolArr);
                                        kVar.notifyDataSetChanged();
                                    }
                                }
                            }
                            e.c cVar = eVar4.f2008q0;
                            if (cVar != null) {
                                cVar.onMenuItemClick((MenuItem) baseAdapter5.getItem(i26));
                            }
                            eVar4.dismiss();
                        }
                    };
                } else {
                    c cVar = eVar2.f2008q0;
                    if (cVar != null && (dVar = eVar2.f2001j0) != null && (listAdapter = dVar.b) != null) {
                        cVar.onMenuItemClick((MenuItem) listAdapter.getItem(i10));
                    }
                    eVar2.dismiss();
                }
                eVar2.f2004m0.findViewById(C3113a.h.mask).setOnClickListener(new Dh.d(this, 0));
            }
        }
    }

    public class b extends FrameLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2013a;
        public final RectF b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Path f2014c;
        public float d;
        public OnBackInvokedDispatcher e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public j f2015f;

        public b(@NonNull Context context) {
            super(context);
            this.f2013a = false;
            this.b = new RectF();
            this.f2014c = new Path();
        }

        public final void a() {
            Path path = this.f2014c;
            path.reset();
            RectF rectF = this.b;
            float f10 = this.d;
            path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
            this.f2013a = true;
        }

        public final void b(int i10, int i11, int i12, int i13) {
            this.b.set(i10, i11, i12, i13);
        }

        @Override // android.view.View
        public final void draw(Canvas canvas) {
            if (this.f2013a) {
                canvas.clipPath(this.f2014c);
            }
            super.draw(canvas);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [Dh.j] */
        @Override // android.view.ViewGroup, android.view.View
        public final void onAttachedToWindow() {
            super.onAttachedToWindow();
            if (Build.VERSION.SDK_INT >= 33) {
                OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = findOnBackInvokedDispatcher();
                this.e = onBackInvokedDispatcherFindOnBackInvokedDispatcher;
                final e eVar = e.this;
                ?? r12 = new OnBackInvokedCallback() { // from class: Dh.j
                    public final void onBackInvoked() {
                        e.B(eVar);
                    }
                };
                this.f2015f = r12;
                if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
                    onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, r12);
                }
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onDetachedFromWindow() {
            OnBackInvokedDispatcher onBackInvokedDispatcher;
            super.onDetachedFromWindow();
            if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.e) == null) {
                return;
            }
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f2015f);
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
            return false;
        }

        public void setRadius(float f10) {
            this.d = f10;
        }
    }

    public interface c {
        void onMenuItemClick(MenuItem menuItem);
    }

    /* JADX INFO: renamed from: Dh.e$e, reason: collision with other inner class name */
    public static class C0026e extends Ag.d {
        @Override // Ag.d, ri.InterfaceC3282a
        public final int c(C3283b c3283b) {
            Rect rect = c3283b.f28077q;
            Rect rect2 = c3283b.f28076p;
            int i10 = c3283b.f28067g;
            int i11 = rect.left;
            int i12 = i11 + i10;
            int i13 = rect2.right;
            if (i12 > i13) {
                i11 = i13 - i10;
                i12 = i13;
            }
            int i14 = rect2.left;
            if (i11 < i14) {
                i11 = i14;
            }
            c3283b.f28067g = i12 - i11;
            return i11;
        }

        @Override // Ag.d, ri.InterfaceC3282a
        public final int g(C3283b c3283b) {
            Rect rect = c3283b.f28077q;
            Rect rect2 = c3283b.f28076p;
            int i10 = c3283b.f28068h;
            int i11 = rect.top;
            int i12 = i11 + i10;
            int i13 = rect2.bottom;
            if (i12 < i13) {
                return i11;
            }
            int i14 = i13 - i10;
            int i15 = rect2.top;
            if (i14 >= i15) {
                return i14;
            }
            c3283b.f28068h = i13 - i15;
            return i15;
        }
    }

    public static class f implements FolmeObject {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f2035g = new a("arrowRotation");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f2036h = new b("corner");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final AnimConfig f2037i = new AnimConfig();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final AnimConfig f2038j = new AnimConfig().setEase(-2, 0.95f, 0.2f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<View> f2039a;
        public WeakReference<View> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2040c;
        public float d;
        public float e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Folme.ObjectFolmeImpl f2041f;

        public class a extends FloatProperty<f> {
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // miuix.animation.property.FloatProperty
            public final float getValue(f fVar) {
                return fVar.e;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
            @Override // miuix.animation.property.FloatProperty
            public final void setValue(f fVar, float f10) {
                f fVar2 = fVar;
                fVar2.e = f10;
                WeakReference<View> weakReference = fVar2.b;
                if (weakReference == null || weakReference.get() == null) {
                    WeakReference<View> weakReference2 = fVar2.f2039a;
                    if (weakReference2.get() == null) {
                        return;
                    }
                    View viewFindViewById = weakReference2.get().findViewById(C3113a.h.tag_secondary_popup_menu_item_head).findViewById(C3113a.h.arrow);
                    fVar2.b = new WeakReference<>(viewFindViewById);
                    viewFindViewById.setPivotX(viewFindViewById.getWidth() / 2.0f);
                    viewFindViewById.setPivotY(viewFindViewById.getHeight() / 2.0f);
                }
                fVar2.b.get().setRotation(f10);
            }
        }

        public class b extends FloatProperty<f> {
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // miuix.animation.property.FloatProperty
            public final float getValue(f fVar) {
                return fVar.d;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
            @Override // miuix.animation.property.FloatProperty
            public final void setValue(f fVar, float f10) {
                f fVar2 = fVar;
                fVar2.d = f10;
                View view = fVar2.f2039a.get();
                Drawable background = view.getBackground();
                if (view instanceof SmoothFrameLayout2) {
                    ((SmoothFrameLayout2) view).setCornerRadius(fVar2.d);
                }
                if (background instanceof SmoothContainerDrawable2) {
                    ((SmoothContainerDrawable2) background).d(fVar2.d);
                }
                ((b) view.getParent()).setRadius(f10);
            }
        }

        public final void a(int i10, int i11, int i12, int i13, int i14, int i15) {
            View view = this.f2039a.get();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.leftMargin = i10;
            layoutParams.topMargin = i11;
            ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.list);
            for (int i16 = 0; i16 < viewGroup.getChildCount(); i16++) {
                View childAt = viewGroup.getChildAt(i16);
                AbsListView.LayoutParams layoutParams2 = (AbsListView.LayoutParams) viewGroup.getChildAt(i16).getLayoutParams();
                if (childAt.getId() != C3113a.h.tag_secondary_popup_menu_item_head) {
                    layoutParams2.width = this.f2040c;
                } else {
                    layoutParams2.width = i12 - i10;
                    layoutParams2.height = i13;
                    childAt.setPadding(childAt.getPaddingLeft(), i14, childAt.getPaddingRight(), i15);
                    childAt.requestLayout();
                }
            }
        }

        @Override // miuix.animation.FolmeObject
        public final Folme.ObjectFolmeImpl folme() {
            return this.f2041f;
        }

        @Override // miuix.animation.FolmeObject
        public final void setFolmeImpl(Folme.ObjectFolmeImpl objectFolmeImpl) {
            this.f2041f = objectFolmeImpl;
        }
    }

    public e(Context context, View view) {
        super(context, view);
        this.f2010s0 = true;
        this.f2011t0 = 35;
        this.f28887a0 = true;
        this.f2001j0 = new d(this.f28905o, new Ag.d());
        this.f2007p0 = this.f28905o.getResources().getDimension(C3113a.f.miuix_appcompat_drop_down_menu_radius);
    }

    public static void A(e eVar, C3283b c3283b, int i10, int i11, int i12) {
        Rect rect = eVar.f2003l0;
        int i13 = c3283b.f28064a;
        int i14 = c3283b.f28065c + i11;
        int i15 = rect.bottom;
        if (i14 > i15) {
            rect.top = (i15 - i14) + i11;
        } else {
            rect.top = i11;
            rect.bottom = i14;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(c3283b.f28069i, c3283b.f28079s) & 7;
        if (absoluteGravity != 1) {
            if (absoluteGravity != 5) {
                rect.left = i10;
                rect.right = Math.min(i10 + i13, rect.right);
            } else {
                rect.right = i12 + i10;
                rect.left = Math.max(i10 - i13, rect.left);
            }
        }
    }

    public static void B(e eVar) {
        d dVar;
        int i10;
        d dVar2 = eVar.f2002k0;
        if (dVar2 == null) {
            return;
        }
        SmoothFrameLayout2 smoothFrameLayout2 = dVar2.f2017a;
        int i11 = C3113a.h.mask;
        smoothFrameLayout2.findViewById(i11).setVisibility(0);
        d dVar3 = eVar.f2001j0;
        SmoothFrameLayout2 smoothFrameLayout22 = dVar3.f2017a;
        View viewFindViewById = smoothFrameLayout22.findViewById(i11);
        IStateStyle iStateStyleState = Folme.use((View) smoothFrameLayout22).state();
        ViewProperty viewProperty = ViewProperty.SCALE_X;
        Float fValueOf = Float.valueOf(1.0f);
        ViewProperty viewProperty2 = ViewProperty.SCALE_Y;
        Float fValueOf2 = Float.valueOf(1.0f);
        AnimConfig animConfig = f.f2038j;
        iStateStyleState.to(viewProperty, fValueOf, viewProperty2, fValueOf2, animConfig);
        Folme.use(viewFindViewById).state().to(ViewProperty.AUTO_ALPHA, Float.valueOf(0.0f), animConfig);
        d dVar4 = eVar.f2002k0;
        C3283b c3283b = dVar4.e;
        SmoothFrameLayout2 smoothFrameLayout23 = dVar4.f2017a;
        f fVar = dVar4.f2022i;
        fVar.f2040c = smoothFrameLayout23.getWidth();
        Rect rect = c3283b.f28077q;
        Rect rect2 = eVar.f2002k0.f2023j;
        Rect rect3 = dVar3.f2023j;
        Rect rectD = D(rect3, rect2);
        int iWidth = rectD.width();
        int iHeight = rectD.height();
        int i12 = rect3.left - rectD.left;
        int i13 = rect3.top - rectD.top;
        int iWidth2 = rect3.width() + i12;
        int iHeight2 = rect3.height() + i13;
        int left = smoothFrameLayout23.getLeft();
        int top = smoothFrameLayout23.getTop();
        int right = smoothFrameLayout23.getRight();
        int bottom = smoothFrameLayout23.getBottom();
        int i14 = rect.left;
        int i15 = rectD.left;
        int i16 = i14 - i15;
        int i17 = rect.top;
        int i18 = rectD.top;
        int i19 = i17 - i18;
        int i20 = rect.right - i15;
        int i21 = rect.bottom - i18;
        d dVar5 = eVar.f2002k0;
        int i22 = dVar5.f2028o;
        int i23 = dVar5.f2025l;
        int i24 = dVar5.f2029p;
        int i25 = dVar5.f2026m;
        int i26 = dVar5.f2030q;
        int i27 = dVar5.f2027n;
        dVar5.f2018c.setScrollBarStyle(0);
        eVar.f2002k0.f2031r = true;
        if (fVar.f2041f == null) {
            dVar = dVar3;
            i10 = 1;
        } else {
            dVar = dVar3;
            i10 = 1;
            AnimConfig animConfigAddListeners = new AnimConfig().addListeners(new Dh.f(eVar, fVar, i12, i13, iWidth, iWidth2, iHeight, iHeight2, left, i16, top, i19, right, i20, bottom, i21, i24, i25, i26, i27, i22, i23, smoothFrameLayout23));
            animConfigAddListeners.setEase(FolmeEase.spring(0.95f, 0.2f));
            f.a aVar = f.f2035g;
            animConfigAddListeners.setSpecial(aVar, FolmeEase.spring(0.95f, 0.3f), new float[0]);
            smoothFrameLayout23.setCornerRadius(fVar.d);
            fVar.f2041f.resetTo("fraction", Float.valueOf(0.0f));
            fVar.f2041f.to(new AnimState().add("fraction", 1.0f).add(f.f2036h, 0.0f).add(aVar, 0.0d), animConfigAddListeners);
        }
        eVar.f2002k0 = null;
        SmoothFrameLayout2 smoothFrameLayout24 = dVar.f2017a;
        if (smoothFrameLayout24 != null) {
            smoothFrameLayout24.setImportantForAccessibility(i10);
        }
        View view = eVar.f2009r0;
        if (view != null) {
            view.post(new RunnableC0621s0(eVar, 4));
        }
        String string = eVar.f28905o.getResources().getString(C3113a.k.miuix_appcompat_accessibility_collapse_state);
        SmoothFrameLayout2 smoothFrameLayout25 = eVar.f2001j0.f2017a;
        if (smoothFrameLayout25 != null) {
            smoothFrameLayout25.announceForAccessibility(string);
        }
    }

    public static Rect D(Rect rect, Rect rect2) {
        Rect rect3 = new Rect();
        rect3.left = Math.min(rect.left, rect2.left);
        rect3.top = Math.min(rect.top, rect2.top);
        rect3.right = Math.max(rect.right, rect2.right);
        rect3.bottom = Math.max(rect.bottom, rect2.bottom);
        return rect3;
    }

    public static int[][] z(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i10, int i11) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, count, 2);
        View view = null;
        for (int i12 = 0; i12 < count; i12++) {
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i12, view, viewGroup);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (i11 != -1) {
                measuredWidth = Math.max(measuredWidth, i11);
            }
            int[] iArr2 = iArr[i12];
            iArr2[0] = measuredWidth;
            iArr2[1] = view.getMeasuredHeight();
        }
        return iArr;
    }

    @NonNull
    public final Rect C() {
        Rect rect = new Rect();
        C3283b c3283bClone = this.d.clone();
        Rect rect2 = c3283bClone.f28076p;
        int i10 = rect2.left;
        Rect rect3 = c3283bClone.f28078r;
        rect.set(i10 + rect3.left, rect2.top + rect3.top, rect2.right - rect3.right, rect2.bottom - rect3.bottom);
        return rect;
    }

    public final void E(View view) {
        ListView listView;
        p(view);
        C3283b c3283b = this.d;
        y(c3283b);
        this.f2003l0 = C();
        if (this.f2004m0 == null) {
            this.f2004m0 = new FrameLayout(this.f28905o);
            this.f2004m0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            u(this.f2004m0);
            this.f2004m0.setLayoutDirection(0);
            this.f2004m0.setClipChildren(false);
            this.f2004m0.setClipToPadding(false);
            ((ViewGroup) this.f2004m0.getParent()).setClipChildren(false);
            ((ViewGroup) this.f2004m0.getParent()).setClipToPadding(false);
        }
        d dVar = this.f2001j0;
        dVar.e = c3283b;
        dVar.a();
        if (e.this.f2001j0 != null && (listView = dVar.f2018c) != null) {
            ViewCompat.setAccessibilityDelegate(listView, new m(dVar));
        }
        dVar.b(view, this.f2004m0, this.f2003l0, false);
        dVar.f2019f = new a();
        boolean z4 = this.f2010s0;
        Rect rect = dVar.f2023j;
        if (!z4) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            setWidth((this.f2011t0 * 2) + iWidth);
            setHeight((this.f2011t0 * 2) + iHeight);
            int i10 = rect.left;
            int i11 = this.f2011t0;
            F(view, i10 - i11, rect.top - i11, rect);
            return;
        }
        int iWidth2 = this.f2003l0.width();
        int iHeight2 = this.f2003l0.height();
        setWidth((this.f2011t0 * 2) + iWidth2);
        setHeight((this.f2011t0 * 2) + iHeight2);
        Rect rect2 = this.f2003l0;
        int i12 = rect2.left;
        int i13 = this.f2011t0;
        F(view, i12 - i13, rect2.top - i13, rect);
    }

    public final void F(View view, int i10, int i11, Rect rect) {
        boolean zS = s();
        int i12 = this.f28907q;
        int i13 = this.f28906p;
        if (zS) {
            setElevation(i13 + i12);
        }
        n(i13 + i12, this.f2001j0.f2017a);
        Rect rect2 = new Rect();
        view.getGlobalVisibleRect(rect2);
        int width = getWidth();
        int height = getHeight();
        if (rect == null) {
            rect = new Rect();
            rect.set(i10, i11, width + i10, height + i11);
        }
        t(C3440h.f(0, rect2, rect, view.getLayoutDirection()));
        boolean zIsShowing = isShowing();
        C3440h.f fVar = this.f28886a;
        if (!zIsShowing) {
            HapticCompat.d(miuix.view.g.f26597A, fVar, miuix.view.g.f26613n);
        }
        v(i10, view, i11);
        fVar.setElevation(0.0f);
        if (this.f28891d0 || this.f28890c0 == null) {
            e(fVar.getRootView());
        }
        C3357a.b(this.f28905o, this);
    }

    @Override // ui.C3440h
    public final void l() {
        C3440h.f fVar = this.f28886a;
        int i10 = this.f2011t0;
        fVar.setPadding(i10, i10, i10, i10);
        super.l();
    }

    @Override // ui.C3440h
    public final void o(ListAdapter listAdapter) {
        this.f2001j0.b = listAdapter;
    }

    @Override // ui.C3440h
    public final void r(InterfaceC3282a interfaceC3282a) {
        this.f2001j0.d = interfaceC3282a;
    }

    @Override // android.widget.PopupWindow
    public final void setClippingEnabled(boolean z4) {
        C3440h.f fVar = this.f28886a;
        if (fVar != null) {
            if (z4) {
                this.f2011t0 = 0;
            } else {
                this.f2011t0 = 35;
            }
            int i10 = this.f2011t0;
            fVar.setPadding(i10, i10, i10, i10);
        }
        super.setClippingEnabled(z4);
    }

    @Override // ui.C3440h
    public final void t(int i10) {
        if (!this.f28891d0 && this.f28890c0 == null) {
            this.f28890c0 = new C3436d((View) this.b.findViewById(C3113a.h.spring_back).getParent());
        }
        super.t(i10);
    }

    @Override // android.widget.PopupWindow
    public final void update() {
        this.f2001j0.c();
    }

    @Override // ui.C3440h
    public final void x(@NonNull View view) {
        this.f2001j0.c();
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SmoothFrameLayout2 f2017a;
        public ListAdapter b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ListView f2018c;
        public InterfaceC3282a d;
        public C3283b e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public AdapterView.OnItemClickListener f2019f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Context f2020g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public f f2022i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public View f2024k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f2025l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f2026m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f2027n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f2028o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f2029p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f2030q;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2021h = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Rect f2023j = new Rect();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f2031r = false;

        public class a implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f2033a;

            /* JADX DEBUG: Incorrect args count in method signature: ()V */
            public a(View view) {
                this.f2033a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                d dVar = d.this;
                boolean z4 = !dVar.f2031r && (dVar.b != null ? dVar.d.b(i13 - i11, dVar.e) : true);
                this.f2033a.setEnabled(z4);
                dVar.f2018c.setVerticalScrollBarEnabled(z4);
            }
        }

        public class b implements View.OnTouchListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f2034a = -1;

            public b() {
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int firstVisiblePosition;
                int i10;
                View childAt;
                int x2 = (int) motionEvent.getX();
                int y10 = (int) motionEvent.getY();
                d dVar = d.this;
                int iPointToPosition = dVar.f2018c.pointToPosition(x2, y10);
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1 || action == 3 || action == 6) {
                        this.f2034a = -1;
                        dVar.f2018c.postDelayed(new Z(view, 3), ViewConfiguration.getPressedStateDuration());
                    }
                } else if (iPointToPosition != -1 && (firstVisiblePosition = iPointToPosition - dVar.f2018c.getFirstVisiblePosition()) != (i10 = this.f2034a)) {
                    if (i10 != -1 && (childAt = dVar.f2018c.getChildAt(i10)) != null) {
                        childAt.setPressed(false);
                    }
                    dVar.f2018c.getChildAt(firstVisiblePosition).setPressed(true);
                    this.f2034a = firstVisiblePosition;
                }
                return false;
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public d(Context context, Ag.d dVar) {
            this.f2020g = context;
            this.d = dVar;
        }

        public final void a() {
            if (this.f2017a == null) {
                Context context = this.f2020g;
                this.f2017a = (SmoothFrameLayout2) LayoutInflater.from(context).inflate(C3113a.j.miuix_appcompat_hyper_popup_list, (ViewGroup) null);
                Drawable drawableG = Zh.d.g(context, C3113a.c.immersionWindowBackground);
                if (drawableG instanceof SmoothContainerDrawable2) {
                    ((SmoothContainerDrawable2) drawableG).d(e.this.f2007p0);
                }
                if (drawableG != null) {
                    this.f2017a.setBackground(drawableG);
                }
                this.f2017a.addOnLayoutChangeListener(new a(this.f2017a.findViewById(C3113a.h.spring_back)));
            }
            ListView listView = (ListView) this.f2017a.findViewById(R.id.list);
            this.f2018c = listView;
            if (listView != null) {
                listView.setOnTouchListener(new b());
                this.f2018c.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: Dh.k
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                        e.d dVar = this.f2063a;
                        int headerViewsCount = i10 - dVar.f2018c.getHeaderViewsCount();
                        if (dVar.f2019f == null || headerViewsCount < 0 || headerViewsCount >= dVar.b.getCount()) {
                            return;
                        }
                        dVar.f2019f.onItemClick(adapterView, view, headerViewsCount, j10);
                    }
                });
                this.f2018c.setAdapter(this.b);
            }
        }

        public final void b(View view, FrameLayout frameLayout, Rect rect, boolean z4) {
            C3283b c3283b = this.e;
            Rect rect2 = c3283b.f28077q;
            e eVar = e.this;
            if (z4) {
                int i10 = rect2.left;
                int i11 = eVar.f2011t0;
                rect2.left = i10 - i11;
                rect2.top -= i11;
                rect2.right -= i11;
                rect2.bottom -= i11;
            }
            ListAdapter listAdapter = this.b;
            ListView listView = this.f2018c;
            int i12 = c3283b.f28064a;
            int i13 = this.f2021h;
            Context context = this.f2020g;
            c3283b.f28074n = e.z(listAdapter, listView, context, i12, i13);
            this.d.a(c3283b);
            int iC = this.d.c(c3283b);
            int iG = this.d.g(c3283b);
            int i14 = c3283b.f28067g;
            int i15 = c3283b.f28068h;
            int i16 = iC + i14;
            int i17 = iG + i15;
            Rect rect3 = this.f2023j;
            rect3.set(iC, iG, i16, i17);
            if (eVar.f2010s0) {
                e.A(eVar, c3283b, iC, iG, i14);
            }
            if (!z4) {
                this.f2017a.setPivotX(i16 / 2 > rect2.centerX() ? 0.0f : i14);
                this.f2017a.setPivotY(iG > rect2.top ? 0.0f : i15);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i14, i15);
                if (eVar.f2010s0) {
                    layoutParams.leftMargin = iC - rect.left;
                    layoutParams.topMargin = iG - rect.top;
                }
                this.f2017a.setLayoutParams(layoutParams);
                FrameLayout frameLayout2 = eVar.f2004m0;
                SmoothFrameLayout2 smoothFrameLayout2 = this.f2017a;
                if (frameLayout2 == null || smoothFrameLayout2 == null) {
                    return;
                }
                if (smoothFrameLayout2.getParent() != null) {
                    ((ViewGroup) smoothFrameLayout2.getParent()).removeView(smoothFrameLayout2);
                }
                frameLayout2.addView(smoothFrameLayout2, -1);
                return;
            }
            Rect rect4 = eVar.f2001j0.f2023j;
            Rect rectD = e.D(rect4, rect3);
            b bVar = eVar.new b(context);
            eVar.f2005n0 = bVar;
            bVar.setBackgroundColor(0);
            eVar.f2005n0.setRadius(eVar.f2007p0);
            eVar.f2005n0.setElevation((eVar.f28907q * 2) + eVar.f28906p);
            int i18 = rect4.left - rectD.left;
            int i19 = rect4.top - rectD.top;
            int iWidth = rect4.width() + i18;
            int iHeight = rect4.height() + i19;
            int iWidth2 = rectD.width();
            int iHeight2 = rectD.height();
            eVar.f2005n0.b(i18, i19, iWidth, iHeight);
            eVar.f2005n0.a();
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(rectD.width(), rectD.height());
            layoutParams2.leftMargin = rectD.left - rect.left;
            layoutParams2.topMargin = rectD.top - rect.top;
            eVar.f2005n0.setLayoutParams(layoutParams2);
            frameLayout.addView(eVar.f2005n0);
            int i20 = rect2.left;
            int i21 = rectD.left;
            int i22 = i20 - i21;
            int i23 = rect2.top;
            int i24 = rectD.top;
            int i25 = i23 - i24;
            int i26 = rect2.right - i21;
            int i27 = rect2.bottom - i24;
            int i28 = iC - i21;
            int i29 = iG - i24;
            int i30 = i16 - i21;
            int i31 = i17 - i24;
            this.f2017a.setLayoutParams(new FrameLayout.LayoutParams(i30 - i28, i31 - i29));
            b bVar2 = eVar.new b(context);
            bVar2.setLayoutParams(new FrameLayout.LayoutParams(rectD.width(), rectD.height()));
            bVar2.setBackgroundColor(0);
            bVar2.b(i22, i25, i26, i27);
            bVar2.a();
            bVar2.addView(this.f2017a);
            eVar.f2005n0.addView(bVar2);
            eVar.f2006o0 = bVar2;
            SmoothFrameLayout2 smoothFrameLayout22 = this.f2017a;
            f fVar = new f();
            fVar.f2040c = -1;
            fVar.d = 0.0f;
            fVar.e = 0.0f;
            fVar.f2039a = new WeakReference<>(smoothFrameLayout22);
            this.f2022i = fVar;
            fVar.f2040c = i14;
            eVar.f2001j0.f2031r = true;
            eVar.f2002k0.f2031r = true;
            this.f2017a.getViewTreeObserver().addOnPreDrawListener(new l(this, rect2, view, i18, i19, iWidth, iWidth2, iHeight, iHeight2, i22, i28, i25, i29, i26, i30, i27, i31));
        }

        public final void c() {
            C3283b c3283b = this.e;
            e eVar = e.this;
            eVar.f2003l0 = eVar.C();
            c3283b.f28074n = e.z(this.b, this.f2018c, this.f2020g, c3283b.f28064a, this.f2021h);
            this.d.a(c3283b);
            int iC = this.d.c(c3283b);
            int iG = this.d.g(c3283b);
            int i10 = c3283b.f28067g;
            int i11 = c3283b.f28068h + iG;
            Rect rect = this.f2023j;
            rect.set(iC, iG, iC + i10, i11);
            if (!eVar.f2010s0) {
                int iWidth = rect.width();
                int iHeight = rect.height();
                eVar.setWidth(iWidth);
                eVar.setHeight(iHeight);
                eVar.update(rect.left, rect.top, rect.width(), rect.height());
                return;
            }
            e.A(eVar, c3283b, iC, iG, i10);
            int iWidth2 = eVar.f2003l0.width();
            int iHeight2 = eVar.f2003l0.height();
            eVar.setWidth(iWidth2);
            eVar.setHeight(iHeight2);
            Rect rect2 = eVar.f2003l0;
            eVar.update(rect2.left, rect2.top, rect.width(), rect.height());
        }

        public d(Context context, BaseAdapter baseAdapter, C0026e c0026e, C3283b c3283b) {
            this.f2020g = context;
            this.b = baseAdapter;
            this.d = c0026e;
            this.e = c3283b;
        }
    }
}

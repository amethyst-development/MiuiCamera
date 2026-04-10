package com.xiaomi.camera.mode.doc.ui.fragments;

import A.B2;
import A.C0535a3;
import A.C0564g2;
import A.C0617r1;
import A.C0644w3;
import A.K0;
import A.N;
import A.S;
import A.T0;
import A.X;
import A3.C0671c2;
import A3.Y;
import A3.m2;
import K2.g;
import L2.k;
import M9.c;
import O1.C0968b;
import Sa.f;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1108z0;
import X0.e;
import Xb.C1113c;
import Xe.C;
import Xe.m;
import Xe.u;
import Yb.d;
import Z.a;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import bb.InterfaceC1367a;
import cb.C1435a;
import com.android.camera.data.data.v;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.mode.doc.ui.widgets.DocRegionView;
import com.xiaomi.camera.mode.doc.ui.widgets.DocTransitionView;
import com.xiaomi.camera.mode.doc.ui.widgets.PrivacyWatermarkView;
import gd.h;
import he.C2702a;
import io.reactivex.Completable;
import j0.C2784a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kb.b;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AlertDialog;
import rf.C3245c;
import rf.C3246d;
import rf.C3247e;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes5.dex */
public class FragmentDocPreview extends BaseFragmentV2 implements InterfaceC1367a, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DocRegionView f18490a;
    public PrivacyWatermarkView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18491c = true;
    public DocTransitionView.a d;
    public e e;

    public static void Cb(FragmentDocPreview fragmentDocPreview, boolean z4) {
        if (z4) {
            Log.d(fragmentDocPreview.TAG, "ensureMediaEditorUseful: require editor installed.", new Object[0]);
            return;
        }
        Log.d(fragmentDocPreview.TAG, "ensureMediaEditorUseful: require editor not installed.", new Object[0]);
        ((C2784a.C0314a) a.h()).b.Y(163);
        InterfaceC1108z0.impl().ifPresent(new K0(fragmentDocPreview, 6));
    }

    public final void Db() {
        Rect rectI = v.i();
        Log.d(this.TAG, B2.f(rectI, "updateViewInternal: displayRect="), new Object[0]);
        DocRegionView docRegionView = this.f18490a;
        docRegionView.getClass();
        Rect rect = docRegionView.f18518f;
        rect.set(rectI);
        Log.d("DocumentView", "updatePreviewBound: previewBound=" + rect, new Object[0]);
        DocRegionView docRegionView2 = this.f18490a;
        int iF = C3294f.f(getActivity());
        docRegionView2.f18519g = iF;
        Log.d("DocumentView", C0644w3.i("updateDisplayRotation: displayRotation=", iF), new Object[0]);
        P2(true);
        int i10 = rectI.top;
        int i11 = rectI.left;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.topMargin = i10;
        layoutParams.setMarginStart(i11);
        this.b.setLayoutParams(layoutParams);
        PrivacyWatermarkView privacyWatermarkView = this.b;
        int iWidth = rectI.width();
        int iHeight = rectI.height();
        privacyWatermarkView.getClass();
        Size size = new Size(iWidth, iHeight);
        Size size2 = privacyWatermarkView.f18543c;
        if (size2 == null || !size2.equals(size)) {
            privacyWatermarkView.f18543c = size;
            privacyWatermarkView.requestLayout();
            privacyWatermarkView.invalidate();
        }
        this.b.setPrivacyWatermark(C0671c2.j());
        boolean zP = C0671c2.p();
        if (zP) {
            PrivacyWatermarkView privacyWatermarkView2 = this.b;
            if (privacyWatermarkView2.getVisibility() != 0 && !Yb.e.b(privacyWatermarkView2.d)) {
                privacyWatermarkView2.d = Yb.e.a(privacyWatermarkView2);
            }
        } else {
            PrivacyWatermarkView privacyWatermarkView3 = this.b;
            C1113c.a(new Animator[]{privacyWatermarkView3.d}, d.f10301a);
            privacyWatermarkView3.setVisibility(4);
        }
        c2(zP);
    }

    @Override // bb.InterfaceC1367a
    public final void P2(boolean z4) {
        DocRegionView docRegionView = this.f18490a;
        if (docRegionView != null) {
            if (z4) {
                if (docRegionView.getVisibility() == 0) {
                    return;
                }
                docRegionView.setVisibility(0);
            } else if (docRegionView.getVisibility() == 0) {
                docRegionView.d.reset();
                docRegionView.invalidate();
                docRegionView.setVisibility(8);
            }
        }
    }

    @Override // kb.b
    public final void W8(boolean z4) {
        if (z4) {
            PrivacyWatermarkView privacyWatermarkView = this.b;
            if (privacyWatermarkView.getVisibility() != 0 && !Yb.e.b(privacyWatermarkView.d)) {
                privacyWatermarkView.d = Yb.e.a(privacyWatermarkView);
            }
        } else {
            PrivacyWatermarkView privacyWatermarkView2 = this.b;
            C1113c.a(new Animator[]{privacyWatermarkView2.d}, d.f10301a);
            privacyWatermarkView2.setVisibility(4);
        }
        c2(z4);
    }

    @Override // kb.b
    public final void c2(boolean z4) {
        InterfaceC1086o.impl().ifPresent(new Y(z4, 6));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 4089;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return f.fragment_doc_preview;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentDocPreview";
    }

    @Override // kb.b
    public final void ia() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            getCameraMainViewModel().d().a(c.b);
            C1435a.a(activity);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        Log.d(this.TAG, "initView: started", new Object[0]);
        this.f18490a = (DocRegionView) view.findViewById(Sa.d.document_view);
        this.b = (PrivacyWatermarkView) view.findViewById(Sa.d.privacy_watermark_view);
        W8(false);
        this.b.setRotation(getCameraMainViewModel().a().f5062j);
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:20:0x009b */
    @Override // bb.InterfaceC1367a
    @MainThread
    public final void jb(k kVar) {
        ArrayList arrayList;
        float f10;
        float f11;
        float f12;
        float fHeight;
        int i10;
        float f13;
        float fWidth;
        int i11 = 2;
        Log.d(this.TAG, "startDocShotTransition: ", new Object[0]);
        final DocTransitionView.a aVar = this.d;
        if (aVar != null) {
            final DocTransitionView docTransitionView = ((FragmentDocShot) kVar.b).f18493a;
            if (docTransitionView != null) {
                StringBuilder sb2 = new StringBuilder("startTransition: maxWidth=");
                int i12 = docTransitionView.f18524a;
                sb2.append(i12);
                sb2.append(", maxHeight=");
                int i13 = docTransitionView.b;
                sb2.append(i13);
                Log.d("DocTransitionView", sb2.toString(), new Object[0]);
                Bitmap bitmap = aVar.f18529c;
                docTransitionView.f18527g = bitmap;
                docTransitionView.setVisibility(0);
                g gVar = new g(i11, docTransitionView, aVar);
                Za.b bVar = aVar.f18528a;
                int iF = C3294f.f(bVar.b.getActivity());
                float[] fArr = aVar.e;
                if (iF == 0) {
                    arrayList = new ArrayList(fArr.length);
                    int length = fArr.length;
                    int i14 = 0;
                    int i15 = 0;
                    while (i14 < length) {
                        int i16 = i15 + 1;
                        arrayList.add(Float.valueOf(fArr[i14] + (i15 % 2 == 0 ? bVar.a().left : bVar.a().top)));
                        i14++;
                        i15 = i16;
                    }
                } else if (iF == 90) {
                    arrayList = new ArrayList(fArr.length);
                    int length2 = fArr.length;
                    int i17 = 0;
                    int i18 = 0;
                    while (i17 < length2) {
                        float f14 = fArr[i17];
                        int i19 = i18 + 1;
                        arrayList.add(Float.valueOf(i18 % 2 == 0 ? fArr[i19] + bVar.a().left : bVar.a().top + (bVar.a().height() - fArr[i18 - 1])));
                        i17++;
                        i18 = i19;
                    }
                    Collections.rotate(arrayList, -2);
                } else if (iF == 180) {
                    arrayList = new ArrayList(fArr.length);
                    int length3 = fArr.length;
                    int i20 = 0;
                    int i21 = 0;
                    while (i20 < length3) {
                        float f15 = fArr[i20];
                        int i22 = i21 + 1;
                        if (i21 % 2 == 0) {
                            fHeight = bVar.a().width() - f15;
                            i10 = bVar.a().left;
                        } else {
                            fHeight = bVar.a().height() - f15;
                            i10 = bVar.a().top;
                        }
                        arrayList.add(Float.valueOf(fHeight + i10));
                        i20++;
                        i21 = i22;
                    }
                    Collections.rotate(arrayList, -4);
                } else {
                    if (iF != 270) {
                        throw new IllegalArgumentException("illegal display rotation!");
                    }
                    arrayList = new ArrayList(fArr.length);
                    int length4 = fArr.length;
                    int i23 = 0;
                    int i24 = 0;
                    while (i23 < length4) {
                        float f16 = fArr[i23];
                        int i25 = i24 + 1;
                        if (i24 % 2 == 0) {
                            fWidth = bVar.a().width() - fArr[i25];
                            f13 = bVar.a().left;
                        } else {
                            f13 = fArr[i24 - 1];
                            fWidth = bVar.a().top;
                        }
                        arrayList.add(Float.valueOf(fWidth + f13));
                        i23++;
                        i24 = i25;
                    }
                    Collections.rotate(arrayList, -6);
                }
                float[] fArrQ0 = u.q0(arrayList);
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (C3294f.f28108n) {
                    f10 = i13;
                    f11 = i12;
                } else {
                    f10 = i12;
                    f11 = i13;
                }
                float f17 = 2;
                float fWidth2 = ((bVar.a().width() - f10) / f17) + bVar.a().left;
                if (!C3294f.f28108n) {
                    i12 = i13;
                }
                int iRound = Math.round((r13.height() - i12) / 2.0f) + C3290b.p(0).top;
                Log.d("DocTransitionView", C0644w3.i("getAnimInEndPoints: endTopMargin=", iRound), new Object[0]);
                float f18 = width;
                float f19 = height;
                if (f18 / f19 < f10 / f11) {
                    float f20 = (f18 * f11) / f19;
                    fWidth2 = X.e(f10, f20, f17, fWidth2);
                    f12 = iRound;
                    f10 = f20;
                } else {
                    float f21 = (f19 * f10) / f18;
                    float f22 = iRound + ((f11 - f21) / f17);
                    f11 = f21;
                    f12 = f22;
                }
                float f23 = f10 + fWidth2;
                float f24 = f11 + f12;
                float[] fArr2 = {fWidth2, f12, f23, f12, f23, f24, fWidth2, f24};
                String string = Arrays.toString(fArrQ0);
                l.e(string, "toString(...)");
                String string2 = Arrays.toString(fArr2);
                l.e(string2, "toString(...)");
                Log.d("DocTransitionView", N.g("animIn: startPoints=", string, ", endPoints=", string2), new Object[0]);
                ValueAnimator valueAnimator = new ValueAnimator();
                ArrayList arrayList2 = new ArrayList(fArrQ0.length);
                int length5 = fArrQ0.length;
                int i26 = 0;
                int i27 = 0;
                while (i26 < length5) {
                    arrayList2.add(PropertyValuesHolder.ofFloat(C0644w3.i("point_", i27), fArrQ0[i26], fArr2[i27]));
                    i26++;
                    fArrQ0 = fArrQ0;
                    i27++;
                }
                PropertyValuesHolder[] propertyValuesHolderArr = (PropertyValuesHolder[]) arrayList2.toArray(new PropertyValuesHolder[0]);
                valueAnimator.setValues((PropertyValuesHolder[]) Arrays.copyOf(propertyValuesHolderArr, propertyValuesHolderArr.length));
                valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: db.a
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator anim) {
                        int i28 = DocTransitionView.f18523k;
                        l.f(anim, "anim");
                        C3246d c3246dV = C3247e.v(0, 8);
                        ArrayList arrayList3 = new ArrayList(m.y(c3246dV, 10));
                        Iterator<Integer> it = c3246dV.iterator();
                        while (((C3245c) it).hasNext()) {
                            Object animatedValue = anim.getAnimatedValue("point_" + ((C) it).nextInt());
                            l.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            arrayList3.add((Float) animatedValue);
                        }
                        float[] fArrQ02 = u.q0(arrayList3);
                        DocTransitionView docTransitionView2 = docTransitionView;
                        docTransitionView2.d.setPolyToPoly(aVar.d, 0, fArrQ02, 0, 4);
                        docTransitionView2.invalidate();
                    }
                });
                long j10 = DocTransitionView.f18520h;
                valueAnimator.setDuration(j10);
                ObjectAnimator objectAnimatorOfArgb = ObjectAnimator.ofArgb(docTransitionView, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, 0, 1912602624);
                objectAnimatorOfArgb.setDuration(j10 / ((long) 2));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.addListener(new com.xiaomi.camera.mode.doc.ui.widgets.a(gVar, fArr2, docTransitionView, aVar));
                animatorSet.playTogether(valueAnimator, objectAnimatorOfArgb);
                animatorSet.start();
                docTransitionView.f18526f = animatorSet;
            }
        } else {
            int i28 = FragmentDocShot.f18492c;
        }
        this.d = null;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        Log.d(this.TAG, "notifyAfterFrameAvailable: ", new Object[0]);
        Db();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.m0()) {
            return;
        }
        if (this.e == null) {
            this.e = new e(getActivity());
        }
        this.e.b(new C0564g2(this, 3));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final boolean notifyLayoutResetType() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        P2(false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        P2(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        AlertDialog alertDialog;
        super.onStop();
        c2(false);
        e eVar = this.e;
        if (eVar == null || (alertDialog = eVar.b) == null) {
            return;
        }
        alertDialog.dismiss();
        eVar.b = null;
    }

    @Override // bb.InterfaceC1367a
    public final void p3(@NonNull float[] fArr, @NonNull C2702a.b quadStatus, @NonNull Size size) {
        DocRegionView docRegionView;
        PointF[] pointFArrE;
        int i10 = 0;
        if (!isResumed() || (docRegionView = this.f18490a) == null) {
            return;
        }
        l.f(quadStatus, "quadStatus");
        if (docRegionView.getVisibility() == 0) {
            String string = Arrays.toString(fArr);
            l.e(string, "toString(...)");
            LogC.v("DocumentView", "updateDocument: frameSize=" + size + ", quadStatus=" + quadStatus + ", regionPoints=" + string, new Object[0]);
            C2702a.b bVar = C2702a.b.f22485a;
            Path path = docRegionView.d;
            if (quadStatus == bVar || fArr.length != 8) {
                path.reset();
                docRegionView.invalidate();
                return;
            }
            C2702a.b bVar2 = C2702a.b.b;
            AnimatorSet animatorSet = docRegionView.f18516a;
            if (quadStatus != bVar2) {
                animatorSet.end();
            } else if (!animatorSet.isRunning()) {
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(docRegionView, PropertyValuesHolder.ofFloat("alpha", 0.0f));
                l.e(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
                ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(docRegionView, PropertyValuesHolder.ofFloat("alpha", 1.0f));
                l.e(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
                animatorSet.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
                animatorSet.setDuration(DocRegionView.f18515h);
                animatorSet.start();
            }
            Rect rect = docRegionView.f18518f;
            float fWidth = rect.width();
            float fHeight = rect.height();
            if (rect.isEmpty()) {
                pointFArrE = C0535a3.E(Arrays.copyOf(fArr, fArr.length));
            } else {
                float fMax = Math.max(Math.min(fWidth, fHeight) / Math.min(size.getWidth(), size.getHeight()), Math.max(fWidth, fHeight) / Math.max(size.getWidth(), size.getHeight()));
                LogC.v("DocumentView", S.e(fMax, "updateDocument: previewScaleRatio="), new Object[0]);
                ArrayList arrayList = new ArrayList(fArr.length);
                for (float f10 : fArr) {
                    arrayList.add(Float.valueOf(f10 * fMax));
                }
                float[] fArrQ0 = u.q0(arrayList);
                pointFArrE = C0535a3.E(Arrays.copyOf(fArrQ0, fArrQ0.length));
            }
            RectF rectF = new RectF(rect);
            rectF.inset(18.0f, 18.0f);
            for (PointF pointF : pointFArrE) {
                if (rectF.contains(pointF.x, pointF.y)) {
                    Matrix matrix = docRegionView.e;
                    matrix.reset();
                    matrix.postRotate(-docRegionView.f18519g);
                    int i11 = docRegionView.f18519g;
                    if (i11 == 0) {
                        matrix.postTranslate(rect.left, rect.top);
                    } else if (i11 == 90) {
                        matrix.postTranslate(rect.left, rect.bottom);
                    } else if (i11 == 180) {
                        matrix.postTranslate(rect.right, rect.bottom);
                    } else if (i11 == 270) {
                        matrix.postTranslate(rect.right, rect.top);
                    }
                    path.reset();
                    int length = pointFArrE.length;
                    int i12 = 0;
                    while (i10 < length) {
                        PointF pointF2 = pointFArrE[i10];
                        int i13 = i12 + 1;
                        if (i12 == 0) {
                            path.moveTo(pointF2.x, pointF2.y);
                        } else {
                            path.lineTo(pointF2.x, pointF2.y);
                        }
                        i10++;
                        i12 = i13;
                    }
                    path.close();
                    docRegionView.invalidate();
                    return;
                }
            }
            Log.d("DocumentView", "updateDocument: near threshold, reset", new Object[0]);
            path.reset();
            docRegionView.invalidate();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        int i12 = 0;
        P2(false);
        PrivacyWatermarkView privacyWatermarkView = this.b;
        C1113c.a(new Animator[]{privacyWatermarkView.d}, d.f10301a);
        privacyWatermarkView.setVisibility(4);
        if ((i11 & 64) != 0) {
            Log.d(this.TAG, "provideAnimateElement: restart mode", new Object[0]);
            boolean zBooleanValue = ((Boolean) T3.b.impl().map(new Za.a(i10, i12)).orElse(Boolean.FALSE)).booleanValue();
            if (this.f18491c != zBooleanValue) {
                this.f18491c = zBooleanValue;
                Log.d(this.TAG, "provideAnimateElement: mLastZoomVisibility=" + this.f18491c + ", newZoomVisibility=" + zBooleanValue, new Object[0]);
                c2(false);
            }
        }
        if ((i11 & 256) != 0) {
            Log.d(this.TAG, "provideAnimateElement: ori changed", new Object[0]);
            DocRegionView docRegionView = this.f18490a;
            if (docRegionView != null) {
                int iF = C3294f.f(getActivity());
                docRegionView.f18519g = iF;
                Log.d("DocumentView", C0644w3.i("updateDisplayRotation: displayRotation=", iF), new Object[0]);
            }
        }
        if ((i11 & 512) != 0) {
            Log.d(this.TAG, "provideAnimateElement: layout changed", new Object[0]);
            Db();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        Log.d(this.TAG, C0644w3.i("provideRotateItem: newDegree=", i10), new Object[0]);
        this.b.setRotation(i10);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        S3.g gVar = (S3.g) fVar;
        gVar.a(InterfaceC1367a.class, this);
        gVar.a(b.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        S3.g gVar = (S3.g) fVar;
        gVar.b(InterfaceC1367a.class, this);
        gVar.b(b.class, this);
        int i10 = FragmentDocShot.f18492c;
        InterfaceC1065d0.impl().ifPresent(new E3.b(new C0968b(2), 7));
    }

    @Override // bb.InterfaceC1367a
    @MainThread
    public final void wa(Bitmap bitmap, float[] fArr, Size size, h hVar) {
        Log.d(this.TAG, "pendingDocShotTransition: ", new Object[0]);
        InterfaceC1064d.impl().ifPresent(new C0617r1(29));
        this.d = new DocTransitionView.a(bitmap, fArr, new Za.b(this, size), new m2(hVar));
        int i10 = FragmentDocShot.f18492c;
        InterfaceC1065d0.impl().ifPresent(new T0(new O1.l(1), 8));
    }
}

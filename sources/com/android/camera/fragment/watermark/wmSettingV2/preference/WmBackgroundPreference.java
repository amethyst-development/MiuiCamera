package com.android.camera.fragment.watermark.wmSettingV2.preference;

import A.C0644w3;
import I2.InterfaceC0884a;
import I2.q;
import Xe.m;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.cam.watermark.b;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import n9.C3012E;
import yc.C3719a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\"B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0010R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00170\u0016j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0017`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/preference/WmBackgroundPreference;", "Landroidx/preference/Preference;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "mScrollView", "Landroid/widget/HorizontalScrollView;", "isInit", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/android/camera/fragment/watermark/wmSettingV2/OnWmSettingPreviewListener;", "getListener", "()Lcom/android/camera/fragment/watermark/wmSettingV2/OnWmSettingPreviewListener;", "setListener", "(Lcom/android/camera/fragment/watermark/wmSettingV2/OnWmSettingPreviewListener;)V", "idMap", "Ljava/util/LinkedHashMap;", "Lcom/xiaomi/json/parser/data/wmimp/res/WmBackground$Background;", "Lkotlin/collections/LinkedHashMap;", "mLastSelectItem", "Lmiuix/visual/check/VisualCheckBox;", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "setOnCheckedChangeListener", "setOnWmSettingPreviewListener", "onWmSettingPreviewListener", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmBackgroundPreference extends Preference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HorizontalScrollView f15220a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC0884a f15221c;
    public final LinkedHashMap<Integer, C3719a.C0452a> d;
    public VisualCheckBox e;

    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ VisualCheckGroup f15222a;
        public final /* synthetic */ WmBackgroundPreference b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ VisualCheckBox f15223c;

        public a(VisualCheckGroup visualCheckGroup, WmBackgroundPreference wmBackgroundPreference, VisualCheckBox visualCheckBox) {
            this.f15222a = visualCheckGroup;
            this.b = wmBackgroundPreference;
            this.f15223c = visualCheckBox;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            this.f15222a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            HorizontalScrollView horizontalScrollView = this.b.f15220a;
            if (horizontalScrollView != null) {
                horizontalScrollView.smoothScrollTo(this.f15223c.getLeft(), 0);
            } else {
                l.n("mScrollView");
                throw null;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WmBackgroundPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        l.f(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    @Override // androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        if (this.b) {
            return;
        }
        this.b = true;
        View viewFindViewById = holder.findViewById(R.id.scrollView);
        l.d(viewFindViewById, "null cannot be cast to non-null type android.widget.HorizontalScrollView");
        this.f15220a = (HorizontalScrollView) viewFindViewById;
        int i10 = R.id.wm_background_group;
        View viewFindViewById2 = holder.findViewById(R.id.wm_background_group);
        l.d(viewFindViewById2, "null cannot be cast to non-null type miuix.visual.check.VisualCheckGroup");
        VisualCheckGroup visualCheckGroup = (VisualCheckGroup) viewFindViewById2;
        if (getParent() == null) {
            holder.findViewById(R.id.xv).setVisibility(4);
        } else {
            PreferenceGroup parent = getParent();
            l.c(parent);
            int preferenceCount = parent.getPreferenceCount();
            int i11 = 0;
            while (true) {
                if (i11 >= preferenceCount) {
                    i11 = -1;
                    break;
                }
                PreferenceGroup parent2 = getParent();
                l.c(parent2);
                Preference preference = parent2.getPreference(i11);
                l.e(preference, "getPreference(...)");
                if (preference.equals(this)) {
                    break;
                } else {
                    i11++;
                }
            }
            PreferenceGroup parent3 = getParent();
            l.c(parent3);
            if (i11 == parent3.getPreferenceCount() - 1) {
            }
        }
        b bVarA = C3012E.f26691a.a();
        if (bVarA == null) {
            return;
        }
        String string = getContext().getString(R.string.gij);
        l.e(string, "getString(...)");
        String strH = bVarA.f18248f.h();
        if (strH == null) {
            strH = bVarA.l().b.b.b.get(0).f30386a;
        }
        Iterator<C3719a.C0452a> it = bVarA.l().b.b.b.iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                View viewFindViewById3 = holder.findViewById(i10);
                VisualCheckGroup visualCheckGroup2 = viewFindViewById3 instanceof VisualCheckGroup ? (VisualCheckGroup) viewFindViewById3 : null;
                if (visualCheckGroup2 != null) {
                    visualCheckGroup2.setOnCheckedChangeListener(new q(this));
                }
                VisualCheckBox visualCheckBox = this.e;
                if (visualCheckBox != null) {
                    visualCheckGroup.getViewTreeObserver().addOnGlobalLayoutListener(new a(visualCheckGroup, this, visualCheckBox));
                    return;
                }
                return;
            }
            C3719a.C0452a next = it.next();
            int i13 = i12 + 1;
            if (i12 < 0) {
                m.E();
                throw null;
            }
            C3719a.C0452a c0452a = next;
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.enq, (ViewGroup) visualCheckGroup, false);
            l.d(viewInflate, "null cannot be cast to non-null type miuix.visual.check.VisualCheckBox");
            VisualCheckBox visualCheckBox2 = (VisualCheckBox) viewInflate;
            View viewFindViewById4 = visualCheckBox2.findViewById(R.id.wm_background_item_image);
            l.d(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
            ImageView imageView = (ImageView) viewFindViewById4;
            Path pathResolve = bVarA.f18246a.resolve(C3719a.b.C0453a.a(c0452a.f30387c).f30391c);
            imageView.setImageBitmap(pathResolve != null ? BitmapFactory.decodeFile(pathResolve.toString()) : null);
            imageView.setContentDescription(getContext().getString(R.string.gxw, string, Integer.valueOf(i13)));
            visualCheckBox2.setId(View.generateViewId());
            visualCheckGroup.addView(visualCheckBox2);
            if (c0452a.f30386a.equals(strH)) {
                visualCheckBox2.setChecked(true);
                this.e = visualCheckBox2;
            }
            Log.d("TAG", C0644w3.i("onBindViewHolder: ", visualCheckBox2.getId()), new Object[0]);
            this.d.put(Integer.valueOf(visualCheckBox2.getId()), c0452a);
            i12 = i13;
            i10 = R.id.wm_background_group;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    public WmBackgroundPreference(Context context, AttributeSet attributeSet, int i10) {
        attributeSet = (i10 & 2) != 0 ? null : attributeSet;
        l.f(context, "context");
        super(context, attributeSet, 0, R.attr.amj);
        this.d = new LinkedHashMap<>();
        setLayoutResource(R.layout.enp);
    }
}

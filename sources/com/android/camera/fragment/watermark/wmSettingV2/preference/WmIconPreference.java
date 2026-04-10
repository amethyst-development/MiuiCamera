package com.android.camera.fragment.watermark.wmSettingV2.preference;

import A.C0559f2;
import A.G3;
import A.N;
import Cg.p;
import I2.InterfaceC0884a;
import L2.a;
import L2.f;
import L2.g;
import Xe.k;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmIconPreference;
import com.android.camera.log.Log;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.cam.watermark.b;
import com.xiaomi.idm.api.IDMServer;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AlertDialog;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import n9.C3012E;
import n9.I;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 <2\u00020\u0001:\u0001<B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020#H\u0002J\u0012\u0010'\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\u0010\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020,H\u0002J\u000e\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020\u001bJ\u000e\u0010/\u001a\u00020#2\u0006\u0010.\u001a\u00020\u001dJ\b\u00100\u001a\u00020#H\u0002J\b\u00101\u001a\u00020#H\u0002J\u0010\u00102\u001a\u00020#2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u00103\u001a\u00020\u00132\u0006\u00104\u001a\u00020,H\u0002J\u000e\u00105\u001a\u00020#2\u0006\u00104\u001a\u00020,J\u0010\u00106\u001a\u00020#2\u0006\u00107\u001a\u000208H\u0002J\b\u00109\u001a\u00020#H\u0002J\b\u0010:\u001a\u00020#H\u0002J\b\u0010;\u001a\u00020#H\u0016R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/preference/WmIconPreference;", "Landroidx/preference/Preference;", "context", "Landroid/content/Context;", IDMServer.PERSIST_TYPE_ACTIVITY, "Landroid/app/Activity;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/app/Activity;Landroid/util/AttributeSet;II)V", "mActivity", "mScrollView", "Landroid/widget/HorizontalScrollView;", "watermarkIconContainer", "Lmiuix/visual/check/VisualCheckGroup;", "mwReferenceIconOff", "Lmiuix/visual/check/VisualCheckBox;", "mwReferenceIconDefault", "mwReferenceIconAdd", "mLastSelectItem", "mCurDeletePosition", "mDynamicIconIds", "", "mGalleryRequestListener", "Lcom/android/camera/fragment/watermark/wmSettingV2/OnSysGalleryRequestListener;", "mWmSettingPreviewListener", "Lcom/android/camera/fragment/watermark/wmSettingV2/OnWmSettingPreviewListener;", "isInit", "", "lastClickTime", "", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "loadIconData", "deleteIconData", "fileName", "", "initCustomIconItem", "resultUri", "Landroid/net/Uri;", "setOnGalleryRequestListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnWmSettingPreviewListener", "setAddCustomIconListener", "setCheckedChangeListener", "addCustomIconItem", "createCheckBox", "uri", "requestAddIcon", "showDeleteDialog", "checkBox", "Landroid/view/View;", "resetContentDesc", "initReferenceCheckState", "onDetached", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmIconPreference extends Preference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentActivity f15228a;
    public HorizontalScrollView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public VisualCheckGroup f15229c;
    public VisualCheckBox d;
    public VisualCheckBox e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public VisualCheckBox f15230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f15232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WmSettingFragment f15233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InterfaceC0884a f15234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f15235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f15236l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WmIconPreference(Context context, FragmentActivity activity) {
        super(context, null, 0, R.attr.amj);
        l.f(context, "context");
        l.f(activity, "activity");
        this.f15228a = activity;
        this.f15231g = -1;
        this.f15232h = new ArrayList();
        setLayoutResource(R.layout.enw);
    }

    public final VisualCheckBox h(Uri uri) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        VisualCheckGroup visualCheckGroup = this.f15229c;
        if (visualCheckGroup == null) {
            l.n("watermarkIconContainer");
            throw null;
        }
        View viewInflate = layoutInflaterFrom.inflate(R.layout.enx, (ViewGroup) visualCheckGroup, false);
        l.d(viewInflate, "null cannot be cast to non-null type miuix.visual.check.VisualCheckBox");
        final VisualCheckBox visualCheckBox = (VisualCheckBox) viewInflate;
        visualCheckBox.setId(View.generateViewId());
        visualCheckBox.setTag(uri.getPath());
        Context context = getContext();
        ArrayList arrayList = this.f15232h;
        visualCheckBox.setContentDescription(context.getString(R.string.gi_, Integer.valueOf(arrayList.size() + 1)));
        ((ImageView) visualCheckBox.findViewById(R.id.watermark_icon_item_image)).setImageURI(uri);
        ImageView imageView = (ImageView) visualCheckBox.findViewById(R.id.watermark_icon_item_delete_icon);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: L2.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WmIconPreference wmIconPreference = this.f4630a;
                AlertDialog.a aVar = new AlertDialog.a(wmIconPreference.f15228a);
                aVar.H(R.string.gsj);
                aVar.d(true);
                aVar.B(R.string.fqs, new d(0, wmIconPreference, visualCheckBox));
                aVar.s(R.string.ffo, new G3());
                aVar.L();
            }
        });
        imageView.setContentDescription(imageView.getContext().getString(R.string.gi9, Integer.valueOf(arrayList.size() + 1)));
        arrayList.add(Integer.valueOf(visualCheckBox.getId()));
        return visualCheckBox;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c3  */
    @Override // androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        String strSubstring;
        I i10;
        I i11;
        I i12;
        I i13;
        I i14;
        String strR;
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        if (this.f15235k) {
            return;
        }
        this.f15235k = true;
        View viewFindViewById = holder.findViewById(R.id.scrollView);
        l.d(viewFindViewById, "null cannot be cast to non-null type android.widget.HorizontalScrollView");
        this.b = (HorizontalScrollView) viewFindViewById;
        View viewFindViewById2 = holder.findViewById(R.id.enw);
        l.d(viewFindViewById2, "null cannot be cast to non-null type miuix.visual.check.VisualCheckGroup");
        this.f15229c = (VisualCheckGroup) viewFindViewById2;
        View viewFindViewById3 = holder.findViewById(R.id.wm_icon_off);
        l.d(viewFindViewById3, "null cannot be cast to non-null type miuix.visual.check.VisualCheckBox");
        View viewFindViewById4 = holder.findViewById(R.id.wm_icon_default);
        l.d(viewFindViewById4, "null cannot be cast to non-null type miuix.visual.check.VisualCheckBox");
        this.d = (VisualCheckBox) viewFindViewById4;
        C3012E c3012e = C3012E.f26691a;
        b bVarA = c3012e.a();
        if (bVarA != null && (strR = bVarA.r()) != null) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strR);
            VisualCheckBox visualCheckBox = this.d;
            if (visualCheckBox == null) {
                l.n("mwReferenceIconDefault");
                throw null;
            }
            ((ImageView) visualCheckBox.findViewById(R.id.default_icon_iv)).setImageBitmap(bitmapDecodeFile);
        }
        View viewFindViewById5 = holder.findViewById(R.id.wm_icon_add);
        l.d(viewFindViewById5, "null cannot be cast to non-null type miuix.visual.check.VisualCheckBox");
        this.e = (VisualCheckBox) viewFindViewById5;
        if (getParent() == null) {
            holder.findViewById(R.id.xv).setVisibility(4);
        } else {
            PreferenceGroup parent = getParent();
            l.c(parent);
            int preferenceCount = parent.getPreferenceCount();
            int i15 = 0;
            while (true) {
                if (i15 >= preferenceCount) {
                    i15 = -1;
                    break;
                }
                PreferenceGroup parent2 = getParent();
                l.c(parent2);
                Preference preference = parent2.getPreference(i15);
                l.e(preference, "getPreference(...)");
                if (preference.equals(this)) {
                    break;
                } else {
                    i15++;
                }
            }
            PreferenceGroup parent3 = getParent();
            l.c(parent3);
            if (i15 == parent3.getPreferenceCount() - 1) {
            }
        }
        b bVarA2 = c3012e.a();
        String strA = (bVarA2 == null || (i14 = bVarA2.f18248f) == null) ? null : i14.a();
        b bVarA3 = c3012e.a();
        if (((bVarA3 == null || (i13 = bVarA3.f18248f) == null) ? null : i13.d()) != null) {
            b bVarA4 = c3012e.a();
            Boolean boolD = (bVarA4 == null || (i12 = bVarA4.f18248f) == null) ? null : i12.d();
            l.c(boolD);
            if (!boolD.booleanValue() || strA == null || strA.length() == 0 || p.Q(strA, "userData/current/icon", false)) {
                b bVarA5 = c3012e.a();
                Boolean boolD2 = (bVarA5 == null || (i11 = bVarA5.f18248f) == null) ? null : i11.d();
                l.c(boolD2);
                if (!boolD2.booleanValue()) {
                    VisualCheckGroup visualCheckGroup = this.f15229c;
                    if (visualCheckGroup == null) {
                        l.n("watermarkIconContainer");
                        throw null;
                    }
                    VisualCheckBox visualCheckBox2 = (VisualCheckBox) visualCheckGroup.findViewById(R.id.wm_icon_off);
                    visualCheckBox2.setChecked(true);
                    this.f15230f = visualCheckBox2;
                }
            } else {
                VisualCheckGroup visualCheckGroup2 = this.f15229c;
                if (visualCheckGroup2 == null) {
                    l.n("watermarkIconContainer");
                    throw null;
                }
                VisualCheckBox visualCheckBox3 = (VisualCheckBox) visualCheckGroup2.findViewById(R.id.wm_icon_default);
                visualCheckBox3.setChecked(true);
                this.f15230f = visualCheckBox3;
            }
        }
        b bVarA6 = c3012e.a();
        File file = new File(String.valueOf(bVarA6 != null ? bVarA6.f18246a : null), "userData/resource/icon");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new L2.b());
            if (fileArrListFiles != null) {
                Iterator it = k.Q(new f(), fileArrListFiles).iterator();
                while (it.hasNext()) {
                    Uri uriFromFile = Uri.fromFile((File) it.next());
                    l.e(uriFromFile, "fromFile(...)");
                    VisualCheckBox visualCheckBoxH = h(uriFromFile);
                    VisualCheckGroup visualCheckGroup3 = this.f15229c;
                    if (visualCheckGroup3 == null) {
                        l.n("watermarkIconContainer");
                        throw null;
                    }
                    int childCount = visualCheckGroup3.getChildCount() - 1;
                    VisualCheckGroup visualCheckGroup4 = this.f15229c;
                    if (visualCheckGroup4 == null) {
                        l.n("watermarkIconContainer");
                        throw null;
                    }
                    visualCheckGroup4.addView(visualCheckBoxH, childCount);
                    Object tag = visualCheckBoxH.getTag();
                    String str = tag instanceof String ? (String) tag : null;
                    if (str != null) {
                        strSubstring = str.substring(p.a0(str, '/', 0, 6) + 1);
                        l.e(strSubstring, "substring(...)");
                    } else {
                        strSubstring = null;
                    }
                    b bVarA7 = C3012E.f26691a.a();
                    String strA2 = (bVarA7 == null || (i10 = bVarA7.f18248f) == null) ? null : i10.a();
                    Log.d("WmIconPreference", N.g("fileName :", strSubstring, "  saveCustomIconPath: ", strA2), new Object[0]);
                    if (l.a("userData/current/icon/" + strSubstring, strA2)) {
                        visualCheckBoxH.setChecked(true);
                        ((ImageView) visualCheckBoxH.findViewById(R.id.watermark_icon_item_delete_icon)).setVisibility(0);
                        this.f15230f = visualCheckBoxH;
                    }
                }
            }
            VisualCheckBox visualCheckBox4 = this.f15230f;
            if (visualCheckBox4 != null) {
                VisualCheckGroup visualCheckGroup5 = this.f15229c;
                if (visualCheckGroup5 == null) {
                    l.n("watermarkIconContainer");
                    throw null;
                }
                visualCheckGroup5.getViewTreeObserver().addOnGlobalLayoutListener(new g(this, visualCheckBox4));
            }
        }
        VisualCheckBox visualCheckBox5 = this.e;
        if (visualCheckBox5 == null) {
            l.n("mwReferenceIconAdd");
            throw null;
        }
        visualCheckBox5.setOnClickListener(new a(this, 0));
        VisualCheckGroup visualCheckGroup6 = this.f15229c;
        if (visualCheckGroup6 != null) {
            visualCheckGroup6.setOnCheckedChangeListener(new C0559f2(this, 1));
        } else {
            l.n("watermarkIconContainer");
            throw null;
        }
    }

    @Override // androidx.preference.Preference
    public final void onDetached() {
        super.onDetached();
        this.f15233i = null;
    }
}

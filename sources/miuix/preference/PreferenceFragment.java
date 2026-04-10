package miuix.preference;

import A.Z;
import Ch.j;
import Gh.b;
import Ri.f;
import Zh.h;
import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.graphics.Insets;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.MultiSelectListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.result.ActivityResultCaller;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import ii.C2781b;
import java.util.ArrayList;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.w;
import miuix.appcompat.internal.app.widget.ActionBarImpl;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout;
import miuix.preference.flexible.DropdownPreferenceTemplate;
import miuix.preference.flexible.MiuixPreferenceTemplate;
import miuix.preference.flexible.RadioButtonPreferenceTemplate;
import miuix.preference.flexible.TextPreferenceTemplate;
import miuix.recyclerview.card.CardDefaultItemAnimator;
import miuix.recyclerview.card.base.BaseDecoration;
import miuix.springback.view.SpringBackLayout;
import oh.C3113a;
import vi.k;
import vi.n;
import vi.o;
import vi.p;
import vi.q;
import vi.r;
import vi.s;
import vi.u;
import vi.x;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PreferenceFragment extends PreferenceFragmentCompat implements w {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f26294t = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26295a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Rect f26296c;
    public ViewGroup d;
    public k e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f26297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26298g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public Gh.b f26302k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f26304m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f26305n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f26306o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Rect f26307p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Insets f26308q;
    public boolean b = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26299h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f26300i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f26301j = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f26303l = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f26309r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f26310s = true;

    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            PreferenceFragment preferenceFragment = PreferenceFragment.this;
            Context context = preferenceFragment.getContext();
            if (context != null) {
                int i18 = i17 - i15;
                int i19 = i12 - i10;
                int i20 = i13 - i11;
                if (i19 == i16 - i14 && i20 == i18) {
                    return;
                }
                c cVar = preferenceFragment.f26297f;
                if (cVar != null) {
                    cVar.f26316i = i20;
                }
                Gh.b bVar = preferenceFragment.f26302k;
                if (bVar == null || !preferenceFragment.Db(context, bVar, i19, i20)) {
                    return;
                }
                int i21 = preferenceFragment.f26303l;
                RecyclerView listView = preferenceFragment.getListView();
                if (listView != null) {
                    k kVar = preferenceFragment.e;
                    if (kVar != null) {
                        kVar.P5(i21);
                    }
                    listView.post(new Z(listView, 25));
                }
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f26312a;
        public final /* synthetic */ BasePreferenceFragment b;

        public b(BasePreferenceFragment basePreferenceFragment, String str) {
            this.b = basePreferenceFragment;
            this.f26312a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int preferenceAdapterPosition;
            BasePreferenceFragment basePreferenceFragment = this.b;
            k kVar = basePreferenceFragment.e;
            if (kVar != null) {
                RecyclerView listView = basePreferenceFragment.getListView();
                if (kVar.f29643i == -1 && listView != null) {
                    String str = this.f26312a;
                    if (!TextUtils.isEmpty(str) && (preferenceAdapterPosition = kVar.getPreferenceAdapterPosition(str)) >= 0) {
                        if (kVar.f29646l == null) {
                            kVar.f29646l = new n(kVar);
                        }
                        if (kVar.f29647m == null) {
                            kVar.f29647m = new o(kVar);
                        }
                        listView.setOnTouchListener(kVar.f29646l);
                        listView.addOnItemTouchListener(kVar.f29647m);
                        View childAt = listView.getLayoutManager().getChildAt(preferenceAdapterPosition);
                        if (childAt != null) {
                            Rect rect = new Rect();
                            childAt.getGlobalVisibleRect(rect);
                            if (rect.height() >= childAt.getHeight()) {
                                kVar.f29643i = preferenceAdapterPosition;
                                RecyclerView recyclerView = kVar.e;
                                if (recyclerView != null) {
                                    kVar.f29640f = recyclerView.getItemAnimator();
                                    kVar.e.setItemAnimator(null);
                                }
                                kVar.notifyItemChanged(kVar.f29643i);
                                return;
                            }
                        }
                        listView.smoothScrollToPosition(preferenceAdapterPosition);
                        listView.addOnScrollListener(new p(kVar, preferenceAdapterPosition));
                    }
                }
            }
        }
    }

    public class c extends BaseDecoration {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f26313f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public d f26314g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ArrayList<d> f26315h = new ArrayList<>();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f26316i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Drawable f26317j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f26318k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f26319l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f26320m;

        public c(Context context) {
            this.f26423a.setAntiAlias(true);
            h();
            e(context);
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            paint.setColor(Zh.d.e(context, s.checkablePreferenceItemColorFilterNormal));
            paint.setAntiAlias(true);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r12v8, resolved type: androidx.preference.Preference */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:100:0x01f6  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x01bc  */
        @Override // miuix.recyclerview.card.base.BaseDecoration
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, RecyclerView.Adapter adapter) {
            int i10;
            int width;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            int i18;
            int i19;
            View view;
            int i20;
            int i21;
            PreferenceFragment preferenceFragment = PreferenceFragment.this;
            if (preferenceFragment.f26299h) {
                return;
            }
            if (-1 == preferenceFragment.f26295a) {
                return;
            }
            ArrayList<d> arrayList = this.f26315h;
            arrayList.clear();
            int childCount = recyclerView.getChildCount();
            if (ViewUtils.isLayoutRtl(recyclerView)) {
                i10 = this.e + preferenceFragment.f26303l;
                width = recyclerView.getWidth() - this.d;
                i11 = preferenceFragment.f26303l;
            } else {
                i10 = this.d + preferenceFragment.f26303l;
                width = recyclerView.getWidth() - this.e;
                i11 = preferenceFragment.f26303l;
            }
            int i22 = i10;
            int i23 = width - i11;
            int i24 = 0;
            int i25 = 0;
            while (i25 < childCount) {
                View childAt = recyclerView.getChildAt(i25);
                int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
                Preference item = preferenceFragment.e.getItem(childAdapterPosition);
                if (item == 0) {
                    i17 = i24;
                    i13 = i25;
                    i21 = i23;
                    i14 = i22;
                    i16 = childCount;
                    i24 = i17;
                    i15 = i21;
                } else {
                    int iB = preferenceFragment.e.f29638a[childAdapterPosition].b;
                    if (i24 >= arrayList.size()) {
                        d dVar = new d();
                        dVar.f26322a = new RectF();
                        dVar.b = 0;
                        dVar.f26323c = false;
                        dVar.d = false;
                        this.f26314g = dVar;
                        arrayList.add(dVar);
                    } else if (this.f26314g == null) {
                        this.f26314g = arrayList.get(i24);
                    }
                    boolean z4 = item instanceof RadioButtonPreference;
                    if (z4 || (item.getParent() instanceof RadioSetPreferenceCategory)) {
                        int i26 = i24;
                        i13 = i25;
                        i14 = i22;
                        int i27 = i23;
                        if (item.getParent() instanceof RadioSetPreferenceCategory) {
                        }
                        if (iB == 1 || iB == 2) {
                            d dVar2 = this.f26314g;
                            dVar2.b |= 1;
                            dVar2.f26323c = true;
                            if (item.getParent() != null) {
                                i15 = i27;
                                i16 = childCount;
                                c(recyclerView, item, childAt, childAdapterPosition, i13);
                            } else {
                                i15 = i27;
                                i16 = childCount;
                            }
                            if (iB == 4 || iB == 3) {
                                d dVar3 = this.f26314g;
                                dVar3.f26323c = true;
                                dVar3.b |= 2;
                                if (dVar3.f26322a.bottom < childAt.getY() + childAt.getHeight()) {
                                    this.f26314g.f26322a.bottom = childAt.getY() + childAt.getHeight();
                                }
                            }
                            if (this.f26314g != null) {
                                if (item.getParent() instanceof RadioSetPreferenceCategory) {
                                    this.f26314g.d = false;
                                    RadioSetPreferenceCategory radioSetPreferenceCategory = (RadioSetPreferenceCategory) item.getParent();
                                    int preferenceCount = radioSetPreferenceCategory.getPreferenceCount();
                                    int i28 = 0;
                                    while (true) {
                                        if (i28 >= preferenceCount) {
                                            break;
                                        }
                                        Preference preference = radioSetPreferenceCategory.getPreference(i28);
                                        if ((preference instanceof RadioButtonPreference) && ((RadioButtonPreference) preference).isChecked()) {
                                            this.f26314g.d = true;
                                            break;
                                        }
                                        i28++;
                                    }
                                } else if (z4) {
                                    this.f26314g.d = ((RadioButtonPreference) item).isChecked();
                                }
                            }
                            if (iB == 1 || iB == 4) {
                                b(recyclerView, item, childAt, i13, i16);
                                d dVar4 = this.f26314g;
                                int i29 = i13 + 1;
                                if (i29 < i16) {
                                    boolean z7 = preferenceFragment.e.getItem(recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i29))) instanceof RadioSetPreferenceCategory;
                                }
                                dVar4.getClass();
                                this.f26314g.b |= 4;
                                this.f26314g = null;
                                i24 = i26 + 1;
                            } else {
                                i24 = i26;
                            }
                        }
                    } else {
                        if ((preferenceFragment.f26305n && !(item instanceof PreferenceGroup)) ? item instanceof q ? ((q) item).f() : true : false) {
                            if ((item.getParent() instanceof PreferenceScreen) && j.e(item)) {
                                iB = ((r) item).b();
                            } else if (item.getParent() instanceof PreferenceScreen) {
                                iB = 1;
                            }
                            if (iB == 1) {
                                i17 = i24;
                                i13 = i25;
                                int i30 = i23;
                                i14 = i22;
                                this.f26314g.b |= 1;
                                i18 = i30;
                                i16 = childCount;
                                c(recyclerView, item, childAt, childAdapterPosition, i13);
                                if (iB == 1) {
                                    this.f26314g.b |= 4;
                                }
                                b(recyclerView, item, childAt, i13, i16);
                                this.f26314g = null;
                                i24 = i17 + 1;
                                i15 = i18;
                            } else {
                                if (iB == 2) {
                                    int i31 = i25 + 1;
                                    if (i31 < childCount) {
                                        int childAdapterPosition2 = recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i31));
                                        k kVar = preferenceFragment.e;
                                        Preference item2 = kVar != null ? kVar.getItem(childAdapterPosition2) : null;
                                        if (!(item2 instanceof PreferenceGroup)) {
                                            i19 = 2;
                                        }
                                        i17 = i24;
                                        i13 = i25;
                                        int i302 = i23;
                                        i14 = i22;
                                        this.f26314g.b |= 1;
                                        i18 = i302;
                                        i16 = childCount;
                                        c(recyclerView, item, childAt, childAdapterPosition, i13);
                                        if (iB == 1) {
                                        }
                                        b(recyclerView, item, childAt, i13, i16);
                                        this.f26314g = null;
                                        i24 = i17 + 1;
                                        i15 = i18;
                                    }
                                } else {
                                    i19 = 2;
                                }
                                if (iB == i19) {
                                    this.f26314g.b |= 1;
                                    view = childAt;
                                    i17 = i24;
                                    i13 = i25;
                                    i20 = i23;
                                    i14 = i22;
                                    i16 = childCount;
                                    c(recyclerView, item, view, childAdapterPosition, i13);
                                } else {
                                    view = childAt;
                                    i17 = i24;
                                    i13 = i25;
                                    i20 = i23;
                                    i14 = i22;
                                    i16 = childCount;
                                }
                                if (iB == 4 || iB == 3) {
                                    d dVar5 = this.f26314g;
                                    dVar5.b |= 2;
                                    if (dVar5.f26322a.bottom < view.getY() + view.getHeight()) {
                                        this.f26314g.f26322a.bottom = view.getY() + view.getHeight();
                                    }
                                }
                                d dVar6 = this.f26314g;
                                if (dVar6 == null || iB != 4) {
                                    i21 = i20;
                                } else {
                                    dVar6.b |= 4;
                                    b(recyclerView, item, view, i13, i16);
                                    RectF rectF = this.f26314g.f26322a;
                                    if (rectF.bottom <= rectF.top) {
                                        rectF.top = view.getY();
                                    }
                                    this.f26314g = null;
                                    i18 = i20;
                                    i24 = i17 + 1;
                                    i15 = i18;
                                }
                            }
                        }
                        i24 = i17;
                        i15 = i21;
                    }
                }
                i25 = i13 + 1;
                i22 = i14;
                childCount = i16;
                i23 = i15;
            }
            int i32 = i23;
            int i33 = i22;
            int i34 = 0;
            while (i34 < arrayList.size()) {
                d dVar7 = arrayList.get(i34);
                RectF rectF2 = dVar7.f26322a;
                float f10 = rectF2.top;
                float f11 = rectF2.bottom;
                RectF rectF3 = new RectF();
                int i35 = i32;
                rectF3.set(i33, f10, i35, f11);
                if (f11 - f10 <= 0.0f) {
                    i12 = i33;
                } else {
                    int i36 = dVar7.b;
                    boolean z10 = (i36 & 1) != 0;
                    boolean z11 = (i36 & 4) != 0;
                    float f12 = z10 ? this.f26424c : 0.0f;
                    float f13 = z11 ? this.f26424c : 0.0f;
                    float[] fArr = {f12, f12, f12, f12, f13, f13, f13, f13};
                    Path path = this.b;
                    path.reset();
                    path.addRoundRect(rectF3, fArr, Path.Direction.CW);
                    boolean z12 = dVar7.f26323c;
                    Paint paint = this.f26423a;
                    if (!z12 || preferenceFragment.f26305n) {
                        i12 = i33;
                        Drawable drawable = this.f26317j;
                        if (drawable != null) {
                            if (drawable instanceof ColorDrawable) {
                                paint.setColor(((ColorDrawable) drawable).getColor());
                                canvas.drawPath(path, paint);
                            } else {
                                int iSaveLayerAlpha = canvas.saveLayerAlpha(rectF3, 255);
                                canvas.clipPath(path);
                                drawable.mutate().setBounds(new Rect((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom));
                                drawable.mutate().draw(canvas);
                                canvas.restoreToCount(iSaveLayerAlpha);
                            }
                        }
                    } else {
                        paint.setColor(dVar7.d ? this.f26318k : this.f26319l);
                        i12 = i33;
                        canvas.drawPath(path, paint);
                    }
                }
                i34++;
                i33 = i12;
                i32 = i35;
            }
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return;
            }
            if (itemAnimator.isRunning()) {
                this.f26320m = true;
                return;
            }
            if (this.f26320m) {
                ArrayList arrayList2 = preferenceFragment.e.f29654t;
                if (!arrayList2.isEmpty()) {
                    arrayList2.clear();
                }
            }
            this.f26320m = false;
        }

        public final void b(@NonNull RecyclerView recyclerView, @NonNull Preference preference, View view, int i10, int i11) {
            if (preference.getParent() == null || view == null) {
                return;
            }
            float fD = d(recyclerView, view, i10, i11, true);
            PreferenceFragment preferenceFragment = PreferenceFragment.this;
            if (!preferenceFragment.e.f29654t.contains(preference.getParent())) {
                this.f26314g.f26322a.bottom = view.getY() + view.getHeight();
                return;
            }
            if (fD != -1.0f) {
                int i12 = i10 + 1;
                Preference item = null;
                if (i12 < i11) {
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i12));
                    k kVar = preferenceFragment.e;
                    if (kVar != null) {
                        item = kVar.getItem(childAdapterPosition);
                    }
                }
                if (item != null) {
                    this.f26314g.f26322a.bottom = fD - this.f26313f;
                    return;
                }
            }
            this.f26314g.f26322a.bottom = view.getY() + view.getHeight();
        }

        public final void c(@NonNull RecyclerView recyclerView, Preference preference, View view, int i10, int i11) {
            boolean z4;
            if (preference.getParent() == null) {
                this.f26314g.f26322a.top = view.getY();
                return;
            }
            PreferenceFragment preferenceFragment = PreferenceFragment.this;
            if (preferenceFragment.e.f29654t.contains(preference.getParent())) {
                int i12 = i10 - 1;
                Preference item = null;
                if (i12 >= 0) {
                    k kVar = preferenceFragment.e;
                    z4 = !((kVar != null ? kVar.getItem(i12) : null) instanceof PreferenceGroup);
                } else {
                    z4 = false;
                }
                float fD = d(recyclerView, view, i11, 0, false);
                int i13 = i11 - 1;
                if (i13 >= 0) {
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i13));
                    k kVar2 = preferenceFragment.e;
                    if (kVar2 != null) {
                        item = kVar2.getItem(childAdapterPosition);
                    }
                }
                if (item == null) {
                    this.f26314g.f26322a.top = view.getY();
                } else if (z4) {
                    if (fD == -1.0f) {
                        this.f26314g.f26322a.top = view.getY();
                    } else {
                        this.f26314g.f26322a.top = fD + this.f26313f;
                    }
                } else if (fD == -1.0f) {
                    this.f26314g.f26322a.top = view.getY();
                } else {
                    this.f26314g.f26322a.top = fD;
                }
            } else {
                this.f26314g.f26322a.top = view.getY();
            }
            if (this.f26314g.f26322a.bottom < view.getY() + view.getHeight()) {
                this.f26314g.f26322a.bottom = view.getY() + view.getHeight();
            }
        }

        public final int d(RecyclerView recyclerView, View view, int i10, int i11, boolean z4) {
            View childAt;
            if (z4) {
                if (view == null || view.getTop() >= this.f26316i) {
                    return -1;
                }
                do {
                    i10++;
                    if (i10 < i11) {
                        childAt = recyclerView.getChildAt(i10);
                    }
                } while (childAt == null);
                return (int) childAt.getY();
            }
            for (int i12 = i10 - 1; i12 >= i11; i12--) {
                View childAt2 = recyclerView.getChildAt(i12);
                if (childAt2 != null) {
                    return childAt2.getHeight() + ((int) childAt2.getY());
                }
            }
            return -1;
        }

        public final void e(Context context) {
            context.getResources().getDimensionPixelSize(u.miuix_preference_checkable_item_mask_padding_top);
            context.getResources().getDimensionPixelSize(u.miuix_preference_checkable_item_mask_padding_bottom);
            Zh.d.f(context, s.preferenceCheckableItemMaskPaddingStart);
            Zh.d.f(context, s.preferenceCheckableItemSetMaskPaddingEnd);
            this.f26424c = context.getResources().getDimensionPixelSize(u.miuix_theme_radius_common);
            this.d = Zh.d.f(context, s.preferenceCardGroupMarginStart);
            this.e = Zh.d.f(context, s.preferenceCardGroupMarginEnd);
            this.f26318k = Zh.d.e(context, s.checkablePreferenceItemColorFilterChecked);
            this.f26319l = Zh.d.e(context, s.checkablePreferenceItemColorFilterNormal);
            this.f26313f = context.getResources().getDimensionPixelSize(u.miuix_preference_card_group_margin_bottom);
            if (PreferenceFragment.this.f26305n) {
                f();
            }
        }

        public final void f() {
            Context context = PreferenceFragment.this.getContext();
            if (context != null) {
                Drawable drawableG = Zh.d.g(context, s.preferenceCardGroupBackground);
                this.f26317j = drawableG;
                if (drawableG instanceof ColorDrawable) {
                    this.f26423a.setColor(((ColorDrawable) drawableG).getColor());
                }
            }
        }

        public final void g(@NonNull Rect rect, Preference preference, int i10, @NonNull RecyclerView recyclerView) {
            boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(recyclerView);
            int i11 = zIsLayoutRtl ? this.e : this.d;
            int i12 = zIsLayoutRtl ? this.d : this.e;
            PreferenceFragment preferenceFragment = PreferenceFragment.this;
            int i13 = preferenceFragment.f26303l;
            rect.left = i11 + i13;
            rect.right = i12 + i13;
            int i14 = preferenceFragment.e.f29638a[i10].b;
            if ((preference.getParent() instanceof PreferenceScreen) && !j.e(preference)) {
                i14 = 1;
            }
            if (i14 == 1 || i14 == 4) {
                rect.bottom += this.f26313f;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: androidx.preference.Preference */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            int childAdapterPosition;
            Preference item;
            boolean z4;
            PreferenceFragment preferenceFragment = PreferenceFragment.this;
            if (preferenceFragment.f26299h) {
                return;
            }
            if ((-1 == preferenceFragment.f26295a) || (item = preferenceFragment.e.getItem((childAdapterPosition = recyclerView.getChildAdapterPosition(view)))) == 0) {
                return;
            }
            if ((item.getParent() instanceof RadioSetPreferenceCategory) || ((!((z4 = item instanceof PreferenceGroup)) && (item.getParent() instanceof RadioButtonPreferenceCategory)) || (item instanceof RadioButtonPreference))) {
                g(rect, item, childAdapterPosition, recyclerView);
                return;
            }
            if ((preferenceFragment.f26305n && !z4) ? item instanceof q ? ((q) item).f() : true : false) {
                g(rect, item, childAdapterPosition, recyclerView);
            }
            if (recyclerView.getAdapter() == null || recyclerView.getAdapter().getItemCount() != childAdapterPosition + 1) {
                return;
            }
            rect.bottom = 0;
        }

        public final void h() {
            PreferenceFragment preferenceFragment = PreferenceFragment.this;
            boolean z4 = preferenceFragment.getActivity() instanceof AppCompatActivity;
            Paint paint = this.f26423a;
            if (!z4 || ((AppCompatActivity) preferenceFragment.getActivity()).b.q()) {
                paint.setColor(Zh.d.e(preferenceFragment.getContext(), s.preferenceCheckableMaskColor));
            } else {
                paint.setColor(Zh.d.e(preferenceFragment.getContext(), s.preferenceNormalCheckableMaskColor));
            }
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RectF f26322a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f26323c;
        public boolean d;
    }

    static {
        miuix.flexible.template.c.a(DropdownPreferenceTemplate.class, "dropdownPreference");
        miuix.flexible.template.c.a(TextPreferenceTemplate.class, "textPreference");
        miuix.flexible.template.c.a(RadioButtonPreferenceTemplate.class, "radioButtonPreference");
        miuix.flexible.template.c.a(MiuixPreferenceTemplate.class, "preference");
    }

    public static ViewGroup.MarginLayoutParams hb(ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : layoutParams != null ? new ViewGroup.MarginLayoutParams(layoutParams) : new ViewGroup.MarginLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    }

    public final void Cb(Insets insets) {
        View view = getView();
        RecyclerView listView = getListView();
        if (view == null || listView == null) {
            return;
        }
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            ActionBarImpl actionBarImpl = (ActionBarImpl) actionBar;
            ActionBarOverlayLayout actionBarOverlayLayout = actionBarImpl.e;
            if ((actionBarOverlayLayout != null ? actionBarOverlayLayout.findViewById(R.id.content) : null) != null) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                ActionBarOverlayLayout actionBarOverlayLayout2 = actionBarImpl.e;
                (actionBarOverlayLayout2 != null ? actionBarOverlayLayout2.findViewById(R.id.content) : null).getGlobalVisibleRect(rect);
                view.getGlobalVisibleRect(rect2);
                listView.setPadding(listView.getPaddingLeft(), listView.getPaddingTop(), listView.getPaddingRight(), Math.max(0, insets.bottom - Math.max(0, rect.bottom - rect2.bottom)) + this.f26306o);
                return;
            }
        }
        listView.setPadding(listView.getPaddingLeft(), listView.getPaddingTop(), listView.getPaddingRight(), insets.bottom + this.f26306o);
    }

    @Override // miuix.appcompat.app.w
    public final void Ce(Menu menu) {
    }

    public final boolean Db(@NonNull Context context, @NonNull Gh.b bVar, int i10, int i11) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        Ih.n nVarA = Ih.a.a(context);
        Ih.a.k(context, nVarA, configuration, false);
        Point point = nVarA.f3835c;
        if (i10 == 0) {
            i10 = point.x;
        }
        int i12 = i10;
        if (i11 == 0) {
            i11 = point.y;
        }
        int i13 = i11;
        float f10 = resources.getDisplayMetrics().density;
        Point point2 = nVarA.d;
        int i14 = point2.x;
        int i15 = point2.y;
        FragmentActivity activity = getActivity();
        bVar.b(i14, i15, i12, i13, f10, activity instanceof AppCompatActivity ? ((AppCompatActivity) activity).b.q() : false);
        return F1(bVar.f3199a ? (int) ((bVar.a() * f10) + 0.5f) : 0);
    }

    @Override // Gh.a
    public final boolean F1(int i10) {
        if (this.f26303l == i10) {
            return false;
        }
        this.f26303l = i10;
        return true;
    }

    @Override // miuix.appcompat.app.w
    public final boolean K8() {
        return false;
    }

    public final void Ma(ViewGroup viewGroup, Insets insets) {
        int i10;
        int i11;
        if (viewGroup == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParamsHb = hb(viewGroup);
        Rect rect = this.f26307p;
        if (rect != null) {
            i10 = rect.left;
            i11 = rect.right;
        } else {
            i10 = 0;
            i11 = 0;
        }
        marginLayoutParamsHb.setMargins(i10 + insets.left, marginLayoutParamsHb.topMargin, i11 + insets.right, marginLayoutParamsHb.bottomMargin);
        viewGroup.setLayoutParams(marginLayoutParamsHb);
    }

    @Override // Gh.c
    public final boolean Oe() {
        return this.f26300i;
    }

    @Override // miuix.appcompat.app.w
    public final void Of(View view) {
    }

    @Override // Gh.a
    public final void P5(int i10) {
    }

    @Override // miuix.appcompat.app.v
    public final void Ph() {
    }

    @Override // miuix.appcompat.app.v
    public final Rect Vd() {
        if (this.b && this.f26296c == null) {
            ActivityResultCaller parentFragment = getParentFragment();
            if (parentFragment == null && (getActivity() instanceof AppCompatActivity)) {
                this.f26296c = ((AppCompatActivity) getActivity()).b.f24644n;
            } else if (parentFragment instanceof w) {
                this.f26296c = ((w) parentFragment).Vd();
            }
        }
        return this.f26296c;
    }

    @Override // miuix.appcompat.app.w
    public final View ae(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    @Override // miuix.appcompat.app.w
    public final ActionBar getActionBar() {
        ActivityResultCaller parentFragment = getParentFragment();
        FragmentActivity activity = getActivity();
        if (parentFragment == null && (activity instanceof AppCompatActivity)) {
            return ((AppCompatActivity) activity).b.getActionBar();
        }
        if (parentFragment instanceof w) {
            return ((w) parentFragment).getActionBar();
        }
        return null;
    }

    @Override // miuix.appcompat.app.v
    public final void m(Rect rect) {
        if (rect == null) {
            return;
        }
        Cb(Insets.of(rect));
        Ma(this.d, Insets.of(rect));
    }

    @Override // miuix.appcompat.app.w
    public final boolean n9() {
        return false;
    }

    @Override // miuix.appcompat.app.w
    public final void onActionModeFinished(ActionMode actionMode) {
    }

    @Override // miuix.appcompat.app.w
    public final void onActionModeStarted(ActionMode actionMode) {
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        PreferenceScreen preferenceScreen;
        c cVar;
        boolean zF1;
        super.onConfigurationChanged(configuration);
        if (getActivity() == null) {
            return;
        }
        Context context = getContext();
        if (context != null) {
            vb();
            int iA = C2781b.a();
            if (this.f26298g != iA) {
                this.f26298g = iA;
                int i10 = f.f8324a;
                Gh.b bVarA = b.a.a(iA);
                this.f26302k = bVarA;
                if (bVarA != null) {
                    bVarA.f3199a = this.f26300i;
                    if (this.f26301j) {
                        zF1 = Db(context, bVarA, -1, -1);
                    } else {
                        float f10 = getResources().getDisplayMetrics().density;
                        zF1 = F1(this.f26302k.f3199a ? (int) (r1.a() * f10) : 0);
                    }
                    if (zF1) {
                        int i11 = this.f26303l;
                        k kVar = this.e;
                        if (kVar != null) {
                            kVar.F1(i11);
                        }
                    }
                }
            }
        }
        int i12 = this.f26298g;
        if (!(i12 == 2 || i12 == 3 || i12 == 5) || !this.f26304m || (preferenceScreen = getPreferenceScreen()) == null || (cVar = this.f26297f) == null) {
            return;
        }
        cVar.e(preferenceScreen.getContext());
        this.f26297f.h();
        k kVar2 = this.e;
        if (kVar2 != null) {
            kVar2.e(preferenceScreen.getContext());
            k kVar3 = this.e;
            c cVar2 = this.f26297f;
            Paint paint = cVar2.f26423a;
            kVar3.f29655u = cVar2.f26424c;
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean z4 = true;
        this.f26304m = true;
        Context context = getContext();
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C3113a.m.Window);
            boolean z7 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_windowExtraPaddingHorizontalEnable, this.f26300i);
            this.f26300i = z7;
            Gh.b bVar = this.f26302k;
            if (bVar != null) {
                bVar.f3199a = z7;
            }
            this.f26301j = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_windowExtraPaddingHorizontalInitEnable, this.f26301j);
            typedArrayObtainStyledAttributes.recycle();
            int i10 = Zh.d.i(s.preferenceCardStyleEnable, context, 1);
            this.f26295a = i10;
            if (i10 != 2 && (Ec.a.j() <= 1 || this.f26295a != 1)) {
                z4 = false;
            }
            this.f26305n = z4;
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public final RecyclerView.Adapter onCreateAdapter(PreferenceScreen preferenceScreen) {
        k kVar = new k(preferenceScreen, this.f26305n, this.f26295a);
        this.e = kVar;
        kVar.F1(this.f26303l);
        this.f26299h = this.e.getItemCount() < 1;
        c cVar = this.f26297f;
        if (cVar != null) {
            this.e.f29655u = cVar.f26424c;
        }
        return this.e;
    }

    @Override // miuix.appcompat.app.w
    public final boolean onCreatePanelMenu(int i10, Menu menu) {
        return false;
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public final RecyclerView onCreateRecyclerView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Rect rect;
        ViewGroup viewGroup2;
        ActionBarOverlayLayout actionBarOverlayLayout;
        RecyclerView recyclerView = (RecyclerView) layoutInflater.inflate(x.miuix_preference_recyclerview, viewGroup, false);
        if (recyclerView instanceof miuix.recyclerview.widget.RecyclerView) {
            ((miuix.recyclerview.widget.RecyclerView) recyclerView).setSpringEnabled(false);
        }
        recyclerView.setLayoutManager(onCreateLayoutManager());
        Context context = recyclerView.getContext();
        int paddingTop = recyclerView.getPaddingTop();
        this.f26306o = recyclerView.getPaddingBottom();
        recyclerView.setPadding(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getPaddingRight(), this.f26306o);
        miuix.smooth.c.b(recyclerView, true);
        c cVar = new c(context);
        this.f26297f = cVar;
        cVar.f();
        recyclerView.addItemDecoration(this.f26297f);
        recyclerView.setItemAnimator(new CardDefaultItemAnimator());
        this.d = viewGroup;
        if (viewGroup == null) {
            rect = new Rect();
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParamsHb = hb(viewGroup);
            rect = new Rect(marginLayoutParamsHb.leftMargin, marginLayoutParamsHb.topMargin, marginLayoutParamsHb.rightMargin, marginLayoutParamsHb.bottomMargin);
        }
        this.f26307p = rect;
        this.d.addOnLayoutChangeListener(new a());
        if (viewGroup instanceof SpringBackLayout) {
            ((SpringBackLayout) viewGroup).setTarget(recyclerView);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (actionBarOverlayLayout = (ActionBarOverlayLayout) activity.findViewById(C3113a.h.action_bar_overlay_layout)) != null) {
            actionBarOverlayLayout.setRootSubDecor(false);
        }
        if (this.f26310s && !this.b && (viewGroup2 = this.d) != null) {
            h.a(viewGroup2, new vi.j(this));
        }
        return recyclerView;
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        w wVar;
        Context context;
        Fragment parentFragment = getParentFragment();
        while (true) {
            if (parentFragment == null) {
                wVar = null;
                break;
            }
            if (parentFragment instanceof w) {
                wVar = (w) parentFragment;
                if (wVar.n9()) {
                    break;
                }
            }
            parentFragment = parentFragment.getParentFragment();
        }
        Context contextW7 = wVar != null ? wVar.W7() : getActivity();
        if (contextW7 != null) {
            this.b = Zh.d.d(contextW7, s.windowActionBarOverlay, false);
        }
        vb();
        getActivity();
        int iA = C2781b.a();
        this.f26298g = iA;
        int i10 = f.f8324a;
        Gh.b bVarA = b.a.a(iA);
        this.f26302k = bVarA;
        if (bVarA != null) {
            bVarA.f3199a = this.f26300i;
            float f10 = getResources().getDisplayMetrics().density;
            if (this.f26302k.f3199a) {
                this.f26303l = (int) ((r2.a() * f10) + 0.5f);
            } else {
                this.f26303l = 0;
            }
        }
        if (this.f26301j && this.f26302k != null && (context = getContext()) != null) {
            Db(context, this.f26302k, viewGroup != null ? viewGroup.getMeasuredWidth() : 0, viewGroup != null ? viewGroup.getMeasuredHeight() : 0);
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ViewGroup viewGroup = this.d;
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.q(viewGroup);
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnDisplayPreferenceDialogListener
    public final void onDisplayPreferenceDialog(Preference preference) {
        DialogFragment multiSelectListPreferenceDialogFragmentCompat;
        boolean zOnPreferenceDisplayDialog = getCallbackFragment() instanceof PreferenceFragmentCompat.OnPreferenceDisplayDialogCallback ? ((PreferenceFragmentCompat.OnPreferenceDisplayDialogCallback) getCallbackFragment()).onPreferenceDisplayDialog(this, preference) : false;
        if (!zOnPreferenceDisplayDialog && (getActivity() instanceof PreferenceFragmentCompat.OnPreferenceDisplayDialogCallback)) {
            zOnPreferenceDisplayDialog = ((PreferenceFragmentCompat.OnPreferenceDisplayDialogCallback) getActivity()).onPreferenceDisplayDialog(this, preference);
        }
        if (!zOnPreferenceDisplayDialog && getFragmentManager().findFragmentByTag("androidx.preference.PreferenceFragment.DIALOG") == null) {
            if (preference instanceof EditTextPreference) {
                String key = preference.getKey();
                multiSelectListPreferenceDialogFragmentCompat = new EditTextPreferenceDialogFragmentCompat();
                Bundle bundle = new Bundle(1);
                bundle.putString("key", key);
                multiSelectListPreferenceDialogFragmentCompat.setArguments(bundle);
            } else if (preference instanceof ListPreference) {
                String key2 = preference.getKey();
                multiSelectListPreferenceDialogFragmentCompat = new ListPreferenceDialogFragmentCompat();
                Bundle bundle2 = new Bundle(1);
                bundle2.putString("key", key2);
                multiSelectListPreferenceDialogFragmentCompat.setArguments(bundle2);
            } else {
                if (!(preference instanceof MultiSelectListPreference)) {
                    throw new IllegalArgumentException("Cannot display dialog for an unknown Preference type: " + preference.getClass().getSimpleName() + ". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.");
                }
                String key3 = preference.getKey();
                multiSelectListPreferenceDialogFragmentCompat = new MultiSelectListPreferenceDialogFragmentCompat();
                Bundle bundle3 = new Bundle(1);
                bundle3.putString("key", key3);
                multiSelectListPreferenceDialogFragmentCompat.setArguments(bundle3);
            }
            multiSelectListPreferenceDialogFragmentCompat.setTargetFragment(this, 0);
            multiSelectListPreferenceDialogFragmentCompat.show(getFragmentManager(), "androidx.preference.PreferenceFragment.DIALOG");
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        k kVar = this.e;
        if (kVar != null) {
            kVar.h();
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.b) {
            ViewGroup viewGroup = this.d;
            ActionBar actionBar = getActionBar();
            if (actionBar != null) {
                actionBar.g(viewGroup);
            }
            getListView().setClipToPadding(false);
            Rect rectVd = Vd();
            if (rectVd == null || rectVd.isEmpty()) {
                return;
            }
            m(rectVd);
        }
    }

    public final void tb(String str) {
        getListView().post(new b((BasePreferenceFragment) this, str));
    }

    public final void vb() {
        FragmentActivity activity;
        Drawable drawableG;
        if (!this.f26305n || (activity = getActivity()) == null) {
            return;
        }
        Window window = activity.getWindow();
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) activity.findViewById(C3113a.h.action_bar_overlay_layout);
        Drawable drawableG2 = Zh.d.g(getContext(), s.preferenceCardPageBackground);
        FragmentActivity activity2 = getActivity();
        if (!(activity2 instanceof AppCompatActivity ? ((AppCompatActivity) activity2).b.q() : false) && (drawableG = Zh.d.g(getContext(), s.preferenceCardPageNoFloatingBackground)) != null) {
            drawableG2 = drawableG;
        }
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setBackground(drawableG2);
        } else {
            View viewFindViewById = window.getDecorView().findViewById(R.id.content);
            if (viewFindViewById == null || viewFindViewById.getParent() == null || !(viewFindViewById.getParent() instanceof View)) {
                window.setBackgroundDrawable(drawableG2);
            } else {
                ((View) viewFindViewById.getParent()).setBackground(drawableG2);
            }
        }
        if (Ih.a.g(getContext())) {
            return;
        }
        int i10 = window.getAttributes().flags;
        boolean z4 = (Integer.MIN_VALUE & i10) != 0;
        boolean z7 = (i10 & 134217728) != 0;
        if (z4 && !z7 && (drawableG2 instanceof ColorDrawable)) {
            window.setNavigationBarColor(((ColorDrawable) drawableG2).getColor());
        }
    }
}

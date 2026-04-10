package miuix.preference;

import Ih.k;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.OriginalViewPager2;
import ei.f;
import miuix.viewpager2.widget.ViewPager2;
import vi.C3560A;
import vi.ViewOnLayoutChangeListenerC3563c;
import vi.w;
import vi.x;
import vi.z;

/* JADX INFO: loaded from: classes6.dex */
public class GalleryPreference extends BasePreference {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f26255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LayoutInflater f26256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f26257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f26258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence[] f26259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence[] f26260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @LayoutRes
    public final int f26261l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int[] f26262m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinearLayout f26263n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f26264o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f26265p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ViewPager2 f26266q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ei.f f26267r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f26268s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c f26269t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f26270u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public a f26271w;

    public class a extends OriginalViewPager2.OnPageChangeCallback {
        public a() {
        }

        @Override // androidx.viewpager2.widget.OriginalViewPager2.OnPageChangeCallback
        public final void onPageSelected(int i10) {
            super.onPageSelected(i10);
            GalleryPreference galleryPreference = GalleryPreference.this;
            CharSequence[] charSequenceArr = galleryPreference.f26259j;
            if (charSequenceArr != null && i10 >= 0 && i10 < charSequenceArr.length) {
                galleryPreference.f26270u = (String) charSequenceArr[i10];
            }
            CharSequence[] charSequenceArr2 = galleryPreference.f26260k;
            if (charSequenceArr2 != null && i10 >= 0 && i10 < charSequenceArr2.length) {
                galleryPreference.f26270u += ((Object) (" " + ((Object) galleryPreference.f26260k[i10])));
            }
            if (galleryPreference.f26263n.isAccessibilityFocused()) {
                galleryPreference.f26263n.announceForAccessibility(galleryPreference.f26270u);
            }
        }
    }

    public class b implements f.b {
        public b() {
        }
    }

    public class c extends OriginalViewPager2.OnPageChangeCallback {
        public c() {
        }

        @Override // androidx.viewpager2.widget.OriginalViewPager2.OnPageChangeCallback
        public final void onPageScrolled(int i10, float f10, int i11) {
            super.onPageScrolled(i10, f10, i11);
            GalleryPreference galleryPreference = GalleryPreference.this;
            galleryPreference.f26267r.setCurrentPosition(i10);
            galleryPreference.f26267r.setCurrentPositionOffset(f10);
        }
    }

    public class d extends AccessibilityDelegateCompat {
        public d() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            GalleryPreference galleryPreference = GalleryPreference.this;
            ei.f fVar = galleryPreference.f26267r;
            if (fVar != null && fVar.getVisibility() == 0) {
                accessibilityNodeInfoCompat.setClassName(SeekBar.class.getName());
                accessibilityNodeInfoCompat.setRoleDescription("\u200b");
            }
            accessibilityNodeInfoCompat.setContentDescription(galleryPreference.f26270u);
            accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(4096, null));
            accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(8192, null));
            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final boolean performAccessibilityAction(@NonNull View view, int i10, Bundle bundle) {
            int itemCount;
            if (super.performAccessibilityAction(view, i10, bundle)) {
                return true;
            }
            GalleryPreference galleryPreference = GalleryPreference.this;
            if (i10 == 4096) {
                ViewPager2 viewPager2 = galleryPreference.f26266q;
                if (viewPager2 != null && viewPager2.getCurrentItem() > 0) {
                    ViewPager2 viewPager22 = galleryPreference.f26266q;
                    viewPager22.setCurrentItem(viewPager22.getCurrentItem() - 1, true);
                }
                return true;
            }
            if (i10 != 8192) {
                return false;
            }
            ViewPager2 viewPager23 = galleryPreference.f26266q;
            if (viewPager23 != null && viewPager23.getAdapter() != null && (itemCount = galleryPreference.f26266q.getAdapter().getItemCount()) > 0 && galleryPreference.f26266q.getCurrentItem() < itemCount - 1) {
                ViewPager2 viewPager24 = galleryPreference.f26266q;
                viewPager24.setCurrentItem(viewPager24.getCurrentItem() + 1, true);
            }
            return true;
        }
    }

    public class e extends RecyclerView.Adapter<f> {
        public e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return GalleryPreference.this.f26262m.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
            f fVar = (f) viewHolder;
            ViewGroup viewGroup = (ViewGroup) fVar.itemView;
            if (viewGroup.getChildCount() == 3) {
                viewGroup.removeViewAt(0);
            }
            GalleryPreference galleryPreference = GalleryPreference.this;
            View viewInflate = galleryPreference.f26256g.inflate(galleryPreference.f26262m[i10], (ViewGroup) fVar.itemView, false);
            viewGroup.addView(viewInflate, 0);
            CharSequence[] charSequenceArr = galleryPreference.f26259j;
            TextView textView = fVar.f26277a;
            if (charSequenceArr == null || i10 >= charSequenceArr.length) {
                textView.setVisibility(8);
            } else {
                CharSequence charSequence = charSequenceArr[i10];
                textView.setVisibility(0);
                textView.setText(charSequence);
            }
            CharSequence[] charSequenceArr2 = galleryPreference.f26260k;
            TextView textView2 = fVar.b;
            if (charSequenceArr2 == null || i10 >= charSequenceArr2.length) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(charSequenceArr2[i10]);
            }
            if (galleryPreference.d && textView.getVisibility() == 0) {
                galleryPreference.f26263n.setImportantForAccessibility(1);
                textView.setImportantForAccessibility(2);
                textView2.setImportantForAccessibility(2);
                if (viewInflate != null) {
                    viewInflate.setImportantForAccessibility(2);
                }
                ei.f fVar2 = galleryPreference.f26267r;
                if (fVar2 != null) {
                    fVar2.setImportantForAccessibility(2);
                }
                ViewCompat.setAccessibilityDelegate(galleryPreference.f26263n, new miuix.preference.a(this));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            GalleryPreference galleryPreference = GalleryPreference.this;
            View viewInflate = galleryPreference.f26256g.inflate(x.miuix_gallery_preference_viewpager_layout, viewGroup, false);
            f fVar = new f(viewInflate);
            TextView textView = (TextView) viewInflate.findViewById(w.miuix_gallery_preference_internal_title);
            fVar.f26277a = textView;
            TextView textView2 = (TextView) viewInflate.findViewById(w.miuix_gallery_preference_internal_summary);
            fVar.b = textView2;
            if (textView2 != null) {
                textView2.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC3563c(textView2));
            }
            if (galleryPreference.f26259j == null && galleryPreference.f26260k == null) {
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
            return fVar;
        }
    }

    public class f extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f26277a;
        public TextView b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GalleryPreference(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int[] iArr;
        int i10 = z.Miuix_Preference_GalleryPreference;
        super(context, attributeSet, 0, i10);
        this.f26255f = context;
        this.f26256g = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3560A.GalleryPreference, 0, i10);
        this.f26261l = typedArrayObtainStyledAttributes.getResourceId(C3560A.GalleryPreference_galleryLayout, 0);
        this.f26268s = typedArrayObtainStyledAttributes.getBoolean(C3560A.BasePreference_cardEnable, false);
        this.f26257h = getTitle();
        this.f26258i = getSummary();
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C3560A.GalleryPreference_galleryLayoutArray, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C3560A.GalleryPreference_galleryTitleArray, 0);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(C3560A.GalleryPreference_gallerySummaryArray, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId == 0) {
            iArr = null;
        } else {
            TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(resourceId);
            int length = typedArrayObtainTypedArray.length();
            iArr = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                iArr[i11] = typedArrayObtainTypedArray.getResourceId(i11, 0);
            }
            typedArrayObtainTypedArray.recycle();
        }
        this.f26262m = iArr;
        this.f26259j = resourceId2 == 0 ? null : this.f26255f.getResources().getStringArray(resourceId2);
        this.f26260k = resourceId3 != 0 ? this.f26255f.getResources().getStringArray(resourceId3) : null;
    }

    @Override // miuix.preference.BasePreference, vi.InterfaceC3562b
    public final boolean a() {
        return false;
    }

    @Override // miuix.preference.BasePreference, vi.q
    public final boolean f() {
        return this.f26268s;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f7  */
    @Override // miuix.preference.BasePreference, androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(@NonNull PreferenceViewHolder preferenceViewHolder) {
        View viewInflate;
        ei.f fVar;
        ViewGroup.LayoutParams layoutParams;
        if (this.f26263n == null) {
            this.f26263n = (LinearLayout) preferenceViewHolder.findViewById(w.miuix_gallery_preference_layout_root);
            this.f26264o = (TextView) preferenceViewHolder.findViewById(w.miuix_gallery_preference_external_title);
            TextView textView = (TextView) preferenceViewHolder.findViewById(w.miuix_gallery_preference_external_summary);
            this.f26265p = textView;
            if (textView != null) {
                textView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC3563c(textView));
            }
            int[] iArr = this.f26262m;
            Context context = this.f26255f;
            if (iArr == null) {
                int i10 = this.f26261l;
                if (i10 != 0) {
                    viewInflate = this.f26256g.inflate(i10, (ViewGroup) this.f26263n, false);
                    this.f26263n.addView(viewInflate, 0);
                }
                if (TextUtils.isEmpty(this.f26257h)) {
                    this.f26264o.setText(this.f26257h);
                } else {
                    this.f26264o.setVisibility(8);
                }
                if (TextUtils.isEmpty(this.f26258i)) {
                    this.f26265p.setText(this.f26258i);
                } else {
                    this.f26265p.setVisibility(8);
                }
                if (this.f26260k == null && TextUtils.isEmpty(this.f26257h) && TextUtils.isEmpty(this.f26258i) && (fVar = this.f26267r) != null) {
                    int iC = k.c(context, 4);
                    layoutParams = fVar.getLayoutParams();
                    if (layoutParams instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) layoutParams).setMargins(0, iC, 0, 0);
                        fVar.setLayoutParams(layoutParams);
                    }
                }
                if (this.d || this.f26264o.getVisibility() != 0) {
                }
                this.f26263n.setImportantForAccessibility(1);
                this.f26264o.setImportantForAccessibility(2);
                this.f26265p.setImportantForAccessibility(2);
                TextView textView2 = this.f26264o;
                TextView textView3 = this.f26265p;
                StringBuilder sb2 = new StringBuilder();
                if (textView2 != null) {
                    CharSequence text = textView2.getText();
                    if (!TextUtils.isEmpty(text)) {
                        sb2.append(text);
                    }
                }
                if (textView3 != null) {
                    CharSequence text2 = textView3.getText();
                    if (!TextUtils.isEmpty(text2)) {
                        if (sb2.length() > 0) {
                            sb2.append(" ");
                        }
                        sb2.append(text2);
                    }
                }
                this.f26270u = sb2.toString();
                if (viewInflate != null) {
                    viewInflate.setImportantForAccessibility(2);
                }
                ei.f fVar2 = this.f26267r;
                if (fVar2 != null) {
                    fVar2.setImportantForAccessibility(2);
                }
                ViewCompat.setAccessibilityDelegate(this.f26263n, new d());
                return;
            }
            ViewPager2 viewPager2 = new ViewPager2(context);
            viewPager2.setAdapter(new e());
            viewPager2.setOrientation(0);
            this.f26266q = viewPager2;
            if (this.d) {
                a aVar = new a();
                this.f26271w = aVar;
                this.f26266q.registerOnPageChangeCallback(aVar);
            }
            this.f26263n.addView(this.f26266q, 0);
            ei.f fVar3 = new ei.f(context);
            this.f26267r = fVar3;
            fVar3.setIndicatorCount(this.f26266q.getAdapter().getItemCount());
            this.f26267r.setOnPageChangeListener(new b());
            if (this.f26269t == null) {
                c cVar = new c();
                this.f26269t = cVar;
                this.f26266q.registerOnPageChangeCallback(cVar);
            }
            this.f26263n.addView(this.f26267r);
            viewInflate = null;
            if (TextUtils.isEmpty(this.f26257h)) {
            }
            if (TextUtils.isEmpty(this.f26258i)) {
            }
            if (this.f26260k == null) {
                int iC2 = k.c(context, 4);
                layoutParams = fVar.getLayoutParams();
                if (layoutParams instanceof LinearLayout.LayoutParams) {
                }
            }
            if (this.d) {
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void onDetached() {
        c cVar;
        a aVar;
        super.onDetached();
        ViewPager2 viewPager2 = this.f26266q;
        if (viewPager2 != null && (aVar = this.f26271w) != null) {
            viewPager2.unregisterOnPageChangeCallback(aVar);
            this.f26271w = null;
        }
        ViewPager2 viewPager22 = this.f26266q;
        if (viewPager22 == null || (cVar = this.f26269t) == null) {
            return;
        }
        viewPager22.unregisterOnPageChangeCallback(cVar);
        this.f26269t = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.preference.Preference
    public final void setSummary(int i10) {
        setSummary(this.f26255f.getString(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.preference.Preference
    public final void setTitle(int i10) {
        setTitle(this.f26255f.getString(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.preference.Preference
    public final void setSummary(@Nullable CharSequence charSequence) {
        this.f26258i = charSequence;
        if (this.f26265p == null) {
            this.f26265p = new TextView(this.f26255f);
        }
        this.f26265p.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        this.f26265p.setText(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.preference.Preference
    public final void setTitle(@Nullable CharSequence charSequence) {
        this.f26257h = charSequence;
        if (this.f26264o == null) {
            this.f26264o = new TextView(this.f26255f);
        }
        this.f26264o.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        this.f26264o.setText(charSequence);
    }
}

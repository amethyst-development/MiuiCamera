package miuix.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.preference.PreferenceViewHolder;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import miuix.animation.Folme;
import miuix.animation.IStateStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.base.AnimSpecialConfig;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.ViewProperty;
import miuix.stretchablewidget.WidgetContainer;
import vi.C3560A;
import vi.s;
import vi.v;
import vi.w;
import vi.y;

/* JADX INFO: loaded from: classes6.dex */
public class StretchableWidgetPreference extends BasePreference {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f26368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RelativeLayout f26369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WidgetContainer f26370h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f26371i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f26372j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f26373k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f26374l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f26375m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f26376n;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            StretchableWidgetPreference stretchableWidgetPreference = StretchableWidgetPreference.this;
            boolean z4 = stretchableWidgetPreference.f26374l;
            stretchableWidgetPreference.f26374l = !z4;
            if (z4) {
                Folme.useValue(stretchableWidgetPreference.f26370h).to(TtmlNode.END, new AnimConfig().setFromSpeed(0.0f).setSpecial(ViewProperty.ALPHA, (AnimSpecialConfig) new AnimSpecialConfig().setEase(-2, 1.0f, 0.2f)));
                stretchableWidgetPreference.f26368f.setBackgroundResource(Oi.a.miuix_stretchable_widget_state_collapse);
                stretchableWidgetPreference.f26372j.setVisibility(8);
                stretchableWidgetPreference.f26373k.setVisibility(8);
            } else {
                Folme.useValue(stretchableWidgetPreference.f26370h).to(TtmlNode.START, new AnimConfig().setFromSpeed(0.0f).setSpecial(ViewProperty.ALPHA, (AnimSpecialConfig) new AnimSpecialConfig().setEase(-2, 1.0f, 0.2f)));
                stretchableWidgetPreference.f26368f.setBackgroundResource(Oi.a.miuix_stretchable_widget_state_expand);
                stretchableWidgetPreference.f26372j.setVisibility(0);
                stretchableWidgetPreference.f26373k.setVisibility(0);
            }
            if (stretchableWidgetPreference.d) {
                view.announceForAccessibility(stretchableWidgetPreference.f26374l ? stretchableWidgetPreference.getContext().getString(y.miuix_appcompat_accessibility_expand_state) : stretchableWidgetPreference.getContext().getString(y.miuix_appcompat_accessibility_collapse_state));
            }
        }
    }

    public class b extends AccessibilityDelegateCompat {
        public b() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            StretchableWidgetPreference stretchableWidgetPreference = StretchableWidgetPreference.this;
            accessibilityNodeInfoCompat.setStateDescription(stretchableWidgetPreference.f26374l ? stretchableWidgetPreference.getContext().getString(y.miuix_appcompat_accessibility_expand_state) : stretchableWidgetPreference.getContext().getString(y.miuix_appcompat_accessibility_collapse_state));
            accessibilityNodeInfoCompat.setCheckable(true);
            accessibilityNodeInfoCompat.setChecked(stretchableWidgetPreference.f26374l);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StretchableWidgetPreference(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        h(attributeSet);
        this.f26376n = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3560A.StretchableWidgetPreference, i10, 0);
        this.f26375m = typedArrayObtainStyledAttributes.getString(C3560A.StretchableWidgetPreference_detail_message);
        this.f26374l = typedArrayObtainStyledAttributes.getBoolean(C3560A.StretchableWidgetPreference_expand_state, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // miuix.preference.BasePreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        View view = preferenceViewHolder.itemView;
        this.f26369g = (RelativeLayout) view.findViewById(w.top_view);
        WidgetContainer widgetContainer = (WidgetContainer) view.findViewById(R.id.widget_frame);
        this.f26370h = widgetContainer;
        widgetContainer.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.f26376n = this.f26370h.getMeasuredHeight();
        this.f26371i = (TextView) view.findViewById(w.detail_msg_text);
        ImageView imageView = (ImageView) view.findViewById(w.state_image);
        this.f26368f = imageView;
        int i10 = v.miuix_stretchable_widget_state_collapse;
        imageView.setBackgroundResource(i10);
        this.f26372j = view.findViewById(w.button_line);
        this.f26373k = view.findViewById(w.top_line);
        this.f26371i.setText(this.f26375m);
        boolean z4 = this.f26374l;
        if (z4) {
            this.f26368f.setBackgroundResource(v.miuix_stretchable_widget_state_expand);
            this.f26372j.setVisibility(0);
            this.f26373k.setVisibility(0);
        } else {
            this.f26368f.setBackgroundResource(i10);
            this.f26372j.setVisibility(8);
            this.f26373k.setVisibility(8);
        }
        IStateStyle iStateStyleUseValue = Folme.useValue(this.f26370h);
        String str = TtmlNode.START;
        IStateStyle iStateStyleAdd = iStateStyleUseValue.setup(TtmlNode.START).add("widgetHeight", this.f26376n);
        ViewProperty viewProperty = ViewProperty.ALPHA;
        iStateStyleAdd.add((FloatProperty) viewProperty, 1.0f).setup(TtmlNode.END).add("widgetHeight", 0).add((FloatProperty) viewProperty, 0.0f);
        IStateStyle iStateStyleUseValue2 = Folme.useValue(this.f26370h);
        if (!z4) {
            str = TtmlNode.END;
        }
        iStateStyleUseValue2.setTo(str);
        this.f26369g.setOnClickListener(new a());
        if (this.d) {
            ViewCompat.setAccessibilityDelegate(this.f26369g, new b());
        }
    }

    public StretchableWidgetPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, s.stretchableWidgetPreferenceStyle);
    }
}

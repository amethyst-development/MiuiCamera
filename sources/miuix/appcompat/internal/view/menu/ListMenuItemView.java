package miuix.appcompat.internal.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatRadioButton;
import miuix.appcompat.internal.view.menu.d;
import miuix.appcompat.internal.view.menu.i;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class ListMenuItemView extends LinearLayout implements i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f25281a;
    public AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppCompatRadioButton f25282c;
    public TextView d;
    public AppCompatCheckBox e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f25283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f25284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f25285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f25286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f25287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f25289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LayoutInflater f25290m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f25291n;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25289l = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113a.m.MenuView, 0, 0);
        this.f25285h = typedArrayObtainStyledAttributes.getDrawable(C3113a.m.MenuView_android_itemBackground);
        this.f25286i = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.MenuView_android_itemTextAppearance, -1);
        this.f25288k = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.MenuView_preserveIconSpacing, false);
        this.f25287j = context;
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f25290m == null) {
            this.f25290m = LayoutInflater.from(this.f25289l);
        }
        return this.f25290m;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // miuix.appcompat.internal.view.menu.i.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(f fVar) {
        String string;
        this.f25281a = fVar;
        int i10 = 0;
        setVisibility(fVar.isVisible() ? 0 : 8);
        setTitle(fVar.e);
        setCheckable(fVar.isCheckable());
        if (!fVar.f25450o.o() || fVar.f25445j == 0) {
            i10 = 8;
        } else {
            f fVar2 = this.f25281a;
            if (!fVar2.f25450o.o() || fVar2.f25445j == 0) {
            }
        }
        if (i10 == 0) {
            TextView textView = this.f25283f;
            char c6 = this.f25281a.f25445j;
            if (c6 == 0) {
                string = "";
            } else {
                StringBuilder sb2 = new StringBuilder((String) null);
                if (c6 == '\b' || c6 == '\n' || c6 == ' ') {
                    sb2.append((String) null);
                } else {
                    sb2.append(c6);
                }
                string = sb2.toString();
            }
            textView.setText(string);
        }
        if (this.f25283f.getVisibility() != i10) {
            this.f25283f.setVisibility(i10);
        }
        setIcon(fVar.getIcon());
        setEnabled(fVar.isEnabled());
    }

    @Override // miuix.appcompat.internal.view.menu.i.a
    public f getItemData() {
        return this.f25281a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f25285h);
        TextView textView = (TextView) findViewById(C3113a.h.title);
        this.d = textView;
        int i10 = this.f25286i;
        if (i10 != -1) {
            textView.setTextAppearance(this.f25287j, i10);
        }
        this.f25283f = (TextView) findViewById(C3113a.h.shortcut);
        this.f25284g = getChildAt(0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.b != null && this.f25288k) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z4) {
        CompoundButton compoundButton;
        View view;
        if (!z4 && this.f25282c == null && this.e == null) {
            return;
        }
        if ((this.f25281a.f25453r & 4) != 0) {
            if (this.f25282c == null) {
                AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) getInflater().inflate(C3113a.j.miuix_appcompat_list_menu_item_radio, (ViewGroup) this, false);
                this.f25282c = appCompatRadioButton;
                addView(appCompatRadioButton, 0);
            }
            compoundButton = this.f25282c;
            view = this.e;
        } else {
            if (this.e == null) {
                AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) getInflater().inflate(C3113a.j.miuix_appcompat_list_menu_item_checkbox, (ViewGroup) this, false);
                this.e = appCompatCheckBox;
                addView(appCompatCheckBox);
            }
            compoundButton = this.e;
            view = this.f25282c;
        }
        if (z4) {
            compoundButton.setChecked(this.f25281a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        AppCompatCheckBox appCompatCheckBox2 = this.e;
        if (appCompatCheckBox2 != null) {
            appCompatCheckBox2.setVisibility(8);
        }
        AppCompatRadioButton appCompatRadioButton2 = this.f25282c;
        if (appCompatRadioButton2 != null) {
            appCompatRadioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z4) {
        CompoundButton compoundButton;
        if ((this.f25281a.f25453r & 4) != 0) {
            if (this.f25282c == null) {
                AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) getInflater().inflate(C3113a.j.miuix_appcompat_list_menu_item_radio, (ViewGroup) this, false);
                this.f25282c = appCompatRadioButton;
                addView(appCompatRadioButton, 0);
            }
            compoundButton = this.f25282c;
        } else {
            if (this.e == null) {
                AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) getInflater().inflate(C3113a.j.miuix_appcompat_list_menu_item_checkbox, (ViewGroup) this, false);
                this.e = appCompatCheckBox;
                addView(appCompatCheckBox);
            }
            compoundButton = this.e;
        }
        compoundButton.setChecked(z4);
    }

    public void setForceShowIcon(boolean z4) {
        this.f25291n = z4;
        this.f25288k = z4;
    }

    public void setIcon(Drawable drawable) {
        boolean z4 = this.f25281a.f25450o.f25431r || this.f25291n;
        if (z4 || this.f25288k) {
            AppCompatImageView appCompatImageView = this.b;
            if (appCompatImageView == null && drawable == null && !this.f25288k) {
                return;
            }
            if (appCompatImageView == null) {
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) getInflater().inflate(C3113a.j.miuix_appcompat_list_menu_item_icon, (ViewGroup) this, false);
                this.b = appCompatImageView2;
                addView(appCompatImageView2, 0);
            }
            if (drawable == null && !this.f25288k) {
                this.b.setVisibility(8);
                return;
            }
            AppCompatImageView appCompatImageView3 = this.b;
            if (!z4) {
                drawable = null;
            }
            appCompatImageView3.setImageDrawable(drawable);
            if (this.b.getVisibility() != 0) {
                this.b.setVisibility(0);
            }
        }
    }

    @Override // miuix.appcompat.internal.view.menu.i.a
    public void setItemInvoker(d.c cVar) {
        throw new UnsupportedOperationException();
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.d.getVisibility() != 8) {
                this.d.setVisibility(8);
            }
        } else {
            this.d.setText(charSequence);
            if (this.d.getVisibility() != 0) {
                this.d.setVisibility(0);
            }
        }
    }
}

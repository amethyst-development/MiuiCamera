package ph;

import android.R;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import oh.C3113a;

/* JADX INFO: renamed from: ph.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C3166a extends ArrayAdapter {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f27581f = C3113a.h.tag_spinner_dropdown_view_double_line;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence[] f27582a;
    public CharSequence[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable[] f27583c;
    public LayoutInflater d;
    public boolean e;

    /* JADX INFO: renamed from: ph.a$a, reason: collision with other inner class name */
    public static class C0382a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ImageView f27584a;
        public TextView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public TextView f27585c;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final int getCount() {
        CharSequence[] charSequenceArr = this.f27582a;
        if (charSequenceArr == null) {
            return 0;
        }
        return charSequenceArr.length;
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i10, @Nullable View view, @NonNull ViewGroup viewGroup) {
        int i11 = f27581f;
        if (view == null || view.getTag(i11) == null) {
            view = this.d.inflate(C3113a.j.miuix_appcompat_spiner_dropdown_view_double_line, viewGroup, false);
            C0382a c0382a = new C0382a();
            c0382a.f27584a = (ImageView) view.findViewById(R.id.icon);
            c0382a.b = (TextView) view.findViewById(R.id.title);
            c0382a.f27585c = (TextView) view.findViewById(R.id.summary);
            view.setTag(i11, c0382a);
        }
        CharSequence[] charSequenceArr = this.f27582a;
        Drawable drawable = null;
        CharSequence charSequence = (charSequenceArr == null || i10 >= charSequenceArr.length) ? null : charSequenceArr[i10];
        CharSequence[] charSequenceArr2 = this.b;
        CharSequence charSequence2 = (charSequenceArr2 == null || i10 >= charSequenceArr2.length) ? null : charSequenceArr2[i10];
        Drawable[] drawableArr = this.f27583c;
        if (drawableArr != null && i10 < drawableArr.length) {
            drawable = drawableArr[i10];
        }
        Object tag = view.getTag(i11);
        if (tag != null) {
            C0382a c0382a2 = (C0382a) tag;
            if (TextUtils.isEmpty(charSequence) || this.e) {
                c0382a2.b.setText("");
                c0382a2.b.setVisibility(8);
            } else {
                c0382a2.b.setText(charSequence);
                c0382a2.b.setVisibility(0);
            }
            if (TextUtils.isEmpty(charSequence2) || this.e) {
                c0382a2.f27585c.setText("");
                c0382a2.f27585c.setVisibility(8);
            } else {
                c0382a2.f27585c.setText(charSequence2);
                c0382a2.f27585c.setVisibility(0);
            }
            if (drawable != null) {
                c0382a2.f27584a.setImageDrawable(drawable);
                c0382a2.f27584a.setVisibility(0);
                if (!TextUtils.isEmpty(charSequence) && this.e) {
                    c0382a2.f27584a.setContentDescription(charSequence);
                }
            } else {
                c0382a2.f27584a.setVisibility(8);
            }
        }
        return view;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @Nullable
    public final Object getItem(int i10) {
        CharSequence[] charSequenceArr = this.f27582a;
        if (charSequenceArr == null || i10 < 0 || i10 >= charSequenceArr.length) {
            return null;
        }
        return charSequenceArr[i10];
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}

package uh;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.RadioButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import oh.C3113a;

/* JADX INFO: renamed from: uh.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3432b extends ArrayAdapter {
    public static final int d = C3113a.h.tag_spinner_dropdown_view;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayAdapter f28840a;
    public final InterfaceC0411b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LayoutInflater f28841c;

    /* JADX INFO: renamed from: uh.b$a */
    public interface a {
        boolean a();
    }

    /* JADX INFO: renamed from: uh.b$b, reason: collision with other inner class name */
    public interface InterfaceC0411b {
        boolean a(int i10);
    }

    /* JADX INFO: renamed from: uh.b$c */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public FrameLayout f28842a;
        public RadioButton b;
    }

    public C3432b(@NonNull Context context, int i10, ArrayAdapter arrayAdapter, InterfaceC0411b interfaceC0411b) {
        super(context, i10, R.id.text1);
        this.f28841c = LayoutInflater.from(context);
        this.f28840a = arrayAdapter;
        this.b = interfaceC0411b;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final int getCount() {
        return this.f28840a.getCount();
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i10, @Nullable View view, @NonNull ViewGroup viewGroup) {
        boolean z4 = false;
        int i11 = d;
        if (view == null || view.getTag(i11) == null) {
            view = this.f28841c.inflate(C3113a.j.miuix_appcompat_spinner_dropdown_checkable_item, viewGroup, false);
            c cVar = new c();
            cVar.f28842a = (FrameLayout) view.findViewById(C3113a.h.spinner_dropdown_container);
            cVar.b = (RadioButton) view.findViewById(R.id.checkbox);
            view.setTag(i11, cVar);
        }
        Object tag = view.getTag(i11);
        if (tag != null) {
            c cVar2 = (c) tag;
            View dropDownView = this.f28840a.getDropDownView(i10, cVar2.f28842a.getChildAt(0), viewGroup);
            cVar2.f28842a.removeAllViews();
            cVar2.f28842a.addView(dropDownView);
            InterfaceC0411b interfaceC0411b = this.b;
            if (interfaceC0411b != null && interfaceC0411b.a(i10)) {
                z4 = true;
            }
            cVar2.b.setChecked(z4);
            cVar2.f28842a.setActivated(z4);
        }
        return view;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @Nullable
    public final Object getItem(int i10) {
        return this.f28840a.getItem(i10);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final long getItemId(int i10) {
        return this.f28840a.getItemId(i10);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return this.f28840a.hasStableIds();
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        this.f28840a.notifyDataSetChanged();
    }
}

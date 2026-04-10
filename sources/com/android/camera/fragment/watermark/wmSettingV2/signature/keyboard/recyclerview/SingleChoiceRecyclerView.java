package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.recyclerview;

import A.b4;
import Eh.a;
import I2.s;
import W2.b;
import W2.c;
import W2.g;
import W2.h;
import android.content.Context;
import android.net.ConnectivityManager;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.textstyle.TextStyle;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import miuix.appcompat.app.AlertDialog;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class SingleChoiceRecyclerView extends RecyclerView {

    public static abstract class SingleChoiceRecyclerViewAdapter<SCVH extends SingleChoiceViewHolder> extends RecyclerView.Adapter<SCVH> implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15337a;
        public int b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c.b f15338c;

        public static abstract class SingleChoiceViewHolder extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final View f15339a;
            public int b;

            public SingleChoiceViewHolder(View view) {
                super(view);
                this.f15339a = view;
                view.setTag(R.id.editor_viewHolder, this);
            }
        }

        public abstract void e(SCVH scvh, int i10);

        public abstract Z2.c f(ViewGroup viewGroup, int i10);

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
            SingleChoiceViewHolder singleChoiceViewHolder = (SingleChoiceViewHolder) viewHolder;
            singleChoiceViewHolder.getClass();
            singleChoiceViewHolder.b = i10;
            singleChoiceViewHolder.itemView.setTag(R.id.editor_itemIndex, Integer.valueOf(i10));
            e(singleChoiceViewHolder, i10);
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ConnectivityManager connectivityManager;
            int i10 = ((SingleChoiceViewHolder) view.getTag(R.id.editor_viewHolder)).b;
            int i11 = this.f15337a;
            if (i11 != i10) {
                this.b = i11;
            }
            c.b bVar = this.f15338c;
            if (bVar != null) {
                c cVar = c.this;
                cVar.f9789n = i10;
                TextStyle textStyle = cVar.f9787l.get(i10);
                Log.d("DialogFontMenu", "FontMenu item: %d selected: %s ,total size is: %d", Integer.valueOf(i10), (String) textStyle.f10413c, Integer.valueOf(cVar.f9787l.size()));
                if ("type_local".equals((String) textStyle.b)) {
                    cVar.g(i10);
                    return;
                }
                if ("type_extra".equals((String) textStyle.b)) {
                    int i12 = textStyle.f15346g;
                    if (i12 != 0 && i12 != 4) {
                        if (i12 == 1 || i12 == 3) {
                            cVar.g(i10);
                            return;
                        }
                        return;
                    }
                    boolean zF = a.f();
                    Context context = cVar.f9781f;
                    if (!zF) {
                        b4.c(context, R.string.g47, false);
                        Log.d("DialogFontMenu", "download resource no network", new Object[0]);
                        return;
                    }
                    if (a.f()) {
                        ConnectivityManager connectivityManager2 = (ConnectivityManager) Global.getApplication().getSystemService(ConnectivityManager.class);
                        if (connectivityManager2 == null ? false : connectivityManager2.isActiveNetworkMetered()) {
                            b bVar2 = new b(cVar, i10);
                            if (h.f9796a) {
                                if (a.f() && (connectivityManager = (ConnectivityManager) Global.getApplication().getSystemService(ConnectivityManager.class)) != null) {
                                    connectivityManager.isActiveNetworkMetered();
                                }
                                bVar2.a(true);
                                return;
                            }
                            if (context == null) {
                                return;
                            }
                            String string = context.getString(R.string.gso);
                            String string2 = context.getString(C3594c.b() ? R.string.gsn : R.string.gsm);
                            if (a.f()) {
                                ConnectivityManager connectivityManager3 = (ConnectivityManager) Global.getApplication().getSystemService(ConnectivityManager.class);
                                if (connectivityManager3 != null ? connectivityManager3.isActiveNetworkMetered() : false) {
                                    g gVar = new g(bVar2, 0);
                                    s sVar = new s(bVar2);
                                    try {
                                        AlertDialog.a aVar = new AlertDialog.a(context, R.style.gym);
                                        aVar.o(string2);
                                        aVar.I(string);
                                        aVar.d(true);
                                        aVar.B(R.string.gsl, gVar);
                                        aVar.s(R.string.gsk, sVar);
                                        aVar.w(null);
                                        aVar.L();
                                        return;
                                    } catch (Exception e) {
                                        Log.e("DialogUtil", "showInfoDialog: ", e);
                                        return;
                                    }
                                }
                            }
                            bVar2.a(true);
                            return;
                        }
                    }
                    Log.d("DialogFontMenu", "download resource else", new Object[0]);
                    cVar.f9782g.b(cVar.f9787l.get(i10));
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            Z2.c cVarF = f(viewGroup, i10);
            cVarF.f15339a.setOnClickListener(this);
            return cVarF;
        }
    }

    public SingleChoiceRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

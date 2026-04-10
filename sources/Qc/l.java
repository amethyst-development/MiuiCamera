package Qc;

import A3.Y;
import Eg.V;
import android.widget.CompoundButton;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements CompoundButton.OnCheckedChangeListener {
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        if (compoundButton.isPressed()) {
            w.d = z4;
            Rc.a.impl().ifPresent(new Y(z4, 3));
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_milive_music";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(V.c(z4), "attr_original");
            iVar.d();
        }
    }
}

package ab;

import A.C0600n3;
import android.view.View;
import com.android.camera.fragment.FragmentPanelDemo;
import com.android.camera.log.Log;
import com.xiaomi.camera.mode.doc.ui.privacywatermark.EditHistoryAdapter;

/* JADX INFO: renamed from: ab.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ViewOnClickListenerC1173a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10834a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10835c;

    public /* synthetic */ ViewOnClickListenerC1173a(int i10, Object obj, Object obj2) {
        this.f10834a = i10;
        this.b = obj;
        this.f10835c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.FragmentPanelDemo.Cf(com.android.camera.fragment.FragmentPanelDemo, com.android.camera.fragment.FragmentPanelDemo$a):void */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.xiaomi.camera.mode.doc.ui.privacywatermark.EditHistoryAdapter$b, miuix.appcompat.app.AppCompatActivity] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f10835c;
        Object obj2 = this.b;
        switch (this.f10834a) {
            case 0:
                ?? r12 = ((EditHistoryAdapter) obj2).f18501a;
                if (r12 != 0) {
                    r12.wc((String) obj);
                }
                break;
            default:
                int i10 = FragmentPanelDemo.DemoViewHolder.f13410c;
                Log.d(((FragmentPanelDemo) ((C0600n3) obj2).f345a).TAG, "click config " + ((FragmentPanelDemo.a) obj), new Object[0]);
                break;
        }
    }
}

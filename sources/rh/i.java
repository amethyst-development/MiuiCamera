package rh;

import android.content.Context;
import android.content.res.TypedArray;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.appcompat.internal.app.widget.ActionBarContainer;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout;
import miuix.appcompat.internal.app.widget.SecondaryCollapseTabContainer;
import miuix.appcompat.internal.app.widget.SecondaryExpandTabContainer;
import miuix.appcompat.internal.app.widget.l;
import miuix.appcompat.internal.app.widget.n;
import miuix.springback.view.SpringBackLayout;
import wh.C3607a;
import wh.C3608b;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28062a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f28062a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28062a) {
            case 0:
                qh.e eVar = ((h) this.b).f28046j;
                if (eVar != null) {
                    eVar.b();
                }
                break;
            default:
                Context context = (Context) this.b;
                try {
                    ClassLoader classLoader = context.getClassLoader();
                    Class.forName(FrameLayout.class.getName(), true, classLoader);
                    Class.forName(LinearLayout.class.getName(), true, classLoader);
                    Class.forName(ImageView.class.getName(), true, classLoader);
                    Class.forName(TextView.class.getName(), true, classLoader);
                    Class.forName(Button.class.getName(), true, classLoader);
                    Class.forName(SpringBackLayout.class.getName(), true, classLoader);
                    Class.forName(TypedArray.class.getName(), true, classLoader);
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
                try {
                    ClassLoader classLoader2 = context.getClassLoader();
                    Class.forName(ActionBarOverlayLayout.class.getName(), true, classLoader2);
                    Class.forName(ActionBarContainer.class.getName(), true, classLoader2);
                    Class.forName(ActionBar.Tab.class.getName(), true, classLoader2);
                    Class.forName(AnimState.class.getName(), true, classLoader2);
                    Class.forName(AnimConfig.class.getName(), true, classLoader2);
                    Class.forName(C3607a.class.getName(), true, classLoader2);
                    Class.forName(C3608b.class.getName(), true, classLoader2);
                    Class.forName(l.class.getName(), true, classLoader2);
                    Class.forName(n.class.getName(), true, classLoader2);
                    Class.forName(SecondaryCollapseTabContainer.class.getName(), true, classLoader2);
                    Class.forName(SecondaryExpandTabContainer.class.getName(), true, classLoader2);
                } catch (ClassNotFoundException e2) {
                    e2.printStackTrace();
                }
                break;
        }
    }
}

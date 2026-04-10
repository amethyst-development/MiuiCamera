package miuix.appcompat.internal.app.widget;

import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.FragmentTransaction;
import java.util.ArrayList;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.internal.app.widget.ActionBarImpl;
import miuix.springback.view.SpringBackLayout;
import miuix.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActionBarImpl f25253a;
    public ViewPager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SpringBackLayout f25254c;
    public m d;
    public ArrayList<ActionBar.a> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f25255f;

    public class a implements ActionBar.TabListener {
        public a() {
        }

        @Override // androidx.appcompat.app.ActionBar.TabListener
        public final void onTabReselected(ActionBar.Tab tab, FragmentTransaction fragmentTransaction) {
        }

        @Override // androidx.appcompat.app.ActionBar.TabListener
        public final void onTabSelected(ActionBar.Tab tab, FragmentTransaction fragmentTransaction) {
            i iVar = i.this;
            int size = iVar.d.f25262c.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (iVar.d.f25262c.get(i10).e == tab) {
                    iVar.b.setCurrentItem(i10, tab instanceof ActionBarImpl.TabImpl ? ((ActionBarImpl.TabImpl) tab).f24898i : true);
                    return;
                }
            }
        }

        @Override // androidx.appcompat.app.ActionBar.TabListener
        public final void onTabUnselected(ActionBar.Tab tab, FragmentTransaction fragmentTransaction) {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25257a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f25258c;
        public boolean d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f25259f;
    }
}

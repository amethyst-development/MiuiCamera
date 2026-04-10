package com.android.camera.guide;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.android.camera.log.Log;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class ScrollSpeedManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15429a;

    public class a extends LinearSmoothScroller {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final int calculateTimeForDeceleration(int i10) {
            return ScrollSpeedManager.this.f15429a;
        }
    }

    public final void a(ViewPager2 viewPager2, String str) {
        try {
            Field declaredField = ViewPager2.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(viewPager2);
            b(obj.getClass(), obj);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            Log.w("ScrollSpeedManager", "viewPager reflectLayoutManager error ", e);
        }
    }

    public final void b(Class<?> cls, Object obj) {
        try {
            Field declaredField = cls.getDeclaredField("mLayoutManager");
            declaredField.setAccessible(true);
            declaredField.set(obj, this);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            Log.w("ScrollSpeedManager", cls + " reflectLayoutManager error ", e);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i10) {
        a aVar = new a(recyclerView.getContext());
        aVar.setTargetPosition(i10);
        startSmoothScroll(aVar);
    }
}

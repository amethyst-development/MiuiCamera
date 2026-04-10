package com.android.camera.display.manager;

import android.content.res.Configuration;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import java.lang.reflect.Field;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public class ScreenOrientationManager extends ExtraModuleManagerImpl {
    @Override // com.android.camera.display.manager.ExtraModuleManagerImpl
    public final boolean d(@NonNull Configuration configuration) {
        ActivityBase activityBase = this.f12904a;
        if (activityBase != null) {
            return activityBase.m9(4);
        }
        Log.e("ScreenOrientationManager", "onOrientationChange: activity must implement ILayoutCallback", new Object[0]);
        return false;
    }

    @Override // com.android.camera.display.manager.ExtraModuleManagerImpl
    public final void onCreate() {
        super.onCreate();
        if (C3299k.g()) {
            WindowManager.LayoutParams attributes = this.f12904a.getWindow().getAttributes();
            try {
                Field declaredField = attributes.getClass().getDeclaredField("extraFlags");
                declaredField.setInt(attributes, declaredField.getInt(attributes) | 1073741824);
                this.f12904a.getWindow().setAttributes(attributes);
            } catch (IllegalAccessException | NoSuchFieldException e) {
                Log.e("ScreenOrientationManager", "forceEnableSeamless: " + e.getMessage(), new Object[0]);
            }
        }
    }

    @Override // com.android.camera.display.manager.ExtraModuleManagerImpl
    public final void onDestroy() {
        super.onDestroy();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d()) {
            Q1.a.a(this.f12904a, true);
        }
    }
}

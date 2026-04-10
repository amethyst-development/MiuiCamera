package com.android.camera.data.data.compat;

import com.android.camera.data.data.compat.common.ComponentThemeFilterInterface;
import com.android.camera.data.data.compat.common.ComponentThemeProInterface;
import com.android.camera.data.data.compat.common.ComponentThemeTopInterface;
import com.android.camera.data.data.compat.common.IComponentThemeCVLens;
import com.android.camera.data.data.compat.common.IComponentThemeFlare;
import com.android.camera.data.data.compat.common.IComponentThemeMakeup;

/* JADX INFO: loaded from: classes.dex */
public interface ComponentThemeInterface {
    IComponentThemeCVLens getComponentThemeCVLens();

    ComponentThemeFilterInterface getComponentThemeFilter();

    IComponentThemeFlare getComponentThemeFlare();

    IComponentThemeMakeup getComponentThemeMakeup();

    ComponentThemeFilterInterface getComponentThemeMasterFilter();

    ComponentThemeProInterface getComponentThemePro();

    ComponentThemeTopInterface getComponentThemeTop();
}

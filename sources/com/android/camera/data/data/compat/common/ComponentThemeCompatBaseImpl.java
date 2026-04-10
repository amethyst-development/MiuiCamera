package com.android.camera.data.data.compat.common;

import com.android.camera.data.data.compat.ComponentThemeInterface;

/* JADX INFO: loaded from: classes.dex */
public class ComponentThemeCompatBaseImpl implements ComponentThemeInterface {
    ComponentThemeTopInterface mComponentThemeTop = new ComponentThemeTopBase();
    ComponentThemeFilterInterface mComponentThemeFilter = new ComponentThemeFilterBase();
    ComponentThemeFilterInterface mComponentThemeMasterFilter = new ComponentThemeMasterFilterBase();
    ComponentThemeProInterface mComponentThemePro = new ComponentThemeProBase();
    IComponentThemeCVLens mComponentThemeCVLens = new ComponentThemeCVLens();
    IComponentThemeFlare mComponentThemeFlare = new ComponentThemeFlare();
    IComponentThemeMakeup mComponentThemeMakeup = new ComponentThemeMakeup();

    @Override // com.android.camera.data.data.compat.ComponentThemeInterface
    public IComponentThemeCVLens getComponentThemeCVLens() {
        return this.mComponentThemeCVLens;
    }

    @Override // com.android.camera.data.data.compat.ComponentThemeInterface
    public ComponentThemeFilterInterface getComponentThemeFilter() {
        return this.mComponentThemeFilter;
    }

    @Override // com.android.camera.data.data.compat.ComponentThemeInterface
    public IComponentThemeFlare getComponentThemeFlare() {
        return this.mComponentThemeFlare;
    }

    @Override // com.android.camera.data.data.compat.ComponentThemeInterface
    public IComponentThemeMakeup getComponentThemeMakeup() {
        return this.mComponentThemeMakeup;
    }

    @Override // com.android.camera.data.data.compat.ComponentThemeInterface
    public ComponentThemeFilterInterface getComponentThemeMasterFilter() {
        return this.mComponentThemeMasterFilter;
    }

    @Override // com.android.camera.data.data.compat.ComponentThemeInterface
    public ComponentThemeProInterface getComponentThemePro() {
        return this.mComponentThemePro;
    }

    @Override // com.android.camera.data.data.compat.ComponentThemeInterface
    public ComponentThemeTopInterface getComponentThemeTop() {
        return this.mComponentThemeTop;
    }
}

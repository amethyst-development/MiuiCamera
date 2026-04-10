package com.android.camera.fragment.settings;

import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.strategy.CommonActionBarStrategy;
import th.C3395a;
import th.C3396b;

/* JADX INFO: loaded from: classes2.dex */
public class SettingsActionBarStrategy extends CommonActionBarStrategy {
    private final int mFromWhere;

    public SettingsActionBarStrategy(int i10) {
        this.mFromWhere = i10;
    }

    @Override // miuix.appcompat.app.strategy.CommonActionBarStrategy, th.InterfaceC3398d
    public C3395a config(ActionBar actionBar, C3396b c3396b) {
        C3395a c3395aConfig = super.config(actionBar, c3396b);
        if (c3395aConfig == null) {
            c3395aConfig = new C3395a();
        }
        if (actionBar == null || c3396b == null) {
            return null;
        }
        if (c3396b.f28588g > 560) {
            c3395aConfig.f28583a = 0;
            c3395aConfig.b = false;
        }
        return c3395aConfig;
    }
}

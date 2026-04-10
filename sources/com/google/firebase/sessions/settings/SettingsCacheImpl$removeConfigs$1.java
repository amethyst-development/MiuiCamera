package com.google.firebase.sessions.settings;

import af.InterfaceC1188e;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC1448e(c = "com.google.firebase.sessions.settings.SettingsCacheImpl", f = "SettingsCache.kt", l = {107}, m = "removeConfigs$com_google_firebase_firebase_sessions")
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class SettingsCacheImpl$removeConfigs$1 extends AbstractC1446c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SettingsCacheImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsCacheImpl$removeConfigs$1(SettingsCacheImpl settingsCacheImpl, InterfaceC1188e<? super SettingsCacheImpl$removeConfigs$1> interfaceC1188e) {
        super(interfaceC1188e);
        this.this$0 = settingsCacheImpl;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.removeConfigs$com_google_firebase_firebase_sessions(this);
    }
}

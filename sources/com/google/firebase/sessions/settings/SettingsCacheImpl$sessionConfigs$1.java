package com.google.firebase.sessions.settings;

import Eg.F;
import Hg.InterfaceC0882e;
import Hg.g;
import We.l;
import We.s;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import lf.p;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LEg/F;", "Lcom/google/firebase/sessions/settings/SessionConfigs;", "<anonymous>", "(LEg/F;)Lcom/google/firebase/sessions/settings/SessionConfigs;"}, k = 3, mv = {2, 0, 0})
@InterfaceC1448e(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$sessionConfigs$1", f = "SettingsCache.kt", l = {64}, m = "invokeSuspend")
public final class SettingsCacheImpl$sessionConfigs$1 extends AbstractC1452i implements p<F, InterfaceC1188e<? super SessionConfigs>, Object> {
    int label;
    final /* synthetic */ SettingsCacheImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsCacheImpl$sessionConfigs$1(SettingsCacheImpl settingsCacheImpl, InterfaceC1188e<? super SettingsCacheImpl$sessionConfigs$1> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.this$0 = settingsCacheImpl;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new SettingsCacheImpl$sessionConfigs$1(this.this$0, interfaceC1188e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super SessionConfigs> interfaceC1188e) {
        return ((SettingsCacheImpl$sessionConfigs$1) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.label;
        if (i10 == 0) {
            l.b(obj);
            InterfaceC0882e data = this.this$0.sessionConfigsDataStore.getData();
            this.label = 1;
            obj = g.k(data, this);
            if (obj == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
        }
        return obj;
    }
}

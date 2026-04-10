package com.google.firebase.sessions.settings;

import We.l;
import We.s;
import af.InterfaceC1188e;
import android.util.Log;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.google.firebase.sessions.FirebaseSessions;
import kotlin.Metadata;
import lf.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lorg/json/JSONObject;", "it", "LWe/s;", "<anonymous>", "(Lorg/json/JSONObject;)V"}, k = 3, mv = {2, 0, 0})
@InterfaceC1448e(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", l = {126}, m = "invokeSuspend")
public final class RemoteSettings$updateSettings$2$1 extends AbstractC1452i implements p<JSONObject, InterfaceC1188e<? super s>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RemoteSettings this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteSettings$updateSettings$2$1(RemoteSettings remoteSettings, InterfaceC1188e<? super RemoteSettings$updateSettings$2$1> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.this$0 = remoteSettings;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(this.this$0, interfaceC1188e);
        remoteSettings$updateSettings$2$1.L$0 = obj;
        return remoteSettings$updateSettings$2$1;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) throws JSONException {
        Boolean bool;
        Double d;
        Integer num;
        JSONException jSONException;
        Integer num2;
        Integer num3;
        Double d10;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.label;
        if (i10 == 0) {
            l.b(obj);
            JSONObject jSONObject = (JSONObject) this.L$0;
            Log.d(FirebaseSessions.TAG, "Fetched settings: " + jSONObject);
            Integer num4 = null;
            num4 = null;
            Boolean bool2 = null;
            if (jSONObject.has("app_quality")) {
                Object obj2 = jSONObject.get("app_quality");
                kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject2 = (JSONObject) obj2;
                try {
                    Boolean bool3 = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                    try {
                        d10 = jSONObject2.has("sampling_rate") ? (Double) jSONObject2.get("sampling_rate") : null;
                        try {
                            num3 = jSONObject2.has("session_timeout_seconds") ? (Integer) jSONObject2.get("session_timeout_seconds") : null;
                        } catch (JSONException e) {
                            num3 = null;
                            bool2 = bool3;
                            jSONException = e;
                            num2 = null;
                        }
                    } catch (JSONException e2) {
                        num3 = null;
                        d10 = null;
                        bool2 = bool3;
                        jSONException = e2;
                        num2 = null;
                    }
                    try {
                        num4 = jSONObject2.has("cache_duration") ? (Integer) jSONObject2.get("cache_duration") : null;
                        s sVar = s.f9920a;
                        num = num3;
                        d = d10;
                        bool = bool3;
                    } catch (JSONException e4) {
                        Boolean bool4 = bool3;
                        jSONException = e4;
                        num2 = num4;
                        bool2 = bool4;
                        new Integer(Log.e(FirebaseSessions.TAG, "Error parsing the configs remotely fetched: ", jSONException));
                        num = num3;
                        d = d10;
                        bool = bool2;
                        num4 = num2;
                    }
                } catch (JSONException e7) {
                    jSONException = e7;
                    num2 = null;
                    num3 = null;
                    d10 = null;
                }
            } else {
                bool = null;
                d = null;
                num = null;
            }
            SettingsCache settingsCache = this.this$0.settingsCache;
            SessionConfigs sessionConfigs = new SessionConfigs(bool, d, num, new Integer(num4 != null ? num4.intValue() : RemoteSettings.Companion.getDefaultCacheDuration()), new Long(this.this$0.timeProvider.currentTime().getSeconds()));
            this.label = 1;
            if (settingsCache.updateConfigs(sessionConfigs, this) == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
        }
        return s.f9920a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo1invoke(JSONObject jSONObject, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((RemoteSettings$updateSettings$2$1) create(jSONObject, interfaceC1188e)).invokeSuspend(s.f9920a);
    }
}

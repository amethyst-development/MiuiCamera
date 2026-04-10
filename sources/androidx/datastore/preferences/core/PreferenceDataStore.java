package androidx.datastore.preferences.core;

import Hg.InterfaceC0882e;
import We.l;
import We.s;
import af.InterfaceC1188e;
import androidx.datastore.core.DataStore;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\n\u001a\u00020\u00022\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/datastore/preferences/core/PreferenceDataStore;", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "delegate", "<init>", "(Landroidx/datastore/core/DataStore;)V", "Lkotlin/Function2;", "Laf/e;", "", "transform", "updateData", "(Llf/p;Laf/e;)Ljava/lang/Object;", "Landroidx/datastore/core/DataStore;", "LHg/e;", "getData", "()LHg/e;", "data", "datastore-preferences-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PreferenceDataStore implements DataStore<Preferences> {
    private final DataStore<Preferences> delegate;

    /* JADX INFO: renamed from: androidx.datastore.preferences.core.PreferenceDataStore$updateData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Landroidx/datastore/preferences/core/Preferences;", "it"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", f = "PreferenceDataStoreFactory.kt", l = {94}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends AbstractC1452i implements p<Preferences, InterfaceC1188e<? super Preferences>, Object> {
        final /* synthetic */ p<Preferences, InterfaceC1188e<? super Preferences>, Object> $transform;
        /* synthetic */ Object L$0;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.p<? super androidx.datastore.preferences.core.Preferences, ? super af.e<? super androidx.datastore.preferences.core.Preferences>, ? extends java.lang.Object> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(p<? super Preferences, ? super InterfaceC1188e<? super Preferences>, ? extends Object> pVar, InterfaceC1188e<? super AnonymousClass2> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$transform = pVar;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$transform, interfaceC1188e);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(Preferences preferences, InterfaceC1188e<? super Preferences> interfaceC1188e) {
            return ((AnonymousClass2) create(preferences, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                Preferences preferences = (Preferences) this.L$0;
                p<Preferences, InterfaceC1188e<? super Preferences>, Object> pVar = this.$transform;
                this.label = 1;
                obj = pVar.mo1invoke(preferences, this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
            }
            Preferences preferences2 = (Preferences) obj;
            kotlin.jvm.internal.l.d(preferences2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((MutablePreferences) preferences2).freeze$datastore_preferences_core();
            return preferences2;
        }
    }

    public PreferenceDataStore(DataStore<Preferences> delegate) {
        kotlin.jvm.internal.l.f(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // androidx.datastore.core.DataStore
    public InterfaceC0882e<Preferences> getData() {
        return this.delegate.getData();
    }

    @Override // androidx.datastore.core.DataStore
    public Object updateData(p<? super Preferences, ? super InterfaceC1188e<? super Preferences>, ? extends Object> pVar, InterfaceC1188e<? super Preferences> interfaceC1188e) {
        return this.delegate.updateData(new AnonymousClass2(pVar, null), interfaceC1188e);
    }
}

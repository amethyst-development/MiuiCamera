package ng;

import Bf.InterfaceC0758k;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f26872a;
    public final Xf.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0758k f26873c;
    public final Xf.g d;
    public final Xf.h e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Xf.a f26874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Tf.m f26875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3048I f26876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f26877i;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n(l components, Xf.c nameResolver, InterfaceC0758k containingDeclaration, Xf.g typeTable, Xf.h versionRequirementTable, Xf.a metadataVersion, Tf.m mVar, C3048I c3048i, List typeParameters) {
        String str;
        kotlin.jvm.internal.l.f(components, "components");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        kotlin.jvm.internal.l.f(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.l.f(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.l.f(typeParameters, "typeParameters");
        this.f26872a = components;
        this.b = nameResolver;
        this.f26873c = containingDeclaration;
        this.d = typeTable;
        this.e = versionRequirementTable;
        this.f26874f = metadataVersion;
        this.f26875g = mVar;
        String str2 = "Deserializer for \"" + containingDeclaration.getName() + '\"';
        if (mVar != null) {
            str = "Class '" + mVar.b().b().b() + '\'';
            str = str == null ? "[container not found]" : str;
        }
        this.f26876h = new C3048I(this, c3048i, typeParameters, str2, str);
        this.f26877i = new w(this);
    }

    public final n a(InterfaceC0758k interfaceC0758k, List<Vf.r> typeParameterProtos, Xf.c nameResolver, Xf.g typeTable, Xf.h versionRequirementTable, Xf.a metadataVersion) {
        kotlin.jvm.internal.l.f(typeParameterProtos, "typeParameterProtos");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        kotlin.jvm.internal.l.f(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.l.f(metadataVersion, "metadataVersion");
        int i10 = metadataVersion.b;
        return new n(this.f26872a, nameResolver, interfaceC0758k, typeTable, ((i10 != 1 || metadataVersion.f10173c < 4) && i10 <= 1) ? this.e : versionRequirementTable, metadataVersion, this.f26875g, this.f26876h, typeParameterProtos);
    }
}

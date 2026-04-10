package Cf;

/* JADX INFO: loaded from: classes6.dex */
public enum e {
    FIELD(null),
    FILE(null),
    PROPERTY(null),
    PROPERTY_GETTER("get"),
    PROPERTY_SETTER("set"),
    RECEIVER(null),
    CONSTRUCTOR_PARAMETER("param"),
    SETTER_PARAMETER("setparam"),
    PROPERTY_DELEGATE_FIELD("delegate");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1734a;

    e(String str) {
        this.f1734a = str == null ? Hg.g.H(name()) : str;
    }
}

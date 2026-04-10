package cg;

/* JADX INFO: renamed from: cg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public enum EnumC1453a {
    f11839c("NO_ARGUMENTS", (boolean) (0 == true ? 1 : 0)),
    /* JADX INFO: Fake field, exist only in values array */
    EF17("UNLESS_EMPTY", (boolean) (1 == true ? 1 : 0)),
    /* JADX INFO: Fake field, exist only in values array */
    ALWAYS_PARENTHESIZED(true, true);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11840a;
    public final boolean b;

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0006: CONSTRUCTOR 
      (r4v0 java.lang.String)
      (r2v0 int)
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x0000: ARITH (r3v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? false : (r5v0 boolean))
      false
     A[MD:(java.lang.String, int, boolean, boolean):void (m)] (LINE:1) call: cg.a.<init>(java.lang.String, int, boolean, boolean):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* synthetic */ EnumC1453a(String str, boolean z4) {
        this((i & 1) != 0 ? false : z4, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    EnumC1453a(boolean z4, boolean z7) {
        this.f11840a = z4;
        this.b = z7;
    }
}

package org.apache.xmlbeans.impl.schema;

import A.C0542c0;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaField;
import org.apache.xmlbeans.SchemaLocalElement;
import org.apache.xmlbeans.SchemaParticle;
import org.apache.xmlbeans.impl.values.TypeStoreVisitor;

/* JADX INFO: loaded from: classes7.dex */
public class SchemaTypeVisitorImpl implements TypeStoreVisitor {
    static final /* synthetic */ boolean $assertionsDisabled;
    static final boolean CHECK_VALIDITY = false;
    static final boolean PROBE_VALIDITY = true;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$schema$SchemaTypeVisitorImpl;
    private boolean _isValid;
    private SchemaParticle _matchedParticle;
    private VisitorState[] _rollback;
    private int _rollbackIndex;
    int _rollbackSize;
    private VisitorState[] _stack;
    int _stackSize;
    private VisitorState _top;

    public static class VisitorState {
        int _childCount;
        int _curCount;
        int _curMax;
        int _curMin;
        SchemaParticle _curPart;
        int _processedChildCount;
        boolean[] _seen;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private VisitorState() {
        }

        public void copy(VisitorState visitorState) {
            this._curPart = visitorState._curPart;
            this._curCount = visitorState._curCount;
            this._curMin = visitorState._curMin;
            this._curMax = visitorState._curMax;
            this._processedChildCount = visitorState._processedChildCount;
            this._childCount = visitorState._childCount;
            boolean[] zArr = visitorState._seen;
            if (zArr != null) {
                boolean[] zArr2 = new boolean[zArr.length];
                this._seen = zArr2;
                boolean[] zArr3 = visitorState._seen;
                System.arraycopy(zArr3, 0, zArr2, 0, zArr3.length);
            }
        }

        public void init(SchemaParticle schemaParticle) {
            this._curPart = schemaParticle;
            this._curMin = schemaParticle.getIntMinOccurs();
            this._curMax = schemaParticle.getIntMaxOccurs();
            this._curCount = 0;
            this._processedChildCount = 0;
            this._childCount = schemaParticle.countOfParticleChild();
            this._seen = schemaParticle.getParticleType() == 1 ? new boolean[this._childCount] : null;
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$schema$SchemaTypeVisitorImpl == null) {
            class$org$apache$xmlbeans$impl$schema$SchemaTypeVisitorImpl = class$("org.apache.xmlbeans.impl.schema.SchemaTypeVisitorImpl");
        }
        $assertionsDisabled = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SchemaTypeVisitorImpl(SchemaParticle schemaParticle) {
        init(schemaParticle);
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public void addParticle(SchemaParticle schemaParticle) {
        VisitorState[] visitorStateArr = this._stack;
        if (visitorStateArr.length == this._stackSize) {
            this._stack = expand(visitorStateArr);
        }
        this._stack[this._stackSize].init(schemaParticle);
        this._stackSize++;
    }

    public void commit() {
        this._top = null;
        this._rollbackIndex = this._stackSize;
        this._rollbackSize = 0;
    }

    public SchemaParticle currentParticle() {
        return this._matchedParticle;
    }

    public VisitorState[] expand(VisitorState[] visitorStateArr) {
        int length = visitorStateArr == null ? 4 : visitorStateArr.length * 2;
        VisitorState[] visitorStateArr2 = new VisitorState[length];
        if (visitorStateArr != null) {
            System.arraycopy(visitorStateArr, 0, visitorStateArr2, 0, visitorStateArr.length);
        }
        for (int length2 = visitorStateArr != null ? visitorStateArr.length : 0; length2 < length; length2++) {
            visitorStateArr2[length2] = new VisitorState();
        }
        return visitorStateArr2;
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStoreVisitor
    public String get_default_text() {
        if (currentParticle() == null || currentParticle().getParticleType() != 4) {
            return null;
        }
        return ((SchemaLocalElement) currentParticle()).getDefaultText();
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStoreVisitor
    public int get_elementflags() {
        if (currentParticle() == null || currentParticle().getParticleType() != 4) {
            return 0;
        }
        SchemaLocalElement schemaLocalElement = (SchemaLocalElement) currentParticle();
        return (schemaLocalElement.isNillable() ? 1 : 0) | (schemaLocalElement.isDefault() ? 2 : 0) | (schemaLocalElement.isFixed() ? 4 : 0);
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStoreVisitor
    public SchemaField get_schema_field() {
        if (currentParticle() instanceof SchemaField) {
            return (SchemaField) currentParticle();
        }
        return null;
    }

    public void init(SchemaParticle schemaParticle) {
        if (this._stack == null) {
            this._stack = expand(null);
        }
        if (this._rollback == null) {
            this._rollback = expand(null);
        }
        this._stackSize = 0;
        this._rollbackSize = 0;
        if (schemaParticle != null) {
            push(schemaParticle);
            this._rollbackIndex = 1;
        }
    }

    public boolean isAllValid() {
        return this._isValid;
    }

    public boolean notValid() {
        this._isValid = false;
        this._matchedParticle = null;
        rollback();
        return false;
    }

    public boolean ok(SchemaParticle schemaParticle, boolean z4) {
        if (z4) {
            rollback();
            return true;
        }
        this._matchedParticle = schemaParticle;
        commit();
        return true;
    }

    public boolean pop() {
        int i10 = this._stackSize - 1;
        this._stackSize = i10;
        if (i10 <= this._rollbackIndex) {
            return prepare();
        }
        this._top = topRef();
        return true;
    }

    public boolean prepare() {
        if (this._rollbackIndex == 0) {
            this._top = null;
            return false;
        }
        VisitorState visitorState = topRef();
        this._top = visitorState;
        saveCopy(visitorState);
        this._rollbackIndex = this._stackSize - 1;
        return true;
    }

    public void push(SchemaParticle schemaParticle) {
        addParticle(schemaParticle);
        this._top = topRef();
    }

    public void rollback() {
        while (true) {
            int i10 = this._rollbackSize;
            if (i10 <= 0) {
                this._stackSize = this._rollbackIndex;
                this._top = null;
                return;
            }
            int i11 = i10 - 1;
            this._rollbackSize = i11;
            VisitorState[] visitorStateArr = this._stack;
            int i12 = this._rollbackIndex;
            VisitorState visitorState = visitorStateArr[i12];
            VisitorState[] visitorStateArr2 = this._rollback;
            visitorStateArr[i12] = visitorStateArr2[i11];
            visitorStateArr2[i11] = visitorState;
            this._rollbackIndex = i12 + 1;
        }
    }

    public void saveCopy(VisitorState visitorState) {
        VisitorState[] visitorStateArr = this._rollback;
        if (visitorStateArr.length == this._rollbackSize) {
            this._rollback = expand(visitorStateArr);
        }
        this._rollback[this._rollbackSize].copy(visitorState);
        this._rollbackSize++;
    }

    public boolean testValid(QName qName) {
        return visit(qName, true);
    }

    public VisitorState topRef() {
        return this._stack[this._stackSize - 1];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.values.TypeStoreVisitor
    public boolean visit(QName qName) {
        return visit(qName, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0171, code lost:
    
        r6._curCount++;
        r6._processedChildCount = 0;
        java.util.Arrays.fill(r6._seen, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0035, code lost:
    
        r2 = r2._curPart.getParticleType();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        if (r2 == 1) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
    
        if (r2 == 2) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        if (r2 == 3) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
    
        if (r2 == 4) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0049, code lost:
    
        if (r2 == 5) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004d, code lost:
    
        if (org.apache.xmlbeans.impl.schema.SchemaTypeVisitorImpl.$assertionsDisabled == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0055, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005e, code lost:
    
        if (r8._top._curPart.canStartWithElement(r9) != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0060, code lost:
    
        r2 = r8._top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0066, code lost:
    
        if (r2._curCount >= r2._curMin) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006c, code lost:
    
        return notValid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006d, code lost:
    
        r9 = r8._top;
        r9._curCount++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        return ok(r9._curPart, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0083, code lost:
    
        if (r8._top._curPart.canStartWithElement(r9) != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0085, code lost:
    
        r2 = r8._top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008b, code lost:
    
        if (r2._curCount >= r2._curMin) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0091, code lost:
    
        return notValid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0092, code lost:
    
        r9 = r8._top;
        r9._curCount++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009f, code lost:
    
        return ok(r9._curPart, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a0, code lost:
    
        r2 = r8._top._processedChildCount;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a4, code lost:
    
        r5 = r8._top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a8, code lost:
    
        if (r2 >= r5._childCount) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00aa, code lost:
    
        r5 = r5._curPart.getParticleChild(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b4, code lost:
    
        if (r5.canStartWithElement(r9) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00b6, code lost:
    
        r8._top._processedChildCount = r2 + 1;
        push(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c5, code lost:
    
        if (r5.isSkippable() != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c7, code lost:
    
        r2 = r8._top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00cb, code lost:
    
        if (r2._processedChildCount != 0) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d1, code lost:
    
        if (r2._curCount >= r2._curMin) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d7, code lost:
    
        return notValid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d8, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00db, code lost:
    
        r5._curCount++;
        r5._processedChildCount = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e4, code lost:
    
        r2 = r8._top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e8, code lost:
    
        if (r3 >= r2._childCount) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ea, code lost:
    
        r2 = r2._curPart.getParticleChild(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00f4, code lost:
    
        if (r2.canStartWithElement(r9) == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f6, code lost:
    
        r8._top._curCount++;
        push(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0102, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0109, code lost:
    
        if (r2._curCount >= r2._curMin) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0111, code lost:
    
        if (r2._curPart.isSkippable() != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0117, code lost:
    
        return notValid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0118, code lost:
    
        r2 = r8._top._processedChildCount;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x011d, code lost:
    
        r6 = r8._top;
        r7 = r6._childCount;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0121, code lost:
    
        if (r5 >= r7) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0127, code lost:
    
        if (r6._seen[r5] == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x012a, code lost:
    
        r6 = r6._curPart.getParticleChild(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0134, code lost:
    
        if (r6.canStartWithElement(r9) == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0136, code lost:
    
        r2 = r8._top;
        r2._processedChildCount++;
        r2._seen[r5] = true;
        push(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x014a, code lost:
    
        if (r6.isSkippable() == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x014c, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x014e, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0151, code lost:
    
        if (r2 >= r7) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0157, code lost:
    
        if (r6._curCount >= r6._curMin) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x015d, code lost:
    
        return notValid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0162, code lost:
    
        if (pop() != false) goto L133;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean visit(QName qName, boolean z4) {
        if (!prepare()) {
            return notValid();
        }
        int i10 = -2;
        int i11 = -2;
        loop0: while (true) {
            VisitorState visitorState = this._top;
            if (visitorState._curCount > visitorState._curMin && i10 == visitorState._processedChildCount && i11 == this._stackSize) {
                visitorState._curCount = visitorState._curMax;
            }
            i10 = visitorState._processedChildCount;
            i11 = this._stackSize;
            while (true) {
                VisitorState visitorState2 = this._top;
                if (visitorState2._curCount < visitorState2._curMax) {
                    break;
                }
                if (!pop()) {
                    break loop0;
                }
            }
        }
        return qName == null ? ok(null, z4) : notValid();
    }

    public SchemaTypeVisitorImpl() {
    }
}

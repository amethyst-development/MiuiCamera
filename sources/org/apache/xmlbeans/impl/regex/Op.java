package org.apache.xmlbeans.impl.regex;

import java.util.Vector;

/* JADX INFO: loaded from: classes7.dex */
class Op {
    static final int ANCHOR = 5;
    static final int BACKREFERENCE = 16;
    static final int CAPTURE = 15;
    static final int CHAR = 1;
    static final int CLOSURE = 7;
    static final int CONDITION = 26;
    static final boolean COUNT = false;
    static final int DOT = 0;
    static final int INDEPENDENT = 24;
    static final int LOOKAHEAD = 20;
    static final int LOOKBEHIND = 22;
    static final int MODIFIER = 25;
    static final int NEGATIVELOOKAHEAD = 21;
    static final int NEGATIVELOOKBEHIND = 23;
    static final int NONGREEDYCLOSURE = 8;
    static final int NONGREEDYQUESTION = 10;
    static final int NRANGE = 4;
    static final int QUESTION = 9;
    static final int RANGE = 3;
    static final int STRING = 6;
    static final int UNION = 11;
    static int nofinstances;
    Op next = null;
    int type;

    public static class CharOp extends Op {
        int charData;

        public CharOp(int i10, int i11) {
            super(i10);
            this.charData = i11;
        }

        @Override // org.apache.xmlbeans.impl.regex.Op
        public int getData() {
            return this.charData;
        }
    }

    public static class ChildOp extends Op {
        Op child;

        public ChildOp(int i10) {
            super(i10);
        }

        @Override // org.apache.xmlbeans.impl.regex.Op
        public Op getChild() {
            return this.child;
        }

        public void setChild(Op op) {
            this.child = op;
        }
    }

    public static class ConditionOp extends Op {
        Op condition;
        Op no;
        int refNumber;
        Op yes;

        public ConditionOp(int i10, int i11, Op op, Op op2, Op op3) {
            super(i10);
            this.refNumber = i11;
            this.condition = op;
            this.yes = op2;
            this.no = op3;
        }
    }

    public static class ModifierOp extends ChildOp {

        /* JADX INFO: renamed from: v1, reason: collision with root package name */
        int f27299v1;
        int v2;

        public ModifierOp(int i10, int i11, int i12) {
            super(i10);
            this.f27299v1 = i11;
            this.v2 = i12;
        }

        @Override // org.apache.xmlbeans.impl.regex.Op
        public int getData() {
            return this.f27299v1;
        }

        @Override // org.apache.xmlbeans.impl.regex.Op
        public int getData2() {
            return this.v2;
        }
    }

    public static class RangeOp extends Op {
        Token tok;

        public RangeOp(int i10, Token token) {
            super(i10);
            this.tok = token;
        }

        @Override // org.apache.xmlbeans.impl.regex.Op
        public RangeToken getToken() {
            return (RangeToken) this.tok;
        }
    }

    public static class StringOp extends Op {
        String string;

        public StringOp(int i10, String str) {
            super(i10);
            this.string = str;
        }

        @Override // org.apache.xmlbeans.impl.regex.Op
        public String getString() {
            return this.string;
        }
    }

    public static class UnionOp extends Op {
        Vector branches;

        public UnionOp(int i10, int i11) {
            super(i10);
            this.branches = new Vector(i11);
        }

        public void addElement(Op op) {
            this.branches.addElement(op);
        }

        @Override // org.apache.xmlbeans.impl.regex.Op
        public Op elementAt(int i10) {
            return (Op) this.branches.elementAt(i10);
        }

        @Override // org.apache.xmlbeans.impl.regex.Op
        public int size() {
            return this.branches.size();
        }
    }

    public Op(int i10) {
        this.type = i10;
    }

    public static CharOp createAnchor(int i10) {
        return new CharOp(5, i10);
    }

    public static CharOp createBackReference(int i10) {
        return new CharOp(16, i10);
    }

    public static CharOp createCapture(int i10, Op op) {
        CharOp charOp = new CharOp(15, i10);
        charOp.next = op;
        return charOp;
    }

    public static CharOp createChar(int i10) {
        return new CharOp(1, i10);
    }

    public static ChildOp createClosure(int i10) {
        return new ModifierOp(7, i10, -1);
    }

    public static ConditionOp createCondition(Op op, int i10, Op op2, Op op3, Op op4) {
        ConditionOp conditionOp = new ConditionOp(26, i10, op2, op3, op4);
        conditionOp.next = op;
        return conditionOp;
    }

    public static Op createDot() {
        return new Op(0);
    }

    public static ChildOp createIndependent(Op op, Op op2) {
        ChildOp childOp = new ChildOp(24);
        childOp.setChild(op2);
        childOp.next = op;
        return childOp;
    }

    public static ChildOp createLook(int i10, Op op, Op op2) {
        ChildOp childOp = new ChildOp(i10);
        childOp.setChild(op2);
        childOp.next = op;
        return childOp;
    }

    public static ModifierOp createModifier(Op op, Op op2, int i10, int i11) {
        ModifierOp modifierOp = new ModifierOp(25, i10, i11);
        modifierOp.setChild(op2);
        modifierOp.next = op;
        return modifierOp;
    }

    public static ChildOp createNonGreedyClosure() {
        return new ChildOp(8);
    }

    public static ChildOp createQuestion(boolean z4) {
        return new ChildOp(z4 ? 10 : 9);
    }

    public static RangeOp createRange(Token token) {
        return new RangeOp(3, token);
    }

    public static StringOp createString(String str) {
        return new StringOp(6, str);
    }

    public static UnionOp createUnion(int i10) {
        return new UnionOp(11, i10);
    }

    public Op elementAt(int i10) {
        StringBuffer stringBuffer = new StringBuffer("Internal Error: type=");
        stringBuffer.append(this.type);
        throw new RuntimeException(stringBuffer.toString());
    }

    public Op getChild() {
        StringBuffer stringBuffer = new StringBuffer("Internal Error: type=");
        stringBuffer.append(this.type);
        throw new RuntimeException(stringBuffer.toString());
    }

    public int getData() {
        StringBuffer stringBuffer = new StringBuffer("Internal Error: type=");
        stringBuffer.append(this.type);
        throw new RuntimeException(stringBuffer.toString());
    }

    public int getData2() {
        StringBuffer stringBuffer = new StringBuffer("Internal Error: type=");
        stringBuffer.append(this.type);
        throw new RuntimeException(stringBuffer.toString());
    }

    public String getString() {
        StringBuffer stringBuffer = new StringBuffer("Internal Error: type=");
        stringBuffer.append(this.type);
        throw new RuntimeException(stringBuffer.toString());
    }

    public RangeToken getToken() {
        StringBuffer stringBuffer = new StringBuffer("Internal Error: type=");
        stringBuffer.append(this.type);
        throw new RuntimeException(stringBuffer.toString());
    }

    public int size() {
        return 0;
    }
}

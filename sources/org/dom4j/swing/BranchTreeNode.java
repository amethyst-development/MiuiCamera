package org.dom4j.swing;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import javax.swing.tree.TreeNode;
import org.dom4j.Branch;
import org.dom4j.CharacterData;
import org.dom4j.Node;

/* JADX INFO: loaded from: classes7.dex */
public class BranchTreeNode extends LeafTreeNode {
    protected List children;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BranchTreeNode() {
    }

    @Override // org.dom4j.swing.LeafTreeNode
    public Enumeration children() {
        return new Enumeration() { // from class: org.dom4j.swing.BranchTreeNode.1
            private int index = -1;

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.index + 1 < BranchTreeNode.this.getChildCount();
            }

            @Override // java.util.Enumeration
            public Object nextElement() {
                BranchTreeNode branchTreeNode = BranchTreeNode.this;
                int i10 = this.index + 1;
                this.index = i10;
                return branchTreeNode.getChildAt(i10);
            }
        };
    }

    public List createChildList() {
        String text;
        Branch xmlBranch = getXmlBranch();
        int iNodeCount = xmlBranch.nodeCount();
        ArrayList arrayList = new ArrayList(iNodeCount);
        for (int i10 = 0; i10 < iNodeCount; i10++) {
            Node node = xmlBranch.node(i10);
            if (!(node instanceof CharacterData) || ((text = node.getText()) != null && text.trim().length() > 0)) {
                arrayList.add(createChildTreeNode(node));
            }
        }
        return arrayList;
    }

    public TreeNode createChildTreeNode(Node node) {
        return node instanceof Branch ? new BranchTreeNode(this, (Branch) node) : new LeafTreeNode(this, node);
    }

    @Override // org.dom4j.swing.LeafTreeNode
    public boolean getAllowsChildren() {
        return true;
    }

    @Override // org.dom4j.swing.LeafTreeNode
    public TreeNode getChildAt(int i10) {
        return (TreeNode) getChildList().get(i10);
    }

    @Override // org.dom4j.swing.LeafTreeNode
    public int getChildCount() {
        return getChildList().size();
    }

    public List getChildList() {
        if (this.children == null) {
            this.children = createChildList();
        }
        return this.children;
    }

    @Override // org.dom4j.swing.LeafTreeNode
    public int getIndex(TreeNode treeNode) {
        return getChildList().indexOf(treeNode);
    }

    public Branch getXmlBranch() {
        return (Branch) this.xmlNode;
    }

    @Override // org.dom4j.swing.LeafTreeNode
    public boolean isLeaf() {
        return getXmlBranch().nodeCount() <= 0;
    }

    @Override // org.dom4j.swing.LeafTreeNode
    public String toString() {
        return this.xmlNode.getName();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public BranchTreeNode(Branch branch) {
        super(branch);
    }

    public BranchTreeNode(TreeNode treeNode, Branch branch) {
        super(treeNode, branch);
    }
}

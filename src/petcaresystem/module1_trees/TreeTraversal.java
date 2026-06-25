package petcaresystem.module1_trees;

import java.util.ArrayList;
import petcaresystem.model.Pet;

class TraversalNode {
    int data;
    TraversalNode left, right;

    TraversalNode(int data) {
        this.data = data;
    }
}

public class TreeTraversal {

    TraversalNode root;

    void inorder(TraversalNode node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }

    void preorder(TraversalNode node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }

    void postorder(TraversalNode node) {
        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.data + " ");
        }
    }

    // Insert to make a simple BST for traversal demo
    TraversalNode insert(TraversalNode node, int val) {
        if (node == null) return new TraversalNode(val);
        if (val < node.data) node.left = insert(node.left, val);
        else if (val > node.data) node.right = insert(node.right, val);
        return node;
    }

    public void displayPetRecords(ArrayList<Pet> pets) {
        if (pets == null || pets.isEmpty()) {
            System.out.println("Tree Traversal: No pet data available.");
            return;
        }

        TreeTraversal tree = new TreeTraversal();
        for (Pet p : pets) {
            tree.root = tree.insert(tree.root, p.getPetId());
        }

        System.out.print("Inorder: ");
        tree.inorder(tree.root);

        System.out.print("\nPreorder: ");
        tree.preorder(tree.root);

        System.out.print("\nPostorder: ");
        tree.postorder(tree.root);
        System.out.println();
    }
}
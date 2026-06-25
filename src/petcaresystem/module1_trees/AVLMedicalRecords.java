package petcaresystem.module1_trees;

import java.util.ArrayList;
import petcaresystem.model.Pet;

class AVLNode {

    int petId;
    String petName;
    int height;

    AVLNode left, right;

    AVLNode(int petId, String petName) {
        this.petId = petId;
        this.petName = petName;
        height = 1;
    }
}

public class AVLMedicalRecords {

    AVLNode root;

    int height(AVLNode node) {
        return (node == null) ? 0 : node.height;
    }

    int getBalance(AVLNode node) {
        return (node == null) ? 0 :
                height(node.left) - height(node.right);
    }

    AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    AVLNode insert(AVLNode node, int id, String name) {
        if (node == null)
            return new AVLNode(id, name);

        if (id < node.petId)
            node.left = insert(node.left, id, name);
        else if (id > node.petId)
            node.right = insert(node.right, id, name);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        if (balance > 1 && id < node.left.petId)
            return rightRotate(node);

        if (balance < -1 && id > node.right.petId)
            return leftRotate(node);

        if (balance > 1 && id > node.left.petId) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 && id < node.right.petId) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    void inorder(AVLNode root) {
        if (root != null) {
            inorder(root.left);
            System.out.println("  " + root.petId + " - " + root.petName);
            inorder(root.right);
        }
    }

    public void searchMedicalRecords(ArrayList<Pet> pets) {
        if (pets == null || pets.isEmpty()) {
            System.out.println("AVL Medical Records: No medical records available.");
            return;
        }

        AVLMedicalRecords avl = new AVLMedicalRecords();

        for (Pet p : pets) {
            avl.root = avl.insert(avl.root, p.getPetId(), p.getPetName());
        }

        System.out.println("AVL Records (Balanced BST by ID):");
        avl.inorder(avl.root);
    }
}
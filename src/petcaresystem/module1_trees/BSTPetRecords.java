package petcaresystem.module1_trees;

import java.util.ArrayList;
import petcaresystem.model.Pet;

class BSTNode {
    int petId;
    String petName;
    BSTNode left, right;

    BSTNode(int petId, String petName) {
        this.petId = petId;
        this.petName = petName;
    }
}

public class BSTPetRecords {

    BSTNode root;

    BSTNode insert(BSTNode root, int id, String name) {
        if (root == null)
            return new BSTNode(id, name);
        if (id < root.petId)
            root.left = insert(root.left, id, name);
        else if (id > root.petId)
            root.right = insert(root.right, id, name);
        return root;
    }

    void inorder(BSTNode root) {
        if (root != null) {
            inorder(root.left);
            System.out.println("  Pet ID: " + root.petId + "  |  Pet Name: " + root.petName);
            inorder(root.right);
        }
    }

    BSTNode search(BSTNode root, int id) {
        if (root == null || root.petId == id)
            return root;
        if (id < root.petId)
            return search(root.left, id);
        return search(root.right, id);
    }

    public void searchPetRecords(ArrayList<Pet> pets) {

        if (pets == null || pets.isEmpty()) {
            System.out.println("BST Pet Records: No pet data available.");
            return;
        }

        BSTPetRecords bst = new BSTPetRecords();

        // Insert all real pets into BST
        for (Pet p : pets) {
            bst.root = bst.insert(bst.root, p.getPetId(), p.getPetName());
        }

        System.out.println("BST - Pet Records (sorted by ID):");
        bst.inorder(bst.root);

        // Search for the first pet as a demo
        int searchId = pets.get(0).getPetId();
        BSTNode result = bst.search(bst.root, searchId);
        if (result != null)
            System.out.println("BST Search - Pet ID " + searchId + " found: " + result.petName);
        else
            System.out.println("BST Search - Pet ID " + searchId + " not found.");
    }
}
package com.studyopedia;
import java.util.*;
import java.util.Scanner;
class Node<T> {
    T data;
    Node<T> left, right;

    Node(T data) {
        this.data = data;
    }
}

public class Done {
    static void preorder(Node<String> n) {
        if (n == null) return;
        System.out.print(n.data + " ");
        preorder(n.left);
        preorder(n.right);
    }

    static void inorder(Node<String> n) {
        if (n == null) return;
        inorder(n.left);
        System.out.print(n.data + " ");
        inorder(n.right);
    }

    static void postorder(Node<String> n) {
        if (n == null) return;
        postorder(n.left);
        postorder(n.right);
        System.out.print(n.data + " ");
    }

    static void bfs(Node<String> root) {
        if (root == null) return;
        Queue<Node<String>> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            Node<String> n = q.poll();
            System.out.print(n.data + " ");
            if (n.left != null) q.add(n.left);
            if (n.right != null) q.add(n.right);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("Tree is empty");
            sc.close();
            return;
        }

        String[] a = new String[n];
        for (int i = 0; i < n; i++)
            a[i] = sc.next();

        if (a[0].equalsIgnoreCase("null")) {
            System.out.println("Tree is empty");
            sc.close();
            return;
        }

        Node<String> root = new Node<>(a[0]);
        Queue<Node<String>> q = new LinkedList<>();
        q.add(root);
        int i = 1;

        while (!q.isEmpty() && i < n) {
            Node<String> cur = q.poll();

            if (cur == null) continue;

            if (i < n) {
                if (!a[i].equalsIgnoreCase("null"))
                    cur.left = new Node<>(a[i]);
                q.add(cur.left);
                i++;
            }

            if (i < n) {
                if (!a[i].equalsIgnoreCase("null"))
                    cur.right = new Node<>(a[i]);
                q.add(cur.right);
                i++;
            }
        }

        System.out.print("Preorder = ");
        preorder(root);
        System.out.println();

        System.out.print("Inorder = ");
        inorder(root);
        System.out.println();

        System.out.print("Postorder = ");
        postorder(root);
        System.out.println();

        System.out.print("Level Order = ");
        bfs(root);
        System.out.println();
        sc.close();
        System.out.println("~~~~~~~~~~~~~~~~~~~~");
        System.out.println("NAME:YUGASHREE R");
        System.out.println("REG NO:2117250020530");
        System.out.println("~~~~~~~~~~~~~~~~~~~~");
        sc.close();
        }
 
}

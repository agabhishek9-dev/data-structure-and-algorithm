# Types of Binary Trees

### 1. Full Binary Tree
Every node has either **0 or 2 children**. There are no nodes with only one child.

```text
      (A)
     /   \
   (B)   (C)
        /   \
      (D)   (E)
```

---

### 2. Perfect Binary Tree
All internal nodes have two children and all **leaf nodes are at the same level**.

```text
          (A)
       /       \
     (B)       (C)
    /   \     /   \
  (D)   (E) (F)   (G)
```

---

### 3. Complete Binary Tree -- will be covered in Heaps topic 
All levels are completely filled except possibly the last level, which is **filled from left to right**.

```text
          (A)
       /       \
     (B)       (C)
    /   \     /
  (D)   (E) (F)
```

---

### 4. Balanced Binary Tree
The height of the left and right subtrees of any node differs by **at most one**.

```text
      (A)
     /   \
   (B)   (C)
  /
(D)
```

---

### 5. Degenerate & Skewed Binary Trees 
### (Skew means eiter all left child or either sll right child) 
### (Degenerate means either left or right but only one child)
Every parent node has **only one child**. This makes the tree perform like a linked list.

**Right Skewed:**
```text
(A)
  \
  (B)
    \
    (C)
```

**Left Skewed:**
```text
   (A)
   /
 (B)
 /
(C)
```

**Degenerate:**
```text
(A)
  \
  (B)
  /
(C)
  \
  (D)

```

---

### 6. Binary Search Tree (BST)
A tree that follows the property: **Left Child Subtree (max vale) < Parent < Right Child Subtree (max value)**.

```This is BST
      (8)
     /   \
   (3)   (10)
  /   \      \
(1)   (6)    (14)
```

```This is NOT BST

          (40)
       /        \
     (20)       (60)
    /    \     /    \
(10)  (50) (30)  (70)
```


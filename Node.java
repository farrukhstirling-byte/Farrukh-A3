/**
 * A node in the BinaryTree. It contains a reference to a Student object
 * and references to the left and right Node objects that are below the node.
 */
public class Node {

    private Student studentData;   // The Student stored at this node
    private Node leftChild;        // The left child node
    private Node rightChild;       // The right child node

    /**
     * Constructor that initializes the node with a Student.
     *
     * @param student The Student object to store in this node
     */
    public Node(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Cannot create Node with null Student");
        }
        this.studentData = student;
    }

    /**
     * Set the left reference of this node.
     *
     * @param leftNode A reference to the new left node
     */
    public void setLeft(Node leftNode) {
        this.leftChild = leftNode;
    }

    /**
     * Set the right reference of this node.
     *
     * @param rightNode A reference to the new right node
     */
    public void setRight(Node rightNode) {
        this.rightChild = rightNode;
    }

    /**
     * Get the Student object stored in this node.
     *
     * @return The Student object
     */
    public Student getNodeObject() {
        return studentData;
    }

    /**
     * Get the name of the Student stored in this node.
     * Always returns a non-null string (falls back to registration number if name is missing).
     *
     * @return The Student's full name or registration number as string
     */
    public String getNodeObjectName() {
        if (studentData == null) {
            return "0"; // fallback numeric string
        }
        String name = studentData.getFullName();
        if (name == null || name.isEmpty()) {
            return String.valueOf(studentData.registrationNumber);
        }
        return name;
    }

    /**
     * Check if this node has a left child.
     *
     * @return true if left child exists, false otherwise
     */
    public boolean hasLeft() {
        return leftChild != null;
    }

    /**
     * Check if this node has a right child.
     *
     * @return true if right child exists, false otherwise
     */
    public boolean hasRight() {
        return rightChild != null;
    }

    /**
     * Get the left child node.
     *
     * @return The left child node
     */
    public Node left() {
        return leftChild;
    }

    /**
     * Get the right child node.
     *
     * @return The right child node
     */
    public Node right() {
        return rightChild;
    }

    /**
     * Compare this node with another node based on Student name.
     * Falls back to registration number if names are missing.
     *
     * @param otherNode The node to compare with
     * @return Comparison result (-, 0, +)
     */
    public int compareTo(Node otherNode) {
        if (otherNode == null) {
            return 1; // non-null nodes are considered greater
        }
        String thisName = this.getNodeObjectName();
        String otherName = otherNode.getNodeObjectName();
        return thisName.compareTo(otherName);
    }

    /**
     * String representation of the node.
     *
     * @return The Student's name or registration number
     */
    @Override
    public String toString() {
        return getNodeObjectName();
    }
}

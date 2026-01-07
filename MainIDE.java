import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.DefaultHighlighter;
import javax.swing.text.Highlighter;

// === BASIC DATA STRUCTURES & ALGORITHMS (for DS project) ===

// Simple dynamic array (wrapper around an Object[]) – shows array usage
class MyDynamicArray<T> {
    private Object[] data;
    private int size;

    public MyDynamicArray() {
        data = new Object[10];
        size = 0;
    }

    public void add(T value) {
        ensureCapacity(size + 1);
        data[size++] = value;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        return (T) data[index];
    }

    public int size() {
        return size;
    }

    private void ensureCapacity(int needed) {
        if (needed <= data.length) return;
        Object[] newData = new Object[data.length * 2];
        System.arraycopy(data, 0, newData, 0, data.length);
        data = newData;
    }
}

// Singly linked list
class MyLinkedList<T> {
    private static class Node<T> {
        T value;
        Node<T> next;
        Node(T v) { value = v; }
    }

    private Node<T> head;

    public void addFirst(T value) {
        Node<T> n = new Node<>(value);
        n.next = head;
        head = n;
    }

    public void addLast(T value) {
        Node<T> n = new Node<>(value);
        if (head == null) {
            head = n;
            return;
        }
        Node<T> cur = head;
        while (cur.next != null) cur = cur.next;
        cur.next = n;
    }

    public List<T> toList() {
        List<T> list = new ArrayList<>();
        Node<T> cur = head;
        while (cur != null) {
            list.add(cur.value);
            cur = cur.next;
        }
        return list;
    }
}

// Simple generic stack implementation using an array (dynamic) – LIFO behavior
class MyStack<T> {
    private Object[] data;
    private int top;

    public MyStack() {
        data = new Object[10];
        top = -1;
    }

    public void push(T value) {
        if (top + 1 == data.length) {
            Object[] newData = new Object[data.length * 2];
            System.arraycopy(data, 0, newData, 0, data.length);
            data = newData;
        }
        data[++top] = value;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            return null;
        }
        T value = (T) data[top];
        data[top] = null;
        top--;
        return value;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void clear() {
        for (int i = 0; i <= top; i++) {
            data[i] = null;
        }
        top = -1;
    }
}

// Queue using circular array
class MyQueue<T> {
    private Object[] data;
    private int head = 0, tail = 0, size = 0;

    public MyQueue() {
        data = new Object[10];
    }

    public void enqueue(T value) {
        ensureCapacity(size + 1);
        data[tail] = value;
        tail = (tail + 1) % data.length;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) return null;
        T value = (T) data[head];
        data[head] = null;
        head = (head + 1) % data.length;
        size--;
        return value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void ensureCapacity(int needed) {
        if (needed <= data.length) return;
        Object[] newData = new Object[data.length * 2];
        for (int i = 0; i < size; i++) {
            newData[i] = data[(head + i) % data.length];
        }
        head = 0;
        tail = size;
        data = newData;
    }
}

// Min-heap for integers
class MyMinHeap {
    private int[] heap;
    private int size;

    public MyMinHeap() {
        heap = new int[16];
        size = 0;
    }

    public void insert(int value) {
        if (size == heap.length) {
            int[] newHeap = new int[heap.length * 2];
            System.arraycopy(heap, 0, newHeap, 0, heap.length);
            heap = newHeap;
        }
        heap[size] = value;
        siftUp(size);
        size++;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int extractMin() {
        if (size == 0) return Integer.MIN_VALUE;
        int min = heap[0];
        heap[0] = heap[size - 1];
        size--;
        siftDown(0);
        return min;
    }

    private void siftUp(int idx) {
        while (idx > 0) {
            int parent = (idx - 1) / 2;
            if (heap[parent] <= heap[idx]) break;
            int tmp = heap[parent];
            heap[parent] = heap[idx];
            heap[idx] = tmp;
            idx = parent;
        }
    }

    private void siftDown(int idx) {
        while (true) {
            int left = 2 * idx + 1;
            int right = 2 * idx + 2;
            int smallest = idx;
            if (left < size && heap[left] < heap[smallest]) smallest = left;
            if (right < size && heap[right] < heap[smallest]) smallest = right;
            if (smallest == idx) break;
            int tmp = heap[idx];
            heap[idx] = heap[smallest];
            heap[smallest] = tmp;
            idx = smallest;
        }
    }
}

// Binary Search Tree
class MyBST<T extends Comparable<T>> {
    static class Node<T> {
        T key;
        Node<T> left, right;
        Node(T k) { key = k; }
    }

    Node<T> root;

    public void insert(T key) {
        root = insertRec(root, key);
    }

    private Node<T> insertRec(Node<T> node, T key) {
        if (node == null) return new Node<>(key);
        int cmp = key.compareTo(node.key);
        if (cmp < 0) node.left = insertRec(node.left, key);
        else if (cmp > 0) node.right = insertRec(node.right, key);
        return node;
    }

    public void inOrder(List<T> out) {
        inOrderRec(root, out);
    }

    private void inOrderRec(Node<T> node, List<T> out) {
        if (node == null) return;
        inOrderRec(node.left, out);
        out.add(node.key);
        inOrderRec(node.right, out);
    }
}

// AVL Tree (self-balancing BST) – simplified
class MyAVL<T extends Comparable<T>> {
    static class Node<T> {
        T key;
        Node<T> left, right;
        int height;
        Node(T k) { key = k; height = 1; }
    }

    private Node<T> root;

    public void insert(T key) {
        root = insertRec(root, key);
    }

    private int height(Node<T> n) {
        return n == null ? 0 : n.height;
    }

    private int getBalance(Node<T> n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    private Node<T> rightRotate(Node<T> y) {
        Node<T> x = y.left;
        Node<T> T2 = x.right;
        x.right = y;
        y.left = T2;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        return x;
    }

    private Node<T> leftRotate(Node<T> x) {
        Node<T> y = x.right;
        Node<T> T2 = y.left;
        y.left = x;
        x.right = T2;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        return y;
    }

    private Node<T> insertRec(Node<T> node, T key) {
        if (node == null) return new Node<>(key);
        int cmp = key.compareTo(node.key);
        if (cmp < 0) node.left = insertRec(node.left, key);
        else if (cmp > 0) node.right = insertRec(node.right, key);
        else return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);

        // Left Left
        if (balance > 1 && key.compareTo(node.left.key) < 0)
            return rightRotate(node);
        // Right Right
        if (balance < -1 && key.compareTo(node.right.key) > 0)
            return leftRotate(node);
        // Left Right
        if (balance > 1 && key.compareTo(node.left.key) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        // Right Left
        if (balance < -1 && key.compareTo(node.right.key) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        return node;
    }

    public void inOrder(List<T> out) {
        inOrderRec(root, out);
    }

    private void inOrderRec(Node<T> node, List<T> out) {
        if (node == null) return;
        inOrderRec(node.left, out);
        out.add(node.key);
        inOrderRec(node.right, out);
    }
}

// Hash table with separate chaining (using our MyLinkedList)
class MyHashTable<K, V> {
    private static class Entry<K, V> {
        K key;
        V value;
        Entry(K k, V v) { key = k; value = v; }
    }

    private MyLinkedList<Entry<K, V>>[] table;

    @SuppressWarnings("unchecked")
    public MyHashTable(int capacity) {
        table = new MyLinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            table[i] = new MyLinkedList<>();
        }
    }

    private int index(K key) {
        return (key.hashCode() & 0x7fffffff) % table.length;
    }

    public void put(K key, V value) {
        int idx = index(key);
        // naive: just add, ignoring duplicates for simplicity
        table[idx].addLast(new Entry<>(key, value));
    }

    public List<Entry<K, V>> entries() {
        List<Entry<K, V>> all = new ArrayList<>();
        for (MyLinkedList<Entry<K, V>> bucket : table) {
            all.addAll(bucket.toList());
        }
        return all;
    }
}

// Sorting algorithms (for int arrays)
class SortingAlgorithms {
    public static void mergeSort(int[] arr) {
        if (arr.length < 2) return;
        mergeSort(arr, 0, arr.length - 1);
    }

    private static void mergeSort(int[] arr, int l, int r) {
        if (l >= r) return;
        int m = (l + r) / 2;
        mergeSort(arr, l, m);
        mergeSort(arr, m + 1, r);
        merge(arr, l, m, r);
    }

    private static void merge(int[] arr, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        int[] L = new int[n1];
        int[] R = new int[n2];
        System.arraycopy(arr, l, L, 0, n1);
        System.arraycopy(arr, m + 1, R, 0, n2);
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void quickSort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low >= high) return;
        int pivot = arr[(low + high) / 2];
        int i = low, j = high;
        while (i <= j) {
            while (arr[i] < pivot) i++;
            while (arr[j] > pivot) j--;
            if (i <= j) {
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
                i++; j--;
            }
        }
        if (low < j) quickSort(arr, low, j);
        if (i < high) quickSort(arr, i, high);
    }

    public static void heapSort(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
        for (int i = n - 1; i > 0; i--) {
            int tmp = arr[0];
            arr[0] = arr[i];
            arr[i] = tmp;
            heapify(arr, i, 0);
        }
    }

    private static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int l = 2 * i + 1;
        int r = 2 * i + 2;
        if (l < n && arr[l] > arr[largest]) largest = l;
        if (r < n && arr[r] > arr[largest]) largest = r;
        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            heapify(arr, n, largest);
        }
    }

    // Radix sort for non-negative integers
    public static void radixSort(int[] arr) {
        int max = 0;
        for (int x : arr) if (x > max) max = x;
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countSort(arr, exp);
        }
    }

    private static void countSort(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];
        for (int i = 0; i < n; i++) count[(arr[i] / exp) % 10]++;
        for (int i = 1; i < 10; i++) count[i] += count[i - 1];
        for (int i = n - 1; i >= 0; i--) {
            int idx = (arr[i] / exp) % 10;
            output[count[idx] - 1] = arr[i];
            count[idx]--;
        }
        System.arraycopy(output, 0, arr, 0, n);
    }
}

// Searching algorithms (for sorted int arrays)
class SearchingAlgorithms {
    public static int binarySearch(int[] arr, int target) {
        int l = 0, r = arr.length - 1;
        while (l <= r) {
            int m = (l + r) / 2;
            if (arr[m] == target) return m;
            if (arr[m] < target) l = m + 1;
            else r = m - 1;
        }
        return -1;
    }

    public static int interpolationSearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high && target >= arr[low] && target <= arr[high]) {
            if (low == high) {
                if (arr[low] == target) return low;
                return -1;
            }
            int pos = low + (int)((long)(high - low) * (target - arr[low]) / (arr[high] - arr[low]));
            if (arr[pos] == target) return pos;
            if (arr[pos] < target) low = pos + 1;
            else high = pos - 1;
        }
        return -1;
    }
}

// String search algorithms for "Find" feature
class StringSearchAlgorithms {
    // KMP search: returns first index or -1
    public static int kmpSearch(String text, String pattern) {
        if (pattern.isEmpty()) return 0;
        int[] lps = buildLps(pattern);
        int i = 0, j = 0;
        while (i < text.length()) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++; j++;
                if (j == pattern.length()) return i - j;
            } else {
                if (j != 0) j = lps[j - 1];
                else i++;
            }
        }
        return -1;
    }

    // KMP search: find all occurrences, returns list of indices
    public static java.util.List<Integer> kmpSearchAll(String text, String pattern) {
        java.util.List<Integer> results = new java.util.ArrayList<>();
        if (pattern.isEmpty()) {
            results.add(0);
            return results;
        }
        int[] lps = buildLps(pattern);
        int i = 0, j = 0;
        while (i < text.length()) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++; j++;
                if (j == pattern.length()) {
                    results.add(i - j);
                    j = lps[j - 1]; // continue searching for more matches
                }
            } else {
                if (j != 0) j = lps[j - 1];
                else i++;
            }
        }
        return results;
    }

    private static int[] buildLps(String pat) {
        int[] lps = new int[pat.length()];
        int len = 0;
        int i = 1;
        while (i < pat.length()) {
            if (pat.charAt(i) == pat.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    // Rabin-Karp (simple version)
    public static int rabinKarp(String text, String pattern) {
        int n = text.length(), m = pattern.length();
        if (m == 0) return 0;
        int prime = 101;
        long patHash = 0, txtHash = 0, power = 1;
        for (int i = 0; i < m; i++) {
            patHash = patHash * prime + pattern.charAt(i);
            txtHash = txtHash * prime + text.charAt(i);
            if (i < m - 1) power *= prime;
        }
        for (int i = 0; i <= n - m; i++) {
            if (patHash == txtHash) {
                if (text.regionMatches(i, pattern, 0, m)) return i;
            }
            if (i < n - m) {
                txtHash = (txtHash - text.charAt(i) * power) * prime + text.charAt(i + 1);
            }
        }
        return -1;
    }

    // Very basic Boyer-Moore (bad-character rule only)
    public static int boyerMoore(String text, String pattern) {
        int n = text.length(), m = pattern.length();
        if (m == 0) return 0;
        int[] bad = new int[256];
        for (int i = 0; i < 256; i++) bad[i] = -1;
        for (int i = 0; i < m; i++) bad[pattern.charAt(i)] = i;

        int s = 0; // shift
        while (s <= n - m) {
            int j = m - 1;
            while (j >= 0 && pattern.charAt(j) == text.charAt(s + j)) j--;
            if (j < 0) return s;
            int badIndex = bad[text.charAt(s + j)];
            s += Math.max(1, j - badIndex);
        }
        return -1;
    }
}

public class MainIDE {

    // --- Theme colors (maroon + off-white) ---
    private static final Color THEME_MAROON = new Color(128, 0, 32);
    private static final Color THEME_MAROON_DARK = new Color(90, 0, 24);
    private static final Color THEME_OFFWHITE = new Color(250, 244, 240);
    private static final Color THEME_OFFWHITE_DARK = new Color(40, 40, 40);

    public static void main(String[] args) {
        // Try a modern look and feel if available
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> new MainIDE().createAndShowGUI());
    }

    private JFrame frame;
    private JTextArea codeArea;
    private JLabel statusLabel;
    private JList<String> fileList;
    private DefaultListModel<String> fileListModel;
    private JComboBox<String> languageSelector;

    // === Data structures: Stacks for Undo / Redo ===
    private MyStack<String> undoStack = new MyStack<>();
    private MyStack<String> redoStack = new MyStack<>();
    private boolean isUndoOrRedo = false; // to avoid recording undo operations as new actions

    // === Search state for Find All feature ===
    private java.util.List<Integer> searchMatches = new java.util.ArrayList<>();
    private int currentSearchIndex = -1;
    private String currentSearchPattern = "";
    private boolean caseSensitive = false; // Case-insensitive by default
    private boolean isDarkMode = true; // Track current theme mode
    private java.util.List<Object> searchHighlights = new java.util.ArrayList<>(); // Store highlight objects to remove them later

    // === File management ===
    private java.util.Map<String, String> fileContents = new java.util.HashMap<>(); // filename -> content
    private String currentFileName = ""; // will be set when files are loaded

    // === Font size for zoom ===
    private int currentFontSize = 14; // Default font size

    // === NEW: Integrated Data Structures for Enhanced Features ===
    private MyDynamicArray<String> recentFiles = new MyDynamicArray<>(); // Recent files list
    private MyLinkedList<String> codeHistory = new MyLinkedList<>(); // Code change history
    private MyBST<String> fileIndex = new MyBST<>(); // Organized file index
    private MyQueue<String> taskQueue = new MyQueue<>(); // Background task queue
    private MyMinHeap errorPriorityQueue = new MyMinHeap(); // Error priority management
    private int nextTaskId = 1; // For generating unique task IDs

    private void createAndShowGUI() {
        frame = new JFrame("Mini IDE - DS Project");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 600); // Wider to accommodate left panel

        // Set application icon
        setApplicationIcon();

        // ---- Root panel with padding ----
        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(new EmptyBorder(5, 5, 5, 5));
        root.setBackground(THEME_OFFWHITE);
        frame.setContentPane(root);

        // ----- Menu bar -----
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(THEME_MAROON);
        menuBar.setForeground(Color.WHITE);

        JMenu fileMenu = new JMenu("File");

        // NEW: Recent Files menu using MyDynamicArray
        JMenu recentMenu = new JMenu("Recent Files");
        updateRecentFilesMenu(recentMenu);
        fileMenu.add(recentMenu);
        fileMenu.addSeparator();

        JMenuItem exitItem = new JMenuItem("Exit");
        fileMenu.add(exitItem);

        JMenu viewMenu = new JMenu("View");
        JCheckBoxMenuItem darkModeItem = new JCheckBoxMenuItem("Dark mode");
        // Default: dark mode ON at startup
        darkModeItem.setSelected(true);
        viewMenu.add(darkModeItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem helpItem = new JMenuItem("Show Help");
        helpMenu.add(helpItem);

        menuBar.add(fileMenu);
        menuBar.add(viewMenu);
        menuBar.add(helpMenu);

        frame.setJMenuBar(menuBar);

        // ----- Top: toolbar -----
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
        toolBar.setBackground(THEME_MAROON_DARK);

        // Language selector dropdown
        String[] languages = {"Java", "C", "C++", "Text"};
        languageSelector = new JComboBox<>(languages);
        languageSelector.setSelectedIndex(0); // Default to Java
        languageSelector.setBackground(Color.WHITE);
        languageSelector.setForeground(Color.BLACK);
        languageSelector.setMaximumSize(new Dimension(100, 30));
        languageSelector.setToolTipText("Select programming language");

        JButton runButton = new JButton("▶ Run");
        JButton undoButton = new JButton("⤺ Undo");
        JButton redoButton = new JButton("⤻ Redo");
        JButton searchButton = new JButton("🔍 Find");
        JButton clearButton = new JButton("🧹 Clear");
        JButton zoomInButton = new JButton("🔍+ Zoom In");
        JButton zoomOutButton = new JButton("🔍- Zoom Out");

        // NEW: Data Structure Feature Buttons
        JButton historyButton = new JButton("📝 History");
        JButton indexButton = new JButton("📁 Index");
        JButton tasksButton = new JButton("⚙️ Tasks");

        JButton helpButton = new JButton("❓ Help");

        JButton[] toolbarButtons = { runButton, undoButton, redoButton, searchButton, clearButton,
                                   historyButton, indexButton, tasksButton, zoomInButton, zoomOutButton, helpButton };
        for (JButton b : toolbarButtons) {
            b.setBackground(THEME_MAROON);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
        }

        toolBar.add(languageSelector);
        toolBar.addSeparator();
        toolBar.add(runButton);
        toolBar.add(undoButton);
        toolBar.add(redoButton);
        toolBar.add(searchButton);
        toolBar.add(clearButton);
        toolBar.addSeparator();
        toolBar.add(historyButton);
        toolBar.add(indexButton);
        toolBar.add(tasksButton);
        toolBar.addSeparator();
        toolBar.add(zoomInButton);
        toolBar.add(zoomOutButton);
        toolBar.addSeparator();
        toolBar.add(helpButton);

        root.add(toolBar, BorderLayout.NORTH);

        // ----- Left: File panel -----
        JPanel leftPanel = createFilePanel();
        root.add(leftPanel, BorderLayout.WEST);

        // ----- Center: code area -----
        codeArea = new JTextArea();
        codeArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        codeArea.setTabSize(4);
        codeArea.setMargin(new Insets(8, 10, 8, 10));
        codeArea.setBackground(THEME_OFFWHITE);
        codeArea.setForeground(Color.DARK_GRAY);
        codeArea.setSelectionColor(new Color(200, 160, 180));
        codeArea.setSelectedTextColor(Color.BLACK);

        // Keyboard shortcuts: Ctrl+Z (Undo), Ctrl+Y (Redo), F11 (Run), Ctrl+Plus (Zoom In), Ctrl+Minus (Zoom Out)
        InputMap im = codeArea.getInputMap(JComponent.WHEN_FOCUSED);
        ActionMap am = codeArea.getActionMap();
        im.put(KeyStroke.getKeyStroke("control Z"), "customUndo");
        im.put(KeyStroke.getKeyStroke("control Y"), "customRedo");
        im.put(KeyStroke.getKeyStroke("F11"), "customRun");
        im.put(KeyStroke.getKeyStroke("control EQUALS"), "zoomIn"); // Ctrl+Plus
        im.put(KeyStroke.getKeyStroke("control PLUS"), "zoomIn");
        im.put(KeyStroke.getKeyStroke("control MINUS"), "zoomOut"); // Ctrl+Minus
        am.put("customUndo", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onUndoClicked();
            }
        });
        am.put("customRedo", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onRedoClicked();
            }
        });
        am.put("customRun", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onRunClicked();
            }
        });
        am.put("zoomIn", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                zoomIn();
            }
        });
        am.put("zoomOut", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                zoomOut();
            }
        });

        JScrollPane scrollPane = new JScrollPane(
                codeArea,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));

        root.add(scrollPane, BorderLayout.CENTER);

        // ----- Bottom: status bar -----
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBorder(new EmptyBorder(3, 5, 3, 5));
        statusBar.setBackground(THEME_MAROON_DARK);
        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        statusLabel.setForeground(Color.WHITE);
        statusBar.add(statusLabel, BorderLayout.WEST);
        root.add(statusBar, BorderLayout.SOUTH);

        // ----- Actions -----
        runButton.addActionListener(e -> onRunClicked());
        undoButton.addActionListener(e -> onUndoClicked());
        redoButton.addActionListener(e -> onRedoClicked());
        clearButton.addActionListener(e -> {
            pushUndoState(); // allow undoing a clear
            codeArea.setText("");
            updateStatus("Cleared editor");
        });

        // NEW: Action listeners for data structure features
        historyButton.addActionListener(e -> showCodeHistory());
        indexButton.addActionListener(e -> showFileIndex());
        tasksButton.addActionListener(e -> showTaskStatus());

        helpButton.addActionListener(e -> onHelpClicked());
        searchButton.addActionListener(e -> onFindClicked());
        zoomInButton.addActionListener(e -> zoomIn());
        zoomOutButton.addActionListener(e -> zoomOut());

        exitItem.addActionListener(e -> frame.dispose());
        helpItem.addActionListener(e -> onHelpClicked());

        darkModeItem.addActionListener(e -> applyTheme(darkModeItem.isSelected()));

        // Load workspace files from disk
        loadWorkspaceFiles();

        // Record changes for undo/redo
        attachUndoRedoListener();

        // Add window closing listener to save all files
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                saveAllFiles();
            }
        });

        // Show the window
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Start with current menu choice (default: dark mode on)
        applyTheme(darkModeItem.isSelected());
    }

    // Create the left file panel
    private JPanel createFilePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(200, 0));
        panel.setBackground(new Color(240, 240, 240));
        panel.setBorder(BorderFactory.createTitledBorder("Files"));

        // File list
        fileListModel = new DefaultListModel<>();
        fileListModel.addElement(currentFileName);
        fileList = new JList<>(fileListModel);
        fileList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        fileList.setSelectedIndex(0);
        fileList.setBackground(Color.WHITE);
        fileList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                onFileSelected();
            }
        });

        JScrollPane listScroll = new JScrollPane(fileList);
        panel.add(listScroll, BorderLayout.CENTER);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        buttonPanel.setBorder(new EmptyBorder(5, 5, 5, 5));

        JButton newFileBtn = new JButton("New File");
        JButton renameBtn = new JButton("Rename");
        JButton deleteBtn = new JButton("Delete");
        JButton runFileBtn = new JButton("Run File");

        // Style buttons
        JButton[] buttons = {newFileBtn, renameBtn, deleteBtn, runFileBtn};
        for (JButton btn : buttons) {
            btn.setBackground(THEME_MAROON);
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
        }

        newFileBtn.addActionListener(e -> createNewFile());
        renameBtn.addActionListener(e -> renameFile());
        deleteBtn.addActionListener(e -> deleteFile());
        runFileBtn.addActionListener(e -> runSelectedFile());

        buttonPanel.add(newFileBtn);
        buttonPanel.add(renameBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(runFileBtn);

        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    // File management methods
    private void createNewFile() {
        String name = JOptionPane.showInputDialog(frame, "Enter file name with extension (e.g., Main.java, program.c, code.cpp, notes.txt):", "New File", JOptionPane.QUESTION_MESSAGE);
        if (name != null && !name.trim().isEmpty()) {
            name = name.trim();
            if (fileContents.containsKey(name)) {
                JOptionPane.showMessageDialog(frame, "File already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String template = getTemplateForFile(name);
            fileContents.put(name, template);
            fileListModel.addElement(name);
            fileList.setSelectedValue(name, true);
            currentFileName = name;
            codeArea.setText(template);

            // NEW: Add to BST index and recent files
            fileIndex.insert(name);
            addToRecentFiles(name);

            // NEW: Add task to queue
            taskQueue.enqueue("FILE_CREATED:" + name);
            processNextTask();

            // Save to disk immediately
            saveFileToDisk(name, template);
            saveMetadata();
            updateStatus("Created: " + name);
        }
    }

    private void renameFile() {
        String selected = fileList.getSelectedValue();
        if (selected == null) return;

        String newName = JOptionPane.showInputDialog(frame, "Enter new name with extension:", "Rename", JOptionPane.QUESTION_MESSAGE);
        if (newName != null && !newName.trim().isEmpty()) {
            newName = newName.trim();
            if (fileContents.containsKey(newName) && !newName.equals(selected)) {
                JOptionPane.showMessageDialog(frame, "File name already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String content = fileContents.remove(selected);
            fileContents.put(newName, content);
            int index = fileListModel.indexOf(selected);
            fileListModel.setElementAt(newName, index);
            if (currentFileName.equals(selected)) {
                currentFileName = newName;
            }
            fileList.setSelectedValue(newName, true);
            // Update disk: delete old file, save new file
            deleteFileFromDisk(selected);
            saveFileToDisk(newName, content);
            saveMetadata();
            updateStatus("Renamed: " + selected + " -> " + newName);
        }
    }

    private void deleteFile() {
        String selected = fileList.getSelectedValue();
        if (selected == null) return;

        int confirm = JOptionPane.showConfirmDialog(frame, "Delete " + selected + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            fileContents.remove(selected);
            fileListModel.removeElement(selected);
            // Delete from disk
            deleteFileFromDisk(selected);

            // If this was the last file, clear the editor
            if (fileListModel.isEmpty()) {
                currentFileName = "";
                codeArea.setText("");
                updateStatus("Deleted: " + selected + " (workspace empty)");
            } else if (currentFileName.equals(selected)) {
                // Switch to first available file
                currentFileName = fileListModel.getElementAt(0);
                fileList.setSelectedIndex(0);
                codeArea.setText(fileContents.get(currentFileName));
                saveMetadata();
                updateStatus("Deleted: " + selected);
            } else {
                updateStatus("Deleted: " + selected);
            }
        }
    }

    private void onFileSelected() {
        String selected = fileList.getSelectedValue();
        if (selected != null && !selected.equals(currentFileName)) {
            // Save current file content to memory and disk
            String currentContent = codeArea.getText();
            fileContents.put(currentFileName, currentContent);
            saveFileToDisk(currentFileName, currentContent);
            // Load selected file
            currentFileName = selected;
            codeArea.setText(fileContents.getOrDefault(selected, ""));

            // NEW: Add to recent files and BST index
            addToRecentFiles(selected);
            fileIndex.insert(selected);

            // NEW: Add task to queue
            taskQueue.enqueue("FILE_OPENED:" + selected);
            processNextTask();

            saveMetadata();
            updateStatus("Opened: " + selected);
        }
    }

    private void runSelectedFile() {
        // Save current file
        fileContents.put(currentFileName, codeArea.getText());

        // Get the selected file from the list
        String selected = fileList.getSelectedValue();
        String selectedLanguage = (String) languageSelector.getSelectedItem();
        if (selected != null) {
            runSingleFile(selected, selectedLanguage);
        } else {
            // Fallback to current file
            runSingleFile(currentFileName, selectedLanguage);
        }
    }

    // Simple theming: light / dark mode
    private void applyTheme(boolean dark) {
        if (dark) {
            codeArea.setBackground(THEME_OFFWHITE_DARK);
            codeArea.setForeground(new Color(230, 230, 230));
            codeArea.setCaretColor(Color.WHITE);
        } else {
            codeArea.setBackground(THEME_OFFWHITE);
            codeArea.setForeground(Color.DARK_GRAY);
            codeArea.setCaretColor(Color.BLACK);
        }
        updateStatus(dark ? "Dark mode enabled" : "Light mode enabled");
    }

    private void updateStatus(String text) {
        if (statusLabel != null) {
            statusLabel.setText(text);
        }
    }

    // Manually push the current editor state to the undo stack
    // (used by buttons like New and Clear)
    private void pushUndoState() {
        String current = codeArea.getText();
        undoStack.push(current);
        // Clearing redo history because we created a new branch of edits
        redoStack.clear();
    }

    // Listen to document changes and push previous state to undo stack
    private void attachUndoRedoListener() {
        // Start with the initial template in the undo history
        undoStack.push(codeArea.getText());

        codeArea.getDocument().addDocumentListener(new DocumentListener() {
            private String lastText = codeArea.getText(); // Initialize with current template

            @Override
            public void insertUpdate(DocumentEvent e) {
                handleChange();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                handleChange();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                // Not used for plain text components
            }

            private void handleChange() {
                if (isUndoOrRedo) {
                    return; // do not record states when performing undo/redo
                }
                String current = codeArea.getText();
                // Only push if text actually changed
                if (!current.equals(lastText)) {
                    undoStack.push(lastText);
                    // Any new change clears the redo history
                    redoStack.clear();

                    // NEW: Track code changes in LinkedList history
                    if (lastText.trim().length() > 0) {
                        codeHistory.addFirst("[" + java.time.LocalTime.now() + "] " +
                            lastText.substring(0, Math.min(50, lastText.length())) + "...");
                    }

                    lastText = current;
                }
            }
        });
    }

    private void onRunClicked() {
        // Save current file content
        fileContents.put(currentFileName, codeArea.getText());

        // Run only the current file with selected language
        String selectedLanguage = (String) languageSelector.getSelectedItem();
        runSingleFile(currentFileName, selectedLanguage);
    }

    // Run a single file with specified language
    private void runSingleFile(String fileName, String language) {
        String content = fileContents.get(fileName);
        if (content == null) {
            updateStatus("File not found: " + fileName);
            return;
        }

        if ("Text".equals(language)) {
            JOptionPane.showMessageDialog(frame, "Text files cannot be compiled or executed.", "Info", JOptionPane.INFORMATION_MESSAGE);
            updateStatus("Text files are not executable");
            return;
        }

        switch (language) {
            case "Java":
                runJavaFile(fileName, content);
                break;
            case "C":
                runCFile(fileName, content);
                break;
            case "C++":
                runCppFile(fileName, content);
                break;
            default:
                updateStatus("Unsupported language: " + language);
        }
    }

    // Extract code content from a file, removing class and main method declarations
    private String extractCodeContent(String content) {
        String processed = content.trim();
        if (processed.isEmpty()) return "";

        // Try to extract content from inside main method first
        int mainStart = processed.indexOf("public static void main");
        if (mainStart != -1) {
            // Find the opening brace of main method
            int mainBraceStart = processed.indexOf("{", mainStart);
            if (mainBraceStart != -1) {
                // Find matching closing brace for main method
                int braceCount = 1;
                int pos = mainBraceStart + 1;
                while (pos < processed.length() && braceCount > 0) {
                    char c = processed.charAt(pos);
                    if (c == '{') braceCount++;
                    else if (c == '}') braceCount--;
                    pos++;
                }
                if (braceCount == 0) {
                    // Extract content inside main method
                    String mainContent = processed.substring(mainBraceStart + 1, pos - 1).trim();
                    // Clean up: remove any class or main declarations that might be nested
                    mainContent = cleanCode(mainContent);
                    return mainContent;
                }
            }
        }

        // If no main method, try to extract from class
        int classStart = processed.indexOf("public class ");
        if (classStart == -1) classStart = processed.indexOf("class ");
        if (classStart != -1) {
            int classBraceStart = processed.indexOf("{", classStart);
            if (classBraceStart != -1) {
                // Find matching closing brace for class
                int braceCount = 1;
                int pos = classBraceStart + 1;
                while (pos < processed.length() && braceCount > 0) {
                    char c = processed.charAt(pos);
                    if (c == '{') braceCount++;
                    else if (c == '}') braceCount--;
                    pos++;
                }
                if (braceCount == 0) {
                    String classContent = processed.substring(classBraceStart + 1, pos - 1).trim();
                    // Remove main method if present, then clean
                    classContent = removeMainMethod(classContent);
                    classContent = cleanCode(classContent);
                    return classContent;
                }
            }
        }

        // Fallback: just clean the code directly
        return cleanCode(processed);
    }

    // Remove main method declaration and its body
    private String removeMainMethod(String code) {
        int mainStart = code.indexOf("public static void main");
        if (mainStart == -1) return code;

        int mainBraceStart = code.indexOf("{", mainStart);
        if (mainBraceStart == -1) return code;

        int braceCount = 1;
        int pos = mainBraceStart + 1;
        while (pos < code.length() && braceCount > 0) {
            char c = code.charAt(pos);
            if (c == '{') braceCount++;
            else if (c == '}') braceCount--;
            pos++;
        }

        if (braceCount == 0) {
            // Remove from mainStart to pos
            return (code.substring(0, mainStart) + code.substring(pos)).trim();
        }
        return code;
    }

    // Clean code: remove any remaining class/main declarations
    private String cleanCode(String code) {
        if (code.isEmpty()) return "";
        String result = code;
        // Remove lines that are class or main declarations
        String[] lines = result.split("\n");
        StringBuilder cleaned = new StringBuilder();
        for (String line : lines) {
            String trimmed = line.trim();
            if (!trimmed.matches(".*\\b(public\\s+)?class\\s+\\w+.*") &&
                !trimmed.matches(".*public\\s+static\\s+void\\s+main.*") &&
                !trimmed.equals("}") && !trimmed.equals("{")) {
                cleaned.append(line).append("\n");
            }
        }
        return cleaned.toString().trim();
    }

    // Compile and run the user's Java code as UserProgram.java and show output/errors
    private void runUserProgram(String code) {
        try {
            // Check if code already has "public class UserProgram" - if not, wrap it
            String finalCode = code.trim();
            if (!finalCode.contains("public class UserProgram")) {
                // Auto-wrap: wrap the entire code in UserProgram class with main method
                // Indent each line of user code by 8 spaces (2 levels: class + method)
                String indentedCode = finalCode.replaceAll("(?m)^", "        ");
                finalCode = "public class UserProgram {\n" +
                           "    public static void main(String[] args) {\n" +
                           indentedCode + "\n" +
                           "    }\n" +
                           "}";
            }

            // 1) Write code to a file named UserProgram.java
            File sourceFile = new File("UserProgram.java");
            try (FileWriter writer = new FileWriter(sourceFile)) {
                writer.write(finalCode);
            }

            // 2) Compile using javac
            ProcessBuilder compilePb = new ProcessBuilder("javac", sourceFile.getName());
            compilePb.redirectErrorStream(true);
            Process compileProcess = compilePb.start();
            String compileOutput = readStream(compileProcess.getInputStream());
            int compileExit = compileProcess.waitFor();

            if (compileExit != 0) {
                // Compilation error
                showOutputDialog("Compilation Error", compileOutput);
                updateStatus("Run: compilation error");
                return;
            }

            // 3) Run using java UserProgram
            ProcessBuilder runPb = new ProcessBuilder("java", "UserProgram");
            runPb.redirectErrorStream(true);
            Process runProcess = runPb.start();
            String runOutput = readStream(runProcess.getInputStream());
            int runExit = runProcess.waitFor();

            String title = (runExit == 0) ? "Program Output" : "Program Output (exit code " + runExit + ")";
            if (runOutput.trim().isEmpty()) {
                runOutput = "[No output]";
            }
            showOutputDialog(title, runOutput);
            updateStatus("Run: finished (exit " + runExit + ")");
        } catch (IOException | InterruptedException ex) {
            showOutputDialog("Run Error", "Error while running program:\n" + ex.getMessage());
            updateStatus("Run: error");
        }
    }

    // Read all text from an InputStream
    private String readStream(InputStream in) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(in))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append(System.lineSeparator());
            }
        }
        return sb.toString();
    }

    // Show output/error in a scrollable window
    private void showOutputDialog(String title, String content) {
        JTextArea area = new JTextArea(content);
        area.setEditable(false);
        area.setFont(new Font("Consolas", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(area,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setPreferredSize(new Dimension(600, 400));

        JOptionPane.showMessageDialog(frame, scroll, title, JOptionPane.INFORMATION_MESSAGE);
    }

    // Get template code based on file extension
    private String getTemplateForFile(String fileName) {
        String extension = getFileExtension(fileName);
        switch (extension.toLowerCase()) {
            case "java":
                return "public class UserProgram {\n\n\n    public static void main(String[] args) {\n\n    }\n}";
            case "c":
                return "#include <stdio.h>\n\nint main() {\n\n    return 0;\n}";
            case "cpp":
            case "cxx":
            case "cc":
                return "#include <iostream>\nusing namespace std;\n\nint main() {\n\n    return 0;\n}";
            case "txt":
            default:
                return "";
        }
    }

    // Get file extension
    private String getFileExtension(String fileName) {
        int lastDot = fileName.lastIndexOf('.');
        if (lastDot > 0 && lastDot < fileName.length() - 1) {
            return fileName.substring(lastDot + 1);
        }
        return "";
    }

    // Run Java file
    private void runJavaFile(String fileName, String content) {
        // Extract only the code content, removing class and main method wrappers
        String processed = extractCodeContent(content);

        // Build UserProgram with the extracted code
        StringBuilder combinedCode = new StringBuilder();
        combinedCode.append("public class UserProgram {\n\n");
        combinedCode.append("    public static void main(String[] args) {\n");

        if (!processed.trim().isEmpty()) {
            // Indent the content
            String indented = processed.replaceAll("(?m)^", "        ");
            combinedCode.append(indented).append("\n");
        }

        combinedCode.append("    }\n");
        combinedCode.append("}\n");

        runUserProgram(combinedCode.toString());
    }

    // Run C file
    private void runCFile(String fileName, String content) {
        try {
            // Write code to a temporary C file
            File sourceFile = new File("temp_program.c");
            try (FileWriter writer = new FileWriter(sourceFile)) {
                writer.write(content);
            }

            // Compile using gcc
            ProcessBuilder compilePb = new ProcessBuilder("gcc", "temp_program.c", "-o", "temp_program.exe");
            compilePb.redirectErrorStream(true);
            Process compileProcess = compilePb.start();
            String compileOutput = readStream(compileProcess.getInputStream());
            int compileExit = compileProcess.waitFor();

            if (compileExit != 0) {
                showOutputDialog("Compilation Error", compileOutput);
                updateStatus("Run: compilation error");
                return;
            }

            // Run the compiled program
            ProcessBuilder runPb = new ProcessBuilder("temp_program.exe");
            runPb.redirectErrorStream(true);
            Process runProcess = runPb.start();
            String runOutput = readStream(runProcess.getInputStream());
            int runExit = runProcess.waitFor();

            String title = (runExit == 0) ? "Program Output" : "Program Output (exit code " + runExit + ")";
            if (runOutput.trim().isEmpty()) {
                runOutput = "[No output]";
            }
            showOutputDialog(title, runOutput);
            updateStatus("Run: finished (exit " + runExit + ")");

            // Clean up
            new File("temp_program.exe").delete();
        } catch (IOException | InterruptedException ex) {
            showOutputDialog("Run Error", "Error while running C program:\n" + ex.getMessage() + "\n\nMake sure GCC is installed and in your PATH.");
            updateStatus("Run: error");
        }
    }

    // Run C++ file
    private void runCppFile(String fileName, String content) {
        try {
            // Write code to a temporary C++ file
            File sourceFile = new File("temp_program.cpp");
            try (FileWriter writer = new FileWriter(sourceFile)) {
                writer.write(content);
            }

            // Compile using g++
            ProcessBuilder compilePb = new ProcessBuilder("g++", "temp_program.cpp", "-o", "temp_program.exe");
            compilePb.redirectErrorStream(true);
            Process compileProcess = compilePb.start();
            String compileOutput = readStream(compileProcess.getInputStream());
            int compileExit = compileProcess.waitFor();

            if (compileExit != 0) {
                showOutputDialog("Compilation Error", compileOutput);
                updateStatus("Run: compilation error");
                return;
            }

            // Run the compiled program
            ProcessBuilder runPb = new ProcessBuilder("temp_program.exe");
            runPb.redirectErrorStream(true);
            Process runProcess = runPb.start();
            String runOutput = readStream(runProcess.getInputStream());
            int runExit = runProcess.waitFor();

            String title = (runExit == 0) ? "Program Output" : "Program Output (exit code " + runExit + ")";
            if (runOutput.trim().isEmpty()) {
                runOutput = "[No output]";
            }
            showOutputDialog(title, runOutput);
            updateStatus("Run: finished (exit " + runExit + ")");

            // Clean up
            new File("temp_program.exe").delete();
        } catch (IOException | InterruptedException ex) {
            showOutputDialog("Run Error", "Error while running C++ program:\n" + ex.getMessage() + "\n\nMake sure G++ is installed and in your PATH.");
            updateStatus("Run: error");
        }
    }

    // === Undo / Redo using our custom stacks ===
    private void onUndoClicked() {
        if (undoStack.isEmpty()) {
            updateStatus("Undo: nothing to undo");
            return;
        }
        String current = codeArea.getText();
        String previous = undoStack.pop();
        redoStack.push(current);
        isUndoOrRedo = true;
        codeArea.setText(previous);
        isUndoOrRedo = false;
        updateStatus("Undo");
    }

    private void onRedoClicked() {
        if (redoStack.isEmpty()) {
            updateStatus("Redo: nothing to redo");
            return;
        }
        String current = codeArea.getText();
        String next = redoStack.pop();
        undoStack.push(current);
        isUndoOrRedo = true;
        codeArea.setText(next);
        isUndoOrRedo = false;
        updateStatus("Redo");
    }

    // === NEW: Recent Files Management using MyDynamicArray ===
    private void addToRecentFiles(String fileName) {
        // Remove if already exists to avoid duplicates
        for (int i = 0; i < recentFiles.size(); i++) {
            if (recentFiles.get(i).equals(fileName)) {
                // Move to front - create new array without this item
                MyDynamicArray<String> temp = new MyDynamicArray<>();
                temp.add(fileName);
                for (int j = 0; j < recentFiles.size(); j++) {
                    if (j != i) {
                        temp.add(recentFiles.get(j));
                    }
                }
                recentFiles = temp;
                return;
            }
        }

        // Add to front, keep max 10 recent files
        MyDynamicArray<String> temp = new MyDynamicArray<>();
        temp.add(fileName);
        for (int i = 0; i < Math.min(9, recentFiles.size()); i++) {
            temp.add(recentFiles.get(i));
        }
        recentFiles = temp;
    }

    private void updateRecentFilesMenu(JMenu recentMenu) {
        recentMenu.removeAll();
        if (recentFiles.size() == 0) {
            JMenuItem noFiles = new JMenuItem("No recent files");
            noFiles.setEnabled(false);
            recentMenu.add(noFiles);
            return;
        }

        for (int i = 0; i < recentFiles.size(); i++) {
            String fileName = recentFiles.get(i);
            JMenuItem item = new JMenuItem((i + 1) + ". " + fileName);
            item.addActionListener(e -> openRecentFile(fileName));
            recentMenu.add(item);
        }
    }

    private void openRecentFile(String fileName) {
        if (fileContents.containsKey(fileName)) {
            fileList.setSelectedValue(fileName, true);
            codeArea.setText(fileContents.get(fileName));
            currentFileName = fileName;
            addToRecentFiles(fileName); // Move to top
            updateStatus("Opened recent file: " + fileName);
        }
    }

    // === NEW: Code History Viewer using MyLinkedList ===
    private void showCodeHistory() {
        if (codeHistory.toList().isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No code history available.", "Code History", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder historyText = new StringBuilder("Recent Code Changes:\n\n");
        java.util.List<String> history = codeHistory.toList();
        for (int i = 0; i < Math.min(10, history.size()); i++) {
            historyText.append(i + 1).append(". ").append(history.get(i)).append("\n");
        }

        JTextArea historyArea = new JTextArea(historyText.toString());
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(historyArea);
        scrollPane.setPreferredSize(new Dimension(500, 300));

        JOptionPane.showMessageDialog(frame, scrollPane, "Code History", JOptionPane.INFORMATION_MESSAGE);
    }

    // === NEW: File Organization using BST ===
    private void showFileIndex() {
        java.util.List<String> sortedFiles = new java.util.ArrayList<>();
        fileIndex.inOrder(sortedFiles);

        if (sortedFiles.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No files in index.", "File Index", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder indexText = new StringBuilder("Files (Alphabetically Sorted):\n\n");
        for (int i = 0; i < sortedFiles.size(); i++) {
            indexText.append(i + 1).append(". ").append(sortedFiles.get(i)).append("\n");
        }

        JTextArea indexArea = new JTextArea(indexText.toString());
        indexArea.setEditable(false);
        indexArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(indexArea);
        scrollPane.setPreferredSize(new Dimension(400, 300));

        JOptionPane.showMessageDialog(frame, scrollPane, "File Index (BST)", JOptionPane.INFORMATION_MESSAGE);
    }

    // === NEW: Task Queue Management using MyQueue ===
    private void processNextTask() {
        if (!taskQueue.isEmpty()) {
            String task = taskQueue.dequeue();
            updateStatus("Processing: " + task);

            // Add task completion to error queue with priority
            int priority = nextTaskId++;
            errorPriorityQueue.insert(priority);
        }
    }

    private void showTaskStatus() {
        StringBuilder status = new StringBuilder("Task Status:\n\n");

        // Show completed tasks (from min heap)
        int completedCount = 0;
        while (!errorPriorityQueue.isEmpty() && completedCount < 5) {
            int taskId = errorPriorityQueue.extractMin();
            status.append("✓ Task #").append(taskId).append(" completed\n");
            completedCount++;
        }

        if (completedCount == 0) {
            status.append("No completed tasks.\n");
        }

        JTextArea statusArea = new JTextArea(status.toString());
        statusArea.setEditable(false);
        statusArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(statusArea);
        scrollPane.setPreferredSize(new Dimension(300, 200));

        JOptionPane.showMessageDialog(frame, scrollPane, "Task Status (Priority Queue)", JOptionPane.INFORMATION_MESSAGE);
    }

    // === Find using KMP string search with Previous/Next navigation ===
    private void onFindClicked() {
        // Create custom search dialog (non-modal so highlighting is visible)
        JDialog searchDialog = new JDialog(frame, "Find", false);
        searchDialog.setLayout(new BorderLayout());
        searchDialog.setSize(400, 150);
        searchDialog.setLocationRelativeTo(frame);

        JPanel inputPanel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Find:");
        JTextField searchField = new JTextField(20);
        if (!currentSearchPattern.isEmpty()) {
            searchField.setText(currentSearchPattern);
        }

        // Case-sensitive checkbox
        JCheckBox caseSensitiveCheck = new JCheckBox("Case sensitive", caseSensitive);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(label, BorderLayout.WEST);
        topPanel.add(searchField, BorderLayout.CENTER);

        JPanel optionsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        optionsPanel.add(caseSensitiveCheck);

        inputPanel.add(topPanel, BorderLayout.NORTH);
        inputPanel.add(optionsPanel, BorderLayout.SOUTH);
        inputPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton findButton = new JButton("Find");
        JButton prevButton = new JButton("◀ Previous");
        JButton nextButton = new JButton("Next ▶");
        JButton closeButton = new JButton("Close");

        // Style buttons
        findButton.setBackground(THEME_MAROON);
        findButton.setForeground(Color.WHITE);
        prevButton.setBackground(THEME_MAROON);
        prevButton.setForeground(Color.WHITE);
        nextButton.setBackground(THEME_MAROON);
        nextButton.setForeground(Color.WHITE);
        findButton.setFocusPainted(false);
        prevButton.setFocusPainted(false);
        nextButton.setFocusPainted(false);

        buttonPanel.add(findButton);
        buttonPanel.add(prevButton);
        buttonPanel.add(nextButton);
        buttonPanel.add(closeButton);
        buttonPanel.setBorder(new EmptyBorder(0, 10, 10, 10));

        searchDialog.add(inputPanel, BorderLayout.NORTH);
        searchDialog.add(buttonPanel, BorderLayout.CENTER);

        // Case-sensitive checkbox action
        caseSensitiveCheck.addActionListener(e -> {
            caseSensitive = caseSensitiveCheck.isSelected();
            // Re-search with new case sensitivity setting
            String pattern = searchField.getText().trim();
            if (!pattern.isEmpty()) {
                performSearch(pattern);
                updateSearchButtons(prevButton, nextButton);
            }
        });

        // Find button action
        findButton.addActionListener(e -> {
            String pattern = searchField.getText().trim();
            if (pattern.isEmpty()) {
                JOptionPane.showMessageDialog(searchDialog, "Please enter text to find.", "Find", JOptionPane.WARNING_MESSAGE);
                return;
            }
            performSearch(pattern);
            updateSearchButtons(prevButton, nextButton);
        });

        // Keyboard shortcuts: F3 for next, Shift+F3 for previous
        searchField.getInputMap().put(KeyStroke.getKeyStroke("F3"), "findNext");
        searchField.getInputMap().put(KeyStroke.getKeyStroke("shift F3"), "findPrevious");
        searchField.getActionMap().put("findNext", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!currentSearchPattern.isEmpty() && !searchMatches.isEmpty()) {
                    currentSearchIndex = (currentSearchIndex + 1) % searchMatches.size();
                    highlightCurrentMatch();
                    updateSearchButtons(prevButton, nextButton);
                } else {
                    findButton.doClick();
                }
            }
        });
        searchField.getActionMap().put("findPrevious", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!currentSearchPattern.isEmpty() && !searchMatches.isEmpty()) {
                    currentSearchIndex = (currentSearchIndex - 1 + searchMatches.size()) % searchMatches.size();
                    highlightCurrentMatch();
                    updateSearchButtons(prevButton, nextButton);
                } else {
                    findButton.doClick();
                }
            }
        });

        // Previous button action
        prevButton.addActionListener(e -> {
            if (!currentSearchPattern.isEmpty() && !searchMatches.isEmpty()) {
                currentSearchIndex = (currentSearchIndex - 1 + searchMatches.size()) % searchMatches.size();
                highlightCurrentMatch();
                updateSearchButtons(prevButton, nextButton);
            }
        });

        // Next button action
        nextButton.addActionListener(e -> {
            if (!currentSearchPattern.isEmpty() && !searchMatches.isEmpty()) {
                currentSearchIndex = (currentSearchIndex + 1) % searchMatches.size();
                highlightCurrentMatch();
                updateSearchButtons(prevButton, nextButton);
            }
        });

        // Close button - remove highlights when closing
        closeButton.addActionListener(e -> {
            removeAllHighlights();
            searchDialog.dispose();
        });

        // Window listener to remove highlights when dialog closes
        searchDialog.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                removeAllHighlights();
            }
        });

        // Enter key in search field triggers Find
        searchField.addActionListener(e -> findButton.doClick());

        searchDialog.setVisible(true);

        // Remove highlights after dialog closes
        removeAllHighlights();
    }

    // Perform the actual search
    private void performSearch(String pattern) {
        // Remove any existing highlights first
        removeAllHighlights();

        String text = codeArea.getText();
        String searchText = caseSensitive ? text : text.toLowerCase();
        String searchPattern = caseSensitive ? pattern : pattern.toLowerCase();

        searchMatches = StringSearchAlgorithms.kmpSearchAll(searchText, searchPattern);

        if (searchMatches.isEmpty()) {
            JOptionPane.showMessageDialog(frame,
                    "Text not found.",
                    "Find",
                    JOptionPane.INFORMATION_MESSAGE);
            updateStatus("Find: not found");
            currentSearchIndex = -1;
            currentSearchPattern = "";
        } else {
            currentSearchIndex = 0;
            currentSearchPattern = pattern;

            // Highlight all matches with yellow background
            highlightAllMatches();

            // Highlight the current match (for navigation)
            highlightCurrentMatch();

            updateStatus("Found " + searchMatches.size() + " match" + (searchMatches.size() > 1 ? "es" : ""));
        }
    }

    // Highlight all matches with a color that works in both light and dark mode
    private void highlightAllMatches() {
        Highlighter highlighter = codeArea.getHighlighter();
        // Use a medium blue/cyan color that's visible in both light and dark modes
        // RGB: 100, 180, 255 - a nice medium blue that contrasts well with both backgrounds
        Color highlightColor = new Color(100, 180, 255);
        Highlighter.HighlightPainter highlightPainter = new DefaultHighlighter.DefaultHighlightPainter(highlightColor);

        for (int index : searchMatches) {
            try {
                int endIndex = index + currentSearchPattern.length();
                Object highlight = highlighter.addHighlight(index, endIndex, highlightPainter);
                searchHighlights.add(highlight);
            } catch (BadLocationException e) {
                // Ignore if position is invalid
            }
        }
    }

    // Remove all highlights
    private void removeAllHighlights() {
        Highlighter highlighter = codeArea.getHighlighter();
        for (Object highlight : searchHighlights) {
            highlighter.removeHighlight(highlight);
        }
        searchHighlights.clear();
    }

    // Highlight the current match
    private void highlightCurrentMatch() {
        if (currentSearchIndex >= 0 && currentSearchIndex < searchMatches.size()) {
            int index = searchMatches.get(currentSearchIndex);
            int endIndex = index + currentSearchPattern.length();

            // Set the selection to highlight the text - this makes it prominent
            codeArea.setSelectionStart(index);
            codeArea.setSelectionEnd(endIndex);

            // Move caret to start, then extend selection to end - this ensures visibility and scrolling
            codeArea.setCaretPosition(index);
            codeArea.moveCaretPosition(endIndex);

            // Force immediate repaint so highlighting is visible while dialog is open
            codeArea.repaint();
            codeArea.getParent().repaint();

            updateStatus("Match " + (currentSearchIndex + 1) + " of " + searchMatches.size());
        }
    }

    // Update Previous/Next button states
    private void updateSearchButtons(JButton prevButton, JButton nextButton) {
        boolean hasMatches = !searchMatches.isEmpty();
        prevButton.setEnabled(hasMatches);
        nextButton.setEnabled(hasMatches);
    }

    // Simple help dialog
    private void onHelpClicked() {
        String helpText =
                "Mini IDE - Help\n\n" +
                        "Editor:\n" +
                        "  - Type your code in the center editor.\n" +
                        "  - Use 'New' or 'Clear' to reset the editor.\n\n" +
                        "Run:\n" +
                        "  - Press 'Run' button or F11 to compile and execute your code as UserProgram.java.\n" +
                        "  - Output or compilation errors are shown in a separate window.\n\n" +
                        "Search:\n" +
                        "  - Use 'Search -> Find...' to search text using KMP string algorithm.\n\n" +
                        "Undo / Redo (Stack):\n" +
                        "  - Use 'Undo' and 'Redo' buttons in the toolbar.\n" +
                        "  - Internally implemented using our own stack data structure.\n\n" +
                        "Keyboard Shortcuts:\n" +
                        "  - Ctrl+Z: Undo\n" +
                        "  - Ctrl+Y: Redo\n" +
                        "  - F11: Run program\n\n" +
                        "View:\n" +
                        "  - Toggle 'Dark mode' from View menu.\n\n" +
                        "Data Structures :\n" +
                        "  - Stack: undo/redo history.\n" +
                        "  - Array / LinkedList: internal text storage.\n" +
                        "  - Hashing, BST, AVL: symbol table & identifiers.\n" +
                        "  - Queue, Heap, Sorting & Searching: advanced features.\n" +
                        "  - String algorithms: fast search (KMP / Rabin-Karp / Boyer-Moore).\n";

        JOptionPane.showMessageDialog(frame,
                helpText,
                "Help",
                JOptionPane.INFORMATION_MESSAGE);
        updateStatus("Help opened");
    }

    // === FILE PERSISTENCE ===
    private static final String WORKSPACE_DIR = "IDE_Workspace";
    private static final String METADATA_FILE = "workspace_metadata.txt";

    // Load all files from workspace directory on startup
    private void loadWorkspaceFiles() {
        File workspaceDir = new File(WORKSPACE_DIR);
        if (!workspaceDir.exists()) {
            workspaceDir.mkdir();
            return;
        }

        // Load metadata (current file name)
        File metadataFile = new File(workspaceDir, METADATA_FILE);
        if (metadataFile.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(metadataFile))) {
                String savedCurrentFile = reader.readLine();
                if (savedCurrentFile != null && !savedCurrentFile.trim().isEmpty()) {
                    currentFileName = savedCurrentFile.trim();
                }
            } catch (IOException e) {
                // Ignore errors, use default
            }
        }

        // Load all files from workspace
        File[] files = workspaceDir.listFiles();
        if (files != null) {
            fileListModel.clear();
            boolean foundCurrentFile = false;
            for (File file : files) {
                if (file.isFile() && !file.getName().equals(METADATA_FILE)) {
                    String fileName = file.getName();
                    try {
                        String content = readFileContent(file);
                        fileContents.put(fileName, content);
                        fileListModel.addElement(fileName);
                        if (fileName.equals(currentFileName)) {
                            foundCurrentFile = true;
                        }
                    } catch (IOException e) {
                        System.err.println("Error loading file: " + fileName);
                    }
                }
            }

            // If no files were loaded or current file not found, create default
            if (fileListModel.isEmpty()) {
                createDefaultFile();
            } else {
                if (!foundCurrentFile) {
                    currentFileName = fileListModel.getElementAt(0);
                }
                // Load the current file into the editor
                codeArea.setText(fileContents.getOrDefault(currentFileName, ""));
                fileList.setSelectedValue(currentFileName, true);
            }
        } else {
            createDefaultFile();
        }
    }

    // Create default file if workspace is empty
    private void createDefaultFile() {
        String initialTemplate = "public class UserProgram {\n\n\n    public static void main(String[] args) {\n\n    }\n}";
        currentFileName = "UserProgram.java";
        fileContents.put(currentFileName, initialTemplate);
        fileListModel.addElement(currentFileName);
        codeArea.setText(initialTemplate);
        saveFileToDisk(currentFileName, initialTemplate);
    }

    // Read file content from disk
    private String readFileContent(File file) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }
        // Remove trailing newline if present
        if (content.length() > 0 && content.charAt(content.length() - 1) == '\n') {
            content.setLength(content.length() - 1);
        }
        return content.toString();
    }

    // Save a single file to disk
    private void saveFileToDisk(String fileName, String content) {
        File workspaceDir = new File(WORKSPACE_DIR);
        if (!workspaceDir.exists()) {
            workspaceDir.mkdir();
        }

        File file = new File(workspaceDir, fileName);
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(content);
        } catch (IOException e) {
            System.err.println("Error saving file: " + fileName);
        }
    }

    // Save current file name to metadata
    private void saveMetadata() {
        File workspaceDir = new File(WORKSPACE_DIR);
        if (!workspaceDir.exists()) {
            workspaceDir.mkdir();
        }

        File metadataFile = new File(workspaceDir, METADATA_FILE);
        try (FileWriter writer = new FileWriter(metadataFile)) {
            writer.write(currentFileName);
        } catch (IOException e) {
            System.err.println("Error saving metadata");
        }
    }

    // Save all files to disk
    private void saveAllFiles() {
        // Save current editor content to fileContents
        fileContents.put(currentFileName, codeArea.getText());

        // Save all files to disk
        for (java.util.Map.Entry<String, String> entry : fileContents.entrySet()) {
            saveFileToDisk(entry.getKey(), entry.getValue());
        }

        // Save metadata
        saveMetadata();
    }

    // Delete file from disk
    private void deleteFileFromDisk(String fileName) {
        File workspaceDir = new File(WORKSPACE_DIR);
        File file = new File(workspaceDir, fileName);
        if (file.exists()) {
            file.delete();
        }
    }

    // Set application icon/logo
    private void setApplicationIcon() {
        try {
            // Try to load icon from URL
            URL iconUrl = new URL("https://images.ctfassets.net/zsyyd4yzh6xx/gg7cZRYwEW193Wo2ZXaOU/ef82aca6cc83a73dfadf95d1f3805769/code_icon_green.svg?f=center&fit=thumb&h=360&w=640");
            BufferedImage icon = ImageIO.read(iconUrl);
            if (icon != null) {
                frame.setIconImage(icon);
            } else {
                // Fallback: create a simple colored icon
                setDefaultIcon();
            }
        } catch (Exception e) {
            // If URL loading fails, create a simple default icon
            setDefaultIcon();
        }
    }

    // Create a simple default icon if URL loading fails
    private void setDefaultIcon() {
        BufferedImage defaultIcon = new BufferedImage(64, 64, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = defaultIcon.createGraphics();

        // Enable anti-aliasing
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw a code-like icon (< /> symbol)
        g2d.setColor(new Color(128, 0, 32)); // Maroon color
        g2d.fillRect(0, 0, 64, 64);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Monospaced", Font.BOLD, 32));
        g2d.drawString("</>", 8, 42);

        g2d.dispose();
        frame.setIconImage(defaultIcon);
    }

    // === ZOOM FUNCTIONALITY ===
    private void zoomIn() {
        if (currentFontSize < 48) { // Max font size limit
            currentFontSize += 2;
            updateEditorFont();
            updateStatus("Zoom In: " + currentFontSize + "pt");
        } else {
            updateStatus("Maximum zoom level reached");
        }
    }

    private void zoomOut() {
        if (currentFontSize > 8) { // Min font size limit
            currentFontSize -= 2;
            updateEditorFont();
            updateStatus("Zoom Out: " + currentFontSize + "pt");
        } else {
            updateStatus("Minimum zoom level reached");
        }
    }

    private void updateEditorFont() {
        codeArea.setFont(new Font("Consolas", Font.PLAIN, currentFontSize));
    }
}
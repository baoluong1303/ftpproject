package src;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingWorker;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
public class FTPGui extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable serverTable;
    private JTable localTable;
    private JTextField password;
    private JTextField address;
    private JTextField port;
    private JTextField username;
    private JTextArea textArea;
    private JComboBox<String> comboBox;
    private JLabel serverLabel;
    private JLabel localLabel;
    private JButton disconnectButton;
    private JButton refreshButton;
    private JButton mkdirButton;
    private JButton deleteButton;
    private JButton downloadButton;
    private JButton uploadButton;
    private JButton connectButton;
    private FTPControlConnection ftp;
    public FTPGui() {
        ftp = new FTPControlConnection();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 850, 720);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(352, 132, 139, 272);
        panel.setBorder(new TitledBorder(null, "Controls", TitledBorder.LEADING, TitledBorder.TOP, null, null));
        contentPane.add(panel);
        panel.setLayout(null);

        String[] directories = { "C:\\", "D:\\" };
        comboBox = new JComboBox<>(directories);
        comboBox.setBounds(10, 57, 119, 22);
        panel.add(comboBox);

        disconnectButton = new JButton("DISCONNECT");
        disconnectButton.setBounds(10, 28, 119, 23);
        panel.add(disconnectButton);

        refreshButton = new JButton("Refresh");
        refreshButton.setBounds(10, 90, 119, 23);
        panel.add(refreshButton);

        mkdirButton = new JButton("Create Folder");
        mkdirButton.setBounds(10, 124, 119, 23);
        panel.add(mkdirButton);

        deleteButton = new JButton("Delete");
        deleteButton.setBounds(10, 158, 119, 23);
        panel.add(deleteButton);

        downloadButton = new JButton("Download");
        downloadButton.setBounds(10, 204, 119, 23);
        panel.add(downloadButton);

        uploadButton = new JButton("Upload");
        uploadButton.setBounds(10, 238, 119, 23);
        panel.add(uploadButton);

        password = new JTextField();
        password.setFont(new Font("Tahoma", Font.PLAIN, 14));
        password.setBounds(93, 45, 213, 20);
        contentPane.add(password);
        password.setColumns(10);

        JLabel lblNewLabel = new JLabel("Username");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNewLabel.setBounds(10, 14, 100, 14);
        contentPane.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Password");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNewLabel_1.setBounds(10, 42, 86, 22);
        contentPane.add(lblNewLabel_1);

        JLabel lblNewLabel_2 = new JLabel("Server Address");
        lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNewLabel_2.setBounds(400, 14, 120, 14);
        contentPane.add(lblNewLabel_2);

        JLabel lblNewLabel_3 = new JLabel("Server Port");
        lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNewLabel_3.setBounds(400, 42, 78, 14);
        contentPane.add(lblNewLabel_3);

        address = new JTextField();
        address.setFont(new Font("Tahoma", Font.PLAIN, 14));
        address.setBounds(519, 13, 213, 20);
        contentPane.add(address);
        address.setColumns(10);

        port = new JTextField();
        port.setFont(new Font("Tahoma", Font.PLAIN, 14));
        port.setText("21");
        port.setBounds(519, 39, 213, 20);
        contentPane.add(port);
        port.setColumns(10);

        connectButton = new JButton("CONNECT");
        connectButton.setBounds(231, 82, 312, 23);
        contentPane.add(connectButton);

        serverLabel = new JLabel("/");
        serverLabel.setBounds(15, 125, 317, 14);
        contentPane.add(serverLabel);

        localLabel = new JLabel("C:\\");
        localLabel.setBounds(501, 125, 327, 14);
        contentPane.add(localLabel);

        username = new JTextField();
        username.setFont(new Font("Tahoma", Font.PLAIN, 14));
        username.setColumns(10);
        username.setBounds(93, 13, 213, 20);
        contentPane.add(username);

        JScrollPane scrollPane_2 = new JScrollPane();
        scrollPane_2.setBounds(10, 144, 322, 352);
        contentPane.add(scrollPane_2);

        serverTable = new JTable();
        serverTable.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] { "Name", "Size", "Date" }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        serverTable.getColumnModel().getColumn(0).setPreferredWidth(85);
        scrollPane_2.setViewportView(serverTable);

        JScrollPane scrollPane_1 = new JScrollPane();
        scrollPane_1.setBounds(506, 144, 322, 352);
        contentPane.add(scrollPane_1);

        localTable = new JTable();
        localTable.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] { "Name", "Size", "Date" }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        scrollPane_1.setViewportView(localTable);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 507, 818, 167);
        contentPane.add(scrollPane);
        
        textArea = new JTextArea();
        textArea.setEditable(false);
        scrollPane.setViewportView(textArea);
        ftp.setOutput(message -> {
            textArea.append(message + "\n");
            textArea.setCaretPosition(textArea.getDocument().getLength());
        });

        comboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String directory = comboBox.getSelectedItem().toString();
                localLabel.setText(directory);
            }
        });

        connectButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String serveraddress = address.getText();
                int serverport = Integer.parseInt(port.getText());
                String user = username.getText();
                String pass = password.getText();  
                connectButton.setEnabled(false);
                SwingWorker<String, Void> worker = new SwingWorker<String, Void>() {
                    @Override
                    protected String doInBackground() throws Exception {
                        if (ftp.connect(serveraddress, serverport)) {
                            if (ftp.login(user, pass)) {
                                textArea.append("Login successful\n");
                                ftp.pwd();
                                return ftp.list();
                            }
                        }
                        return null;
                    }
                    @Override
                    protected void done() {
                        try {
                            String listData = get();
                            if (listData != null) {
                                updateServerTable(listData);
                            } else {
                                textArea.append("Login failed\n");
                                serverLabel.setText("/");
                                ((DefaultTableModel) serverTable.getModel()).setRowCount(0);
                            }
                        } catch (Exception ex) {
                            textArea.append("Error: " + ex.getMessage() + "\n");
                            serverLabel.setText("/");
                            ((DefaultTableModel) serverTable.getModel()).setRowCount(0);
                        }
                        connectButton.setEnabled(true);
                    }
                };
                worker.execute();
            }
        });          
                
        disconnectButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ftp.disconnect();
                textArea.append("Disconnected.\n");
                serverLabel.setText("/");
                DefaultTableModel model = (DefaultTableModel) serverTable.getModel();
                model.setRowCount(0);
            }
        });

        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                SwingWorker<String, Void> worker = new SwingWorker<String, Void>() {
                    @Override
                    protected String doInBackground() throws Exception {
                        return ftp.list();
                    }
                    @Override
                    protected void done() {
                        try {
                            updateServerTable(get());
                            updateLocalTable(localLabel.getText()); 
                            textArea.append("List successfully.\n");
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                };
                worker.execute();
            }
        });

        mkdirButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String folderName = JOptionPane.showInputDialog(
                    FTPGui.this,
                    "Enter folder name:"
                );
                if (folderName == null || folderName.trim().isEmpty()) {
                    return;
                }
                if (serverTable.getSelectedRow() != -1) {
                    SwingWorker<String, Void> worker = new SwingWorker<String, Void>() {
                        @Override
                        protected String doInBackground() throws Exception {
                            ftp.mkdir(folderName);
                            return ftp.list(); 
                        }
                        @Override
                        protected void done() {
                            try {
                                updateServerTable(get());
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }
                        }
                    };
                    worker.execute();
                } else {
                    String currentFolder = localLabel.getText();
                    File newFolder = new File(currentFolder, folderName);
                    if (newFolder.mkdir()) {
                        textArea.append("Local folder created successfully.\n");
                    } else {
                        textArea.append("Failed to create local folder.\n");
                    }
                    updateLocalTable(currentFolder);
                }
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int serverRow = serverTable.getSelectedRow();
                int localRow = localTable.getSelectedRow();
                if (serverRow != -1) {
                    String item = serverTable.getValueAt(serverRow, 0).toString();
                    String sizeType = serverTable.getValueAt(serverRow, 1).toString();
                    if (item.equals("..")) return;
                    SwingWorker<String, Void> worker = new SwingWorker<String, Void>() {
                        @Override
                        protected String doInBackground() throws Exception {
                            if (sizeType.equals("Folder")) {
                                ftp.rmdir(item);
                            } else {
                                ftp.delete(item);
                            }
                            return ftp.list();
                        }
                        @Override
                        protected void done() {
                            try {
                                serverTable.clearSelection(); 
                                updateServerTable(get());
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }
                        }
                    };
                    worker.execute();
                } else if (localRow != -1) {
                    String fileName = localTable.getValueAt(localRow, 0).toString();
                    String sizeType = localTable.getValueAt(localRow, 1).toString();
                    if (fileName.equals("..")) return; 
                    String currentFolder = localLabel.getText();
                    File deleteFile = new File(currentFolder, fileName);
                    if (deleteFile.exists()) {
                        if (sizeType.equals("Folder") || deleteFile.isDirectory()) {
                            if (deleteFile.delete()) {
                                textArea.append("Delete local folder successfully.\n");
                            } else {
                                textArea.append("Failed to delete local folder.\n");
                            }
                        } else {
                            if (deleteFile.delete()) {
                                textArea.append("Delete local file successfully.\n");
                            } else {
                                textArea.append("Failed to delete local file.\n");
                            }
                        }
                        updateLocalTable(currentFolder);
                    }
                    localTable.clearSelection();
                } else {
                    textArea.append("Select something to delete.\n");
                }
            }
        });

        downloadButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = serverTable.getSelectedRow();
                if (row == -1) {
                    textArea.append("Select a file from Server table to download.\n");
                    return;
                }
                String fileName = serverTable.getValueAt(row, 0).toString();
                String currentFolder = localLabel.getText();
                SwingWorker<Void, Void> worker = new javax.swing.SwingWorker<Void, Void>() {
                    @Override
                    protected Void doInBackground() {
                        try {
                            File downloadFile = new File(currentFolder, fileName);
                            if (downloadFile.getParentFile() != null) {
                                downloadFile.getParentFile().mkdirs();
                            }
                            try (FileOutputStream fos = new FileOutputStream(downloadFile)){ 
                                if (ftp.download(fileName, fos)){
                                    textArea.append("Download successfully: " + fileName + "\n");
                                } else {
                                    textArea.append("Download failed.\n");
                                }
                            }
                        } catch (Exception ex) {
                            textArea.append("Download failed: " + ex.getMessage() + "\n");
                            ex.printStackTrace();
                        }
                        return null;
                    }
                    @Override
                    protected void done() {
                        updateLocalTable(localLabel.getText());
                    }
                };
                worker.execute();
            }
        });

        uploadButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = localTable.getSelectedRow();
                if (row == -1) {
                    textArea.append("Select a file from Local table to upload.\n");
                    return;
                }
                String fileName = localTable.getValueAt(row, 0).toString();
                String currentFolder = localLabel.getText();
                SwingWorker<String, Void> worker = new javax.swing.SwingWorker<String, Void>() {
                    @Override
                    protected String doInBackground() {
                        try {
                            File uploadFile = new File(currentFolder, fileName);
                            if (uploadFile.isFile()) {
                                try (FileInputStream fis = new FileInputStream(uploadFile)){
                                    if (ftp.upload(fileName, fis)) {
                                        textArea.append("Upload successfully: " + fileName + "\n");
                                    } else {
                                        textArea.append("Upload failed.\n");
                                    }
                                }   
                            } else {
                                textArea.append("Upload failed.\n");
                            }
                        } catch (Exception ex) {
                            textArea.append("Upload failed: " + ex.getMessage() + "\n");
                            ex.printStackTrace();
                        }
                        return ftp.list(); 
                    }
                    @Override
                    protected void done() {
                        try {
                            updateServerTable(get());
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                };
                worker.execute();
            }
        });

        serverTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = serverTable.getSelectedRow();
                    if (row != -1) {
                        String targetName = serverTable.getValueAt(row, 0).toString();
                        String sizeType = serverTable.getValueAt(row, 1).toString();
                        SwingWorker<String, Void> worker = new SwingWorker<String, Void>() {
                            private String path;
                            @Override
                            protected String doInBackground() throws Exception {
                                path = serverLabel.getText();
                                if (targetName.equals("..")) {
                                    ftp.cwd("..");
                                    ftp.pwd();
                                    return ftp.list();
                                } else if (sizeType.equals("Folder")) {
                                    ftp.cwd(targetName);
                                    ftp.pwd();
                                    return ftp.list();
                                }
                                return null;
                            }
                            @Override
                            protected void done() {
                                try {
                                    String listData = get();
                                    if (listData != null) {
                                        if (targetName.equals("..")) {
                                            int lastSlash = path.lastIndexOf('/');
                                            if (lastSlash == 0) {
                                                serverLabel.setText("/");
                                            } else {
                                                serverLabel.setText(path.substring(0, lastSlash));
                                            }
                                        } else {
                                            if (!path.endsWith("/")) {
                                                path += "/";
                                            }
                                            serverLabel.setText(path + targetName);
                                        }
                                        updateServerTable(listData);
                                    }
                                } catch (Exception ex) {
                                    ex.printStackTrace();
                                }
                            }
                        };
                        worker.execute();
                    }
                }
            }
        });

        localTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = localTable.getSelectedRow();
                    if (row != -1) {
                        String targetName = localTable.getValueAt(row, 0).toString();
                        String sizeType = localTable.getValueAt(row, 1).toString();
                        String currentPath = localLabel.getText();
                        if (targetName.equals("..")) {
                            File parentDir = new File(currentPath).getParentFile();
                            if (parentDir != null) {
                                localLabel.setText(parentDir.getAbsolutePath());
                                updateLocalTable(parentDir.getAbsolutePath());
                            }
                        } else if (sizeType.equals("Folder")) {
                            File nextFolder = new File(currentPath, targetName);
                            if (nextFolder.exists() && nextFolder.isDirectory()) {
                                localLabel.setText(nextFolder.getAbsolutePath());
                                updateLocalTable(nextFolder.getAbsolutePath());
                            }
                        }
                    }
                }
            }
        });
        String currentLocalFolder = comboBox.getSelectedItem().toString();
        updateLocalTable(currentLocalFolder);
    }

    private void updateServerTable(String listData) {
        DefaultTableModel model = (DefaultTableModel) serverTable.getModel();
        model.setRowCount(0);
        String currentPath = serverLabel.getText();
        if (currentPath != null && !currentPath.equals("/")) {
            model.addRow(new Object[] { "..", "Folder", "" });
        }
        if (listData == null || listData.isEmpty()) return;
        String[] lines = listData.split("\n");
        for (String line : lines) {
            if (line.trim().isEmpty()) continue;
            String[] tokens = line.split("\\s+");
            if (tokens.length >= 9) {
                String name = tokens[8];
                for (int i = 9; i < tokens.length; i++) {
                    name += " " + tokens[i];
                }
                if (name.equals(".") || name.equals("..")) {
                    continue;
                }
                String size = "";
                if (line.startsWith("d")) {
                    size = "Folder";
                } else {
                    size = tokens[4] + " B";
                }
                String date = tokens[5] + " " + tokens[6] + " " + tokens[7];
                model.addRow(new Object[] { name, size, date });
            } else {
                model.addRow(new Object[] { line, "", "" });
            }
        }
    }

    private void updateLocalTable(String folderPath) {
        DefaultTableModel model = (DefaultTableModel) localTable.getModel();
        model.setRowCount(0);
        File folder = new File(folderPath);
        if (folder.exists() && folder.getParentFile() != null) {
            model.addRow(new Object[] { "..", "Folder", "" });
        }
        if (folder.exists() && folder.isDirectory()) {
            File[] files = folder.listFiles();
            if (files != null) {
                for (int i = 0; i < files.length; i++) {
                    File f = files[i];
                    java.text.SimpleDateFormat dateformat = new java.text.SimpleDateFormat("MMM dd yyyy", java.util.Locale.US);
                    String date = dateformat.format(f.lastModified());
                    if (f.isDirectory()) {
                        model.addRow(new Object[] { f.getName(), "Folder", date });
                    } else if (f.isFile()) {
                        model.addRow(new Object[] { f.getName(), f.length() + " B", date });
                    }
                }
            }
        }
    }
}
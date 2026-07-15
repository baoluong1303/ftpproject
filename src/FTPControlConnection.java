package src;
import java.net.*;
import java.io.*;
public class FTPControlConnection {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private String ipAddress;
    private int dataPort;
    private FTPOutput output; 
    public void setOutput(FTPOutput output) {
        this.output = output;
    }
    private void printToGUI(String message) {
        System.out.println(message); 
        if (output != null) {
            output.write(message); 
        }
    }
    public String getIpAddress() { 
        return ipAddress; 
    }
    public int getDataPort() { 
        return dataPort; 
    }
    public String response() {
        try {
            String response;
            String replyCode = null;
            boolean multiline = false;
            String fullResponse = "";
            while (true) {
                response = in.readLine();
                if (response == null) {
                    break;
                }
                printToGUI("Response: " + response);
                fullResponse += response + "\n";
                if (replyCode == null) {
                    if (response.length() >= 3) {
                        replyCode = response.substring(0, 3);
                        if (response.length() > 3 && response.charAt(3) == '-') {
                            multiline = true;
                        }
                    }
                }
                if (multiline) {
                    if (response.startsWith(replyCode + " ")) {
                        break;
                    }
                } else {
                    break;
                }
            }
            return fullResponse;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    //Command
    public String command(String command) {
        try {
            printToGUI("Command: " + command);
            out.println(command);
            return response();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    //COnnect
    public boolean connect(String serverAddress, int serverPort) {
        try {
            socket = new Socket(serverAddress, serverPort);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));       
            out = new PrintWriter(socket.getOutputStream(), true); 
            String s = response();
            if (s != null && s.startsWith("220")) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    } 
    //Login with username and password
    public boolean login(String username, String password) {
        try {
            command("USER " + username);
            String s = command("PASS " + password);
            if (s != null && s.startsWith("230")) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    //Print WOrking Directory
    public void pwd() {
        command("PWD");
    }
    //Change Working Directory
    public void cwd(String folderName) {
        command("CWD " + folderName);
    }

    public void delete(String fileName) {
        command("DELE " + fileName);
    }
    //Make directory (Create folder)
    public void mkdir(String folderName) {
        command("MKD " + folderName);
    }
    //Remove directory
    public void rmdir(String folderName) {
        command("RMD " + folderName);
    }
    //Passive Mode
    public String pasv() {
        return command("PASV");
    }
    public void handlePasv(String response) {
        try {
            int start = response.indexOf('(');
            int end = response.indexOf(')', start + 1);
            if (start != -1 && end != -1) {
                String data = response.substring(start + 1, end);
                String[] parts = data.split(",");
                ipAddress = parts[0] + "." + parts[1] + "." + parts[2] + "." + parts[3];
                int p1 = Integer.parseInt(parts[4]);
                int p2 = Integer.parseInt(parts[5]);
                dataPort = (p1 * 256) + p2;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String list() {
        try {
            handlePasv(pasv());
            FTPDataConnection connectData = new FTPDataConnection();
            connectData.connect(ipAddress, dataPort);
            String s = command("LIST");
            if (s != null && (s.startsWith("150") || s.startsWith("125"))) {
                String data = connectData.readList();
                printToGUI(data);
                connectData.disconnect();
                response();
                return data;
            } else {
                connectData.disconnect();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean upload(String fileName, InputStream fis) {
        try {
            command("TYPE I");
            handlePasv(pasv());
            FTPDataConnection connectData = new FTPDataConnection();
            connectData.connect(ipAddress, dataPort);
            String s = command("STOR " + fileName);
            if (s != null && (s.startsWith("150") || s.startsWith("125"))) {
                connectData.upload(fis);
                connectData.disconnect();
                response();
                return true;
            } else {
                connectData.disconnect();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean download(String fileName, OutputStream fos) {
        try {
            command("TYPE I");
            handlePasv(pasv());
            FTPDataConnection connectData = new FTPDataConnection();
            connectData.connect(ipAddress, dataPort);
            String s = command("RETR " + fileName);
            if (s != null && (s.startsWith("150") || s.startsWith("125"))) {
                connectData.download(fos);
                connectData.disconnect();
                response();
                return true;
            } else {
                connectData.disconnect();
            } 
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void disconnect() {
        try {
            command("QUIT");
            in.close();
            out.close();
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
package src;
import java.net.*;
import java.io.*;
public class FTPDataConnection {
    private Socket socket;
    private InputStream in;
    private OutputStream out;
    public void connect(String ipAddress, int dataPort){
        try{
            socket = new Socket(ipAddress, dataPort);
            in = socket.getInputStream();
            out = socket.getOutputStream();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    public String readList(){
        try{
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));
            String line;
            String result = "";
            while ((line = reader.readLine()) != null){
                result += line + "\n";
            }
            return result;
        } catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
    public void download(OutputStream fos){
        try{
            byte[] data = new byte[4096];
            int bytes;
            while ((bytes = in.read(data)) != -1){
                fos.write(data, 0, bytes);
            }
            fos.flush();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    public void upload(InputStream fis){
        try{
            byte[] data = new byte[4096];
            int bytes;
            while ((bytes = fis.read(data)) != -1){
                out.write(data, 0, bytes);
            }
            out.flush();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    public void disconnect(){
        try{
            in.close();
            out.close();
            socket.close();
        } catch (Exception e){
            e.printStackTrace();
        }
    }   
}
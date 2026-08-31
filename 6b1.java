import java.io.*; 
import java.net.*; 
import java.util.*; 
public class clientrarp{
publicstaticvoidmain(Stringargs[]){ 
    try{
       DatagramSocket client = new DatagramSocket(); 
       InetAddressaddr=InetAddress.getByName("127.0.0.1"); 
       byte[] sendByte = new byte[1204];
       byte[]receiveByte=newbyte[1024];
       BufferedReaderin=newBufferedReader(newInputStreamReader(System.in)); 
       System.out.println("Enter the Physical Address ");
       Stringstr=in.readLine(); 
       sendByte=str.getBytes();
       DatagramPacketsender=newDatagramPacket(sendByte,sendByte.length,addr,1309); 
       client.send(sender);
       DatagramPacket receiver = new DatagramPacket(receiveByte,receiveByte.length); 
       client.receive(receiver);
       String s = new String(receiver.getData()); 
       System.out.println("TheLogicalAddressis:"+s.trim()); 
       client.close(); }
catch(Exception e) { System.out.println(e);
}}}

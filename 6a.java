import java.io.*; 
import java.net.*; 
import java.util.*; 
class 6a{
   public static void main(Stringargs[]){
    try{
 BufferedReader in=new BufferedReader(new InputStreamReader(System.in)); 
Socket clsct=new Socket("127.0.0.1",139);
DataInputStream din=new DataInputStream(clsct.getInputStream()); 
DataOutputStream dout=new DataOutputStream(clsct.getOutputStream()); 
System.out.println("Enter the Logical address(IP):");
String str1=in.readLine(); 
dout.writeBytes(str1+'\n'); 
String str=din.readLine();
System.out.println("ThePhysicalAddressis:"+str); 
clsct.close();
}
catch(Exceptione);
{
System.out.println(e);
}
}
}
Serverarp.java import java.io.*; importjava.net.*; importjava.util.*; 
class Serverarp{
publicstaticvoidmain(Stringargs[]){
try{
ServerSocketobj=newServerSocket(139); 
Socket obj1=obj.accept();
while(true){
DataInputStream din=new DataInputStream(obj1.getInputStream()); 
DataOutputStreamdout=newDataOutputStream(obj1.getOutputStream()); 
String str=din.readLine();
Stringip[]={"165.165.80.80","165.165.79.1"};
Stringmac[]={"6A:08:AA:C2","8A:BC:E3:FA"};
for(inti=0;i<ip.length;i++)
{
if(str.equals(ip[i]))
{
dout.writeBytes(mac[i]+'\n'); break;
}
}
obj.close();
}
}
catch(Exceptione)
{
System.out.println(e);
}
}
}




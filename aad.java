import java.io.*; 
importjava.net.*; 
importjava.util.*; 
class Serverarp
{
public static void main(String args[])
{
try
{
ServerSocketobj=newServerSocket(139); 
Socket obj1=obj.accept();
while(true)
{
DataInputStream din=new DataInputStream(obj1.getInputStream()); 
DataOutputStreamdout=newDataOutputStream(obj1.getOutputStream()); 
String str=din.readLine();
Stringip[]={"165.165.80.80","165.165.79.1"};
Stringmac[]={"6A:08:AA:C2","8A:BC:E3:FA"};


 

for(inti=0;i<ip.length;i++)
{
if(str.equals(ip[i]))
{
dout.writeBytes(mac[i]+'\n'); 
break;
}
}
obj.close();
}
}
catch(Exception e)
{
System.out.println(e);
}
}
}

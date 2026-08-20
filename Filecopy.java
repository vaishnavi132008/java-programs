import java.io.*;
class Filecopy 
{
public static void main(String[]args)
{
String Source= "Source.txt";
String dst= "Destination.txt";
try
{
FileInputStream fis = new FileInputStream(Source);
FileOutputStream fos = new FileOutputStream(dst);
int data;
while((data=fis.read())!=-1)
{
fos.write(data);
}
fis.close();
fos.close();
System.out.println("File copied Successfully");
}
catch(Exception e)
{
System.out.println(e);
}
}
}

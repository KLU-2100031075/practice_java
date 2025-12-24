/*class Method2
{
    static void m1(int str)
    {
        System.out.print(str);
    }
    public static void main(String[] args)
    {
//m1((byte) 5);
byte x=5;
m1(x);
   }
}
---------------------------------------------------------------
class Method2
{
    static void m1(short str)
    {
        System.out.print(str);
    }
    public static void main(String[] args)
    {
m1((byte) 5);
short x=8;
m1(x);
   }
}

----------------------------------------------------------
class Method2
{
static int m1()
{
return 3;
}
public static void main(String[] args)
{
System.out.print(m1());
} 
}
---------------------------------------------------------------




class Method2
{
static long m1(boolean ab)
{
System.out.print(ab+" ");
long a =67;
return a;
}
public static void main(String[] args)
{
boolean ab=false;
System.out.print(m1(ab));
}
}
------------------------------------------------------------------






class Method2
{
 void m1()
{
System.out.print("hi");
}
public static void main(String[] args)
{
Method2 obj=new Method2();
obj.m1();
}
}
--------------------------------------------------





class Method2
{
 void m1(String str)
{
System.out.print(str+" ");
}
 float m2()
{
float a=5.6f;
return a;
}
public static void main(String[] args)
{
Method2 obj=new Method2();
String str="kushal";
obj.m1(str);
System.out.print(obj.m2());
}
}
------------------------------------------



class Sample
{
String m1(byte a)
{
System.out.println(a);
return "kushal";
}
public static void main(String [] args)
{
Sample obj=new Sample();
System.out.println(obj.m1((byte)12));
}
}
------------------------------------------------------------------
class q12
{
static void m1()
{
System.out.print("m1");
}

void m2(double a)
{
System.out.print(a);
return;
}
public static void main(String [] args)
{
q12 obj=new q12();
m1();
double b=0.35426d;
obj.m2(b);
}
}
-----------------------------------
class q13
{
void m1()
{
System.out.print("m1");
}
static void m2(long l)
{
System.out.print(l);
}
short m3()
{
System.out.print("m3");
return 36;
}
public static void main(String[] args)
{
q13 obj=new q13();
obj.m1();
m2(23456l);
System.out.print(obj.m3());
}
}
-----------------------------------
class q14
{
static int m1(boolean a)
{
System.out.print(a);
return 35;
}
String m2(float f1)
{
System.out.print(f1);
return "m2";
}
public static void main(String[] args)
{
q14 obj=new q14();
System.out.print(m1(true));
System.out.print(obj.m2(0.2f));

}
}
-----------------------------------
import java.util.Scanner;
class q15
{
static void m1(int a)
{
System.out.print(a);
}
void m2(boolean b)
{
System.out.print(b);
}
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
int a =sc.nextInt();
boolean b=sc.nextBoolean();
q15 obj=new q15();
obj.m1(a);
obj.m2(b);
}
}
------------------------------------*/
import java.util.Scanner;
class q16
{
static Scanner sc=new Scanner(System.in);
 long m1(String a)
{
System.out.print(a);
long b= sc.nextLong();
return b;
}
public static void main(String[] args)
{ 
q16 obj = new q16();
System.out.print(obj.m1(sc.next()));
}
}



































class A
{
static int a=10;
int x=20;
static void m1(){
System.out.println("A m1");
}
void m2(){
System.out.println("A m2");
}
}
class B extends A{
static int a=50;
int x=60;
static void m1(){
System.out.println("B m1");
}
void m2(){
System.out.println("B m2");
}
void m3(){
System.out.println("B m3");
}
} 
class Test01
{
public static void main(String args[])
{
A a1=new A();
System.out.println(a1.a);
System.out.println(a1.x);
a1.m1();
a1.m2();
a1.m3();


B b1=new B();
System.out.println(b1.a);
System.out.println(b1.x);
b1.m1();
b1.m2();
b1.m3();
A a2=new B();
System.out.println(a2.a);
System.out.println(a2.x);
a2.m1();
a2.m2();
}
}

 
class A {
A()
{
System.out.println("PARENT CLASS");
}
}
class B extends A{
B(){
System.out.println("CHILD CLASS");
}
}
class Test
{
public static void main(String args[])
{
B b1= new B();
}
}
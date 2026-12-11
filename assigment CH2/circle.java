class circle
{
public static void main(String args[])
{
float area;
float radius;
radius = Float.parseFloat(args[0]);
area = 3.141f * radius*radius;
System.out.println("area of circle:"+ area);
}
}
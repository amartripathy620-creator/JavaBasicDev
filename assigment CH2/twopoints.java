class twopoints
{
public static void main(String args[])
{
double x1,y1,x2,y2,d,p,a;

double c1,c2,c3,c4;

x1 = Double.parseDouble(args[0]);
y1 = Double.parseDouble(args[1]);

x2 = Double.parseDouble(args[2]);
y2 = Double.parseDouble(args[3]);

c1=(x2-x1);
c2=(y2-y1);

c3=Math.pow(c1,2);
c4=Math.pow(c2,2);

d=Math.sqrt(c3+c4);
p=2*3.141*d;
a= 3.141*d*d;


System.out.println("Distance="+d);
System.out.println("Paramter="+p);
System.out.println("Area="+a);
}
}


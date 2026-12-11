class Lightdemo
{
public static void main(String args[])
{
int lightspeed;
long days;
long seconds;
long distance;

lightspeed = 186000;
days = 1000;
seconds = days * 24* 60* 60;
distance = lightspeed * seconds;

System.out.println("Speed of light, Miles per second = "+ lightspeed);
System.out.println("Number of days = "+ days);
System.out.println("Number of seconds = "+seconds);
System.out.println("Distance = "+ distance);
}
}
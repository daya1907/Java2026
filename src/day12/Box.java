package day12;

public class Box {
	
	double width, hight, depth;

	Box()
	{
		width=hight=depth=0;
	}
	
	Box(double a, double b, double c)
	{
		width=a;
		hight=b;
		depth=c;
	}
	
	Box(double len)
	{
		width=hight=depth=len;
	}
	double volume()
	{
		return(width*hight*depth);
	}
}

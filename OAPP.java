import java.util.*;
public class OAPP
{
    public static void main(String x[])
	{
	   bill(10,100); //call without gst logic 
	   bill(10,100,18); //call with gst logic 
	}
	public static void bill(int qty,int rate)
	{ System.out.printf("Total is %d\n",qty*rate);
	} 
	public static void bill(int qty,int rate,int gstRate)
	{
	    //int total =qty*rate;
		int total = total+(qty*rate)*18/100;
		System.out.printf("Total is %d\n",total);
	}
}


public class Box{
 private double height;
 private double width;
 private double  depth;
 
 public Box (){
	height=width=depth=0;
	
 }s
 
 public Box(double h,double w,double d){
	 this.height=h;
	 this.width=w;
	 this.depth=d;
	 
 }
 
 public double Calvolume(){
     return height*width*depth;
   
 }
 public void displayValues(){
   System.out.println("The height of box :"+height);
   System.out.println("The width of box :"+width);
   System.out.println("The depth of box :"+depth);
   System.out.println("The Volume of box :"+ Calvolume());
   
 }
}
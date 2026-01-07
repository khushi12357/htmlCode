class Main{
    public static int maxArea(int[] height) {
        int maxArea= 0;
        int left=0;
        int right=height.length-1;
        while(left<right){

         System.out.println("left is :" +left);
         System.out.println("right is :" +right);

            int width=right-left;
            int h=Math.min(height[left],height[right]);

            System.out.println( "width is  :" +width );
            System.out.println("h is: "+ h);

            int area=width*h;

            if(area>maxArea){
                maxArea=area;

            }
            System.out.println("area is: "+ area);
            System.out.println("area is: "+ maxArea);
            
            if(height[left]<height[right]){
                left++;

            }else{
                right--;
            }
        }
    return maxArea; 
    }
    public static void main(String[] args) {
      int [] arr={1,8,6,2,5,4,8,3,7};
      int result=maxArea(arr);
      System.out.println("the max area is "+ result);
    }
}
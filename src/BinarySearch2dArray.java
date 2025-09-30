public class BinarySearch2dArray {
    public static void main(String[] args){

        int [][] array2D = {{1,2,4}, {5,6,7}, {8,9,10} };
        int target = 4;

        int rows = array2D.length;
        int cols = array2D[0].length;
        int leftP = 0;
        int rightP = rows*cols - 1;

        while(leftP <= rightP){
            int midP = leftP + (rightP - leftP)/2;
            int row = midP / cols;
            int col = midP % cols;
            int midValue = array2D[row][col];

            if(midValue==target){
                System.out.println("Target "+target+" found at row  "+row+" and column "+col);
                break;
            }else if(midValue<target){
                leftP = midP + 1;
            }else {
                rightP = midP - 1;

            }

        }

    }
}

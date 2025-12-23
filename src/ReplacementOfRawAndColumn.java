public class ReplacementOfRawAndColumn {

    public static int[][] tranpose(int[][] array) {
        int [][] newArray = new int [array[0].length][array.length];
        for(int count = 0;count < array.length;count++){
            for(int counter = 0;counter < array[count].length;counter++){
                newArray[count][counter]=array[counter][count];
            }
        }
        return newArray;
    }
}

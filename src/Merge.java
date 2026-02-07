
public class Merge {
	/*
	 * a and b are ascendingly int sorted array
	 * three pointers i,j and k
	 * compares each element of the both array and append the smaller element into result array
	 */
	
	public static int[] mergeArrays(int[] a , int [] b) {
		if(a==null || b==null ) {
			throw new IllegalArgumentException(" An array is  null.");
		}
        int[] result = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
		while(i < a.length  && j < b.length ) {
			if(a[i]<= b[j]) {
				result[k] = a[i];
				i++;
			}
			else {
				result[k] = b[j];
				j++;
			}
			k++;
				
		}
		while (i < a.length) {
		    result[k] = a[i];
		    i++;
		    k++;
		}

		while (j < b.length) {
		    result[k] = b[j];
		    j++;
		    k++;
		}


        return result;
	}
}

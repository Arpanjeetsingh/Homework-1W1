import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MergeTest {
	@Test 
	void mergesortedArrays() {
		int [] a = {1, 3 , 7 , 20 , 32	};
		int [] b = {2,3,5,9};
        int[] result = Merge.mergeArrays(a, b);
		assertArrayEquals(new int[]{1, 2, 3, 3, 5, 7, 9 , 20 , 32}, result);
	}
	 @Test
	    void handlesEmptyArray() {
	        int[] a = {};
	        int[] b = {1, 2, 3};

	        int[] result = Merge.mergeArrays(a, b);

	        assertArrayEquals(new int[]{1, 2, 3}, result);
	    }
	 @Test
	    void throwsWhenNull() {
	        assertThrows(IllegalArgumentException.class, () -> Merge.mergeArrays(null, new int[]{1}));
	        assertThrows(IllegalArgumentException.class, () -> Merge.mergeArrays(new int[]{1}, null));
	    }	

	 
	 
}

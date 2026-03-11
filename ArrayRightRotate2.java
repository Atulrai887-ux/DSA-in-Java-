import java.util.Arrays;

public class ArrayRightRotate2 
{
	static void rotate(int[] arr) 
	{
		int j = arr.length - 1;
		int last = arr[j];
		for(int i = j - 1; i >= 0; i--)
		{
			arr[i + 1] = arr[i];
		}
		arr[0] = last;
	}
	
	public static void main(String[] args) 
	{
		int[] arr = {10, 20, 30, 40, 50, 60, 70};
		System.out.println("Before : "+Arrays.toString(arr));
		rotate(arr);
		System.out.println("After  : "+Arrays.toString(arr));
	}
}

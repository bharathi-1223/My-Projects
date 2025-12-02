package Arrays;

public class SortingCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] arr= {1,4,6,7};
boolean sorted=true;
for(int i=0;i<arr.length-1;i++)
{
	if(arr[i]>arr[i+1])
	{
		sorted=false;
		break;
	}
}

System.out.println("sorted : " +sorted);
	}

}

import java.util.ArrayList;
public class Main
{
	public static void main(String[] args) {
		/*
		int [] arr = new int[3]; = 크기가 3인 배열 선언
		arr[0] = 5;              = 인덱스 0에 5대입
		arr[1] = 10;             = 인덱스 1에 10대입
		arr[2] = 15;             = 인덱스 2에 15대입
		위아래 둘 다 같은 코드다
		*/
		
		//문제 1 배열의 두번 째 값 출력
        int[] arr = {5, 10, 15};
		System.out.println(arr[1]);
		
		///문제2 다음의 출력 결과는?
		int[] arr2 = {3, 6, 9};
		System.out.println(arr2[0]);
		System.out.println(arr2[2]);
		
		//크기가 4인 정수형 배열 nums를 선언 하세요
	    int[] num = new int[4];
		
		//다음 배열의 첫 번째 값을 100으로 바꾸는 코드로 쓰세요
	    arr[0] = 100;
	    System.out.println(arr[0]);
	    
	    //배열의 모든 값을 한 줄씩 출력하도록 빈칸을 채우세요
	    String[] arr3 = {"성", "일", "인"};
	    
	    for(int i = 0; i < arr3.length; i++){
	        System.out.println(arr3[i]);
	    }
	    
	    //문자열을 저장하는 리스트 foods를 선언하세요
	    ArrayList<String> foods = new ArrayList<>();
		
		//딸기 바나나 저장
		foods.add("딸기");
		foods.add("바나나"); 
		
		System.out.println(foods.get(1));
		
		
		ArrayList<String> list = new ArrayList<>();
		
		list.add("김밥");
		list.add("떡복이");
		
		System.out.println(list.get(1));
		
		list.set(1, "떡볶이");
		
		System.out.println(list.get(1));
		
		System.out.println(list.size());
	}
}

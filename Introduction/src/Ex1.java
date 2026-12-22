import java.util.Scanner;

//8. Tính giai thừa và tổng dãy số
//Nhập một số n, dùng vòng lặp for hoặc while để tính n! và tổng 1 + 2 + ... + n.
public class Ex1 {
	public static void main(String[] args) {
		Scanner ip = new Scanner(System.in);
		System.out.printf("Nhập vào số bạn muốn tính giai thừa n: ");
		String s = ip.nextLine();
		int n = Integer.parseInt(s);
		int result = 1;
		while (n != 0) {
			if (n == 1) {
				result = 1;
				break;
			}
			for (; n > 0; n--) {
				if (n == 0)
					break;
				result *= n;
			}
		}
		System.out.printf("Kết quả của %s giai thừa là %d", s, result);
		ip.close();
		int i = 0;
		outer: while (i < 2) {
			i++;
			for (int j = 1; j <= 3; j++) {
				if (j == 2)
					continue outer;
				System.out.print(j + " ");
			}
			System.out.print("End ");
		}
	}

}

void main() {

    FileComponent fileComponent = new FileComponent();
    fileComponent.CreateFile();
    fileComponent.WriteFile();
    String answer = fileComponent.ReadFile();

    IO.println(answer);

    int try_count = 0;
    int count_letters = 0;
    boolean flag = true;
    IO.println(String.format("Start Project..."));
    for(int i = 0; i < answer.length(); i++) {
        IO.print("_ ");
    }

    while(flag){
        IO.println( " ");
        Scanner input = new Scanner(System.in);
        char letter_try = input.next().charAt(0);

        if(letter_try == answer.charAt(count_letters)) {
            count_letters++;
            for(int j = 0; j <= answer.length() - 1; j++) {
                if(count_letters > j) {
                    IO.print(answer.charAt(j) + " ");
                }
                else {
                    IO.print("_ ");
                }
            }
        }
        else {
            if(try_count <= 5) {
                IO.println("You lose!!!");
                break;
            }
            else {
                try_count ++;
                IO.println("X");

                }
            }
         if( count_letters == answer.length()) {
            flag = false;
            IO.println(" ");
            IO.println("You win");
            IO.println("Fail counts:" + try_count);
            break;
        }

    }
}

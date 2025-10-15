import java.util.Scanner;
public class Task{
  public static void main(String [] args){
Scanner input = new Scanner(System.in);

for(int count = 1; count <= 100; count++){
if(count % 2 == 0){
System.out.print(count + " ");
}
}
System.out.println();
System.out.println();

for(int i = 50; i <= 100; i++){
if(i % 3 == 0){
System.out.print(i + " ");
}
}
System.out.println();
System.out.println();

for(int number = 100; number >= 1; number --){
System.out.print(number + " ");
}
System.out.println();
System.out.println();

for(int number = 1; number <= 20; number ++){
int total = number * number;
System.out.print(total + " ");
}
System.out.println();
System.out.println();

for(int number = 1; number <= 50; number ++){
if(number % 3 == 0){
System.out.print(number + " ");
}
}
System.out.println();
System.out.println();

for(int number = 1; number <= 100; number ++){
if(number % 3 == 0 && number % 5 == 0){
System.out.print(number + " ");
}
}
System.out.println();
System.out.println();
int count = 1;
for(int number = 1; number <= 100; number ++){
if(number % 7 == 0){
count++;
System.out.print(count + " ");
}
}
System.out.println();
System.out.println();

int sum = 0;
for(int number = 1; number <= 50; number++){
sum = sum + number;
System.out.print(sum + " ");
}

System.out.println();
System.out.println();

int product = 1;
for(int number = 1; number <= 10; number++){
product = product * number;
System.out.print(product + " ");
}
System.out.println();
System.out.println();

for(char letters = 'A'; letters <= 'Z'; letters++){
System.out.print(letters + " "); 
}
System.out.println();
System.out.println();

int number = 7;
int result = 0;
for(int i = 0; i <= 12; i++){
System.out.println(number + " * " + i + " = " + (number * i) + result);
}

System.out.println();
System.out.println();

String text = "Nelson";
        for (int i = 0; i < text.length(); i++) {
            System.out.println(text.charAt(i)); 
}

System.out.println();
System.out.println();

String word = "chukwuebuka";
char letter ='e';
int plus = 0;
for(int a = 0; a < word.length(); a++){
if(word.charAt(a) == letter){
plus++;
}
}
System.out.print(plus);

System.out.println();
System.out.println();


int [] num = new int [4];
int largest = num[0];


for(int x = 0; x <= 4; x++){
System.out.print("Enter number: ");
int num = input.nextInt();
}

if(num[1] > largest){
largest = num[1];
}

if(num[2] > largest){
largest = num[2];
}

if(num[3] > largest){
largest = num[3];
}

else if(num[4] > largest){
largest = num[4];
}
for(int x = 0; x <= 4;x++){
System.out.print(largest[x] + " ");
} 
}
}
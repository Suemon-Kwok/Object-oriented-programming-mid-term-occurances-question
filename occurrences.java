/*
Object oriented programming Midterm question 6


Write the method
int occurrences(int nb, int[] numbers)
that finds the number of occurrences of the integer specified as the first parameter in the array of integers that is specified as the second parameter. 
 
For example:
Test	Result
int[] numbers = {1,2,3,4,5}; int nb=2;
System.out.println(nb+" occurs "+occurrences(nb,numbers)+" times in "+Arrays.toString(numbers));	2 occurs 1 times in [1, 2, 3, 4, 5]

int[] numbers = {1,5,3,4,1}; int nb=1;
System.out.println(nb+" occurs "+occurrences(nb,numbers)+" times in "+Arrays.toString(numbers));	1 occurs 2 times in [1, 5, 3, 4, 1]

int[] numbers = {1,1,1,1,1}; int nb=1;
System.out.println(nb+" occurs "+occurrences(nb,numbers)+" times in "+Arrays.toString(numbers));	1 occurs 5 times in [1, 1, 1, 1, 1]


Starter code

int occurrences(int nb, int[] numbers)
{
    
    return 0;   
   
}
*/



int occurrences(int nb, int[] numbers)
{
    int count = 0;
    for (int number : numbers) {
        if (number == nb) {
            count++;
        }
    }
    return count;
}

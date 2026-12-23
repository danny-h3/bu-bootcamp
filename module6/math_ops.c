#include <stdio.h>

void print_math(int a, int b) {
    long long sum = (long long) a + b;
    long long product = (long long) a * b;

    printf("Sum:     %lld\n", sum);
    printf("Product: %lld\n", product);
}

int main(void) {
    int first_num;
    int second_num;

    printf("Enter first number:  ");
    if (scanf("%d", &first_num) != 1) {
        printf("Please enter an integer! Try again ... \n");
        return 1;
    }

    printf("Enter second number: ");
    if (scanf("%d", &second_num) != 1) {
        printf("Please enter an integer! Try again ... \n");
        return 1;
    }

    print_math(first_num, second_num);
    return 0;
}

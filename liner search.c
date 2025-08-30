#include <stdio.h>

int main() {
    int a[100], n, i, key;

    printf("ENTER HOW MANY NUMBERS: ");
    scanf("%d", &n);

    if(n < 1 || n > 100) {
        printf("Invalid number of elements. Must be between 1 and 100.\n");
        return 1;
    }
 
    printf("ENTER %d NUMBERS:\n", n);
    for(i = 0; i < n; i++) {
        scanf("%d", &a[i]);
    }

    printf("\nENTER NUMBER TO SEARCH: ");
    scanf("%d", &key);

    for(i = 0; i < n; i++) {
        if(a[i] == key) {
            printf("Found at position %d\n", i + 1);
            return 0;
        }
    }

    printf("NOT FOUND\n");
    return 0;
}
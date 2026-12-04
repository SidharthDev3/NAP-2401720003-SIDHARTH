package main

import "fmt"

func main() {
	fmt.Print("Enter no:of elements -> ")
	var n int
	fmt.Scan(&n)
	arr := make([]int, n)
	fmt.Printf("Enter %v elements\n", n)
	for i := 0; i < n; i++ {
		fmt.Scan(&arr[i])
	}
	fmt.Println("Original slice:", arr)

	for i := 0; i < n/2; i++ {
		arr[i], arr[n-1-i] = arr[n-1-i], arr[i]
	}
	fmt.Println("Reversed slice:", arr)

	sum := 0
	for i := 0; i < n; i++ {
		sum += arr[i]
	}

	var avg float64
	if n > 0 {
		avg = float64(sum) / float64(n)
	}

	fmt.Println("Sum:", sum)
	fmt.Printf("Average: %.2f\n", avg)

	count := map[string]int{
		"even": 0,
		"odd":  0,
	}
	for i := 0; i < n; i++ {
		if arr[i]%2 == 0 {
			count["even"]++
		} else {
			count["odd"]++
		}
	}
	fmt.Println("Even count:", count["even"])
	fmt.Println("Odd count:", count["odd"])
}

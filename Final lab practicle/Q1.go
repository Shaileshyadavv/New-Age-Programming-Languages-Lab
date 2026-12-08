package main

import "fmt"

func main(){
	var n int
	fmt.Scan(&n)
	 arr := make([]int, n)

	for i := 0; i<n; i++{
		fmt.Scan(&arr[i])

	}
	fmt.Println("Slice : ", arr)

	max, min := arr[0], arr[0]

	for i:= 0; i<n; i++ {
		if arr[i] > max{
			max = arr[i]
		}
		if arr[i] < min{
			min = arr[i]
		}
	}
	fmt.Println("largest : ",max)
	fmt.Println("Smallest : ", min)

	freq := make(map[int]int)

    for i := 0; i < n; i++ {
        freq[arr[i]]++
    }

	fmt.Println("Frequency : ")
	for num,count := range freq {
		fmt.Println(num, ":", count)
	}
	var index int
	fmt.Scan(&index)

	if index < 0 || index >= len(arr) {
		fmt.Println("Invalid index")
	}else{
		arr = append(arr[:index], arr[index+1:]...)
		fmt.Println("Updated slice : ", arr)
	}
}
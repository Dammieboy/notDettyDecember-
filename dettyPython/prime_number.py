def prime_numbers():

    max_num = int(input("Enter a number: "))
    print("Prime numbers from 1 to", max_num," ")
 
    for num in range(1, max_num + 1):
    
        count = 0
        
        for divisor in range(1, num + 1):
            if num % divisor == 0:
                count += 1
        
        if count == 2:
            print(num)

prime_numbers()


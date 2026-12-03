def equivalent_collection():
    collection = []
    
    number = int(input("Enter a number: "))
    for number in range(1,number):
        
        if number % 2 == 0:
            collection.append("True")
        else:
            collection.append("False")
            

    return collection

print(equivalent_collection())


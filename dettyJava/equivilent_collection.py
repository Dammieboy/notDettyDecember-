def equivalent_collection():
    collection = []
    count = int(input("Enter any number  "))

    for count in range(count):
        number = int(input("Enter a number: "))
        collection.append(number)
        
        if number % 2 == 0:
            print("True")
        else:
            print("False")


equivalent_collection()


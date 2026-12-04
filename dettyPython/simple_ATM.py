balance = 1000.00
pin = "4567"
pin_authenticated = False
choice = 0

for attempt in range(1, 4):
    entered_pin = input("Enter your PIN: ")

    if entered_pin == pin:
        pin_authenticated = True
        print("PIN accepted!\n")
        break
    else:
        print("Incorrect PIN. Attempts remaining: " + str(3 - attempt))

if not pin_authenticated:
    print("Too many failed attempts. Card locked.")
else:
    while choice != 4:
        print("\n--- ATM Menu ---")
        print("1. Check Balance")
        print("2. Deposit")
        print("3. Withdraw")
        print("4. Exit")

        choice = int(input("Choose an option: "))

        match choice:
            case 1:
                print("Current Balance: ₦" + str(balance))
                break
            case 2:
                deposit = float(input("Enter deposit amount: "))
                if deposit > 0:
                    balance += deposit
                    print("Deposited ₦" + str(deposit) + ". New balance: ₦" + str(balance))
                    
                else:
                    print("Invalid amount.")
                    break
         
            case 3:
                withdraw = float(input("Enter withdrawal amount: "))
                if 0 < withdraw <= balance:
                    balance -= withdraw
                    print("Withdrew ₦" + str(withdraw) + ". New balance: ₦" + str(balance))
                else:
                    print("Insufficient funds or invalid amount.")
                    break
                
            case 4:
                print("Thank you for using the ATM. Goodbye!")
                break
                
            case _:
                System.out.println("Invalid choice. Please select 1, 2, 3, or 4.");
                break;


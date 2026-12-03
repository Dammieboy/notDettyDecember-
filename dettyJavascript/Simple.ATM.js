let balance = 1000.00;
const pin = "4567";
let pinAuthenticated = false;
let choice = 0;


for (let attempt = 1; attempt <= 3; attempt++) {
    const enteredPin = prompt("Enter your PIN:");

    if (enteredPin === pin) {
        pinAuthenticated = true;
        alert("PIN accepted!");
        break;
    } else {
        alert("Incorrect PIN. Attempts remaining: " + (3 - attempt));
    }
}


if (!pinAuthenticated) {
    alert("Too many failed attempts. Card locked.");

} 

else {
    
    while (choice !== 4) {
        const menu = "--- ATM Menu ---\n" +
                     "1. Check Balance\n" +
                     "2. Deposit\n" +
                     "3. Withdraw\n" +
                     "4. Exit\n\n" +
                     "Choose an option:";

        choice = parseInt(prompt(menu));

        switch (choice) {
            case 1:
                alert("Current Balance: $" + balance);
                break;
            case 2:
                const deposit = parseFloat(prompt("Enter deposit amount:"));
                if (deposit > 0) {
                    balance += deposit;
                    alert("Deposited $" + deposit + ". New balance: $" + balance);
                } else {
                    alert("Invalid amount.");
                }
                break;
            case 3:
                const withdraw = parseFloat(prompt("Enter withdrawal amount:"));
                if (withdraw > 0 && withdraw <= balance) {
                    balance -= withdraw;
                    alert("Withdrew $" + withdraw + ". New balance: $" + balance);
                } else {
                    alert("Insufficient funds or invalid amount.");
                }
                break;
            case 4:
                alert("Thank you for using the ATM. Goodbye!");
                break;
            default:
                alert("Invalid choice. Please try again.");
        }
    }
}


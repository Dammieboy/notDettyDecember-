function primeNumbers() {
    const max = Number(prompt("Enter a number: "));

    console.log("Prime numbers from 1 to " + max + ":");

    for (let num = 1; num <= max; num++) {
        let count = 0;

        for (let divisor = 1; divisor <= num; divisor++) {
            if (num % divisor === 0) {
                count++;
            }
        }

        if (count === 2) {
            console.log(num);
        }
    }
}

primeNumbers();


def convert_to_upper(text):
    lowercase = "abcdefghijklmnopqrstuvwxyz"
    uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    result = ""

    for letter in text:
        if letter in lowercase:
            position = lowercase.index(letter)
            result += uppercase[position]
        else:
            result += letter

    return result

message = "The lord is good"

print("Uppercase:", convert_to_upper(message))

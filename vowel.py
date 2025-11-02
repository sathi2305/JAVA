# Program to count the number of vowels in a string

# Take input from the user
text = input("Enter a string: ")

# Define vowels
vowels = "aeiouAEIOU"

# Initialize counter
count = 0

# Loop through each character
for char in text:
    if char in vowels:
        count += 1

# Display result
print(f"Number of vowels in '{text}' is: {count}")

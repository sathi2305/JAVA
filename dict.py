# Dictionary Example

student = {
    "name": "John",
    "age": 20,
    "course": "Python"
}

print("Dictionary:", student)
print("Name:", student["name"])

# Add and update values
student["age"] = 21
student["grade"] = "A"
print("Updated Dictionary:", student)

# Loop through dictionary
for key, value in student.items():
    print(f"{key}: {value}")

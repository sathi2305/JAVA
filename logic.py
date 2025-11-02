# Logical Operators in Python

x = int(input("Enter first number: "))
y = int(input("Enter second number: "))

print("\n--- Logical Operations ---")

# 'and' operator
if x > 0 and y > 0:
    print("Both numbers are positive.")
else:
    print("At least one number is not positive.")

# 'or' operator
if x > 0 or y > 0:
    print("At least one number is positive.")
else:
    print("Both numbers are not positive.")

# 'not' operator
print("Negation example:")
print("not(x > y) =", not(x > y))

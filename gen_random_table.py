import random

out_file = "rand.java"   # Randomlookup

N = 1 << 15  # 2^15 = 32768

values = [random.randint(0, 255) for _ in range(N)]

# Convert to Java octal escapes: \0 to \377
octal_escapes = ''.join(f'\\{v:o}' for v in values)

java_string = f'public static final String lookupRand256 = "{octal_escapes}";'

with open(out_file, "w") as f:
    f.write("".join(java_string))

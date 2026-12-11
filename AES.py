# pip install pycryptodome
from Crypto.Cipher import AES
from Crypto.Random import get_random_bytes
from Crypto.Util.Padding import pad, unpad

choice = int(input("Select AES Type (128/192/256): "))

if choice == 128:
    key_size = 16
elif choice == 192:
    key_size = 24
elif choice == 256:
    key_size = 32
else:
    print("Invalid AES Type")
    exit()

key = get_random_bytes(key_size)
iv = get_random_bytes(16)

print("1. Encryption")
print("2. Decryption")

operation = int(input("Select Operation: "))

if operation == 1:
    message = input("Enter Plain Text: ").encode()

    cipher = AES.new(key, AES.MODE_CBC, iv)
    ciphertext = cipher.encrypt(pad(message, AES.block_size))

    print("Key:", key.hex())
    print("IV:", iv.hex())
    print("Encrypted Text:", ciphertext.hex())

elif operation == 2:
    key = bytes.fromhex(input("Enter Key: "))
    iv = bytes.fromhex(input("Enter IV: "))
    ciphertext = bytes.fromhex(input("Enter Encrypted Text: "))

    cipher = AES.new(key, AES.MODE_CBC, iv)
    plaintext = unpad(cipher.decrypt(ciphertext), AES.block_size)

    print("Decrypted Text:", plaintext.decode())

else:
    print("Invalid Operation")

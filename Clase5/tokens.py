import sys
import random
import string

def main():
    if len(sys.argv) < 2:
        print("Uso: python tokens.py <n>")
        sys.exit(1)

    n = int(sys.argv[1])

    # 1) Generar "cadenota" (lista de chars) de tamaño n*4: 3 letras + espacio
    cadenota = [''] * (n * 4)

    for p in range(n):
        base = p * 4
        cadenota[base]     = random.choice(string.ascii_uppercase)
        cadenota[base + 1] = random.choice(string.ascii_uppercase)
        cadenota[base + 2] = random.choice(string.ascii_uppercase)
        cadenota[base + 3] = ' '

    posiciones = []
    for i in range(len(cadenota) - 2):
        if cadenota[i] == 'I' and cadenota[i + 1] == 'P' and cadenota[i + 2] == 'N':
            posiciones.append(i)

    ocurrencias = len(posiciones)

    print(f"El numero de veces que se encontró 'IPN' es: {ocurrencias}")
    if ocurrencias > 0:
        print("Posiciones (indice en la cadenota): " + ", ".join(map(str, posiciones)))

if __name__ == "__main__":
    main()


    

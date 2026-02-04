from functools import reduce

lista = [85, 40, 72, 95, 30, 68, 55, 100]

#--------------------------------------------------------------
# Usando Map

def elevar_al_cuadrado(numero):
    return numero ** 2

numero_al_cuadrado = list(map(elevar_al_cuadrado, lista))
print(numero_al_cuadrado)

""""
# Salida esperada:
[7225, 1600, 5184, 9025, 900, 4624, 3025, 10000]
Map aplica la función elevar_al_cuadrado a cada elemento de la lista.
"""

#--------------------------------------------------------------
# Usando Filter

def es_mayor_que_cincuenta(numero):
    return numero >= 50

numeros_mayores_que_cincuenta = list(filter(es_mayor_que_cincuenta, lista))
print(numeros_mayores_que_cincuenta)

""""
# Salida esperada:
[85, 72, 95, 68, 55, 100]
Filter selecciona los números mayores o iguales a 50 de la lista.
Aquellos números que no cumplen la condición son descartados.
"""

#--------------------------------------------------------------
# Usando Reduce

def sumar_todos_los_numeros(acumulador, numero):
    return acumulador + numero

suma_de_todos_los_numeros = reduce(sumar_todos_los_numeros, lista)
print(suma_de_todos_los_numeros)

""""
# Salida esperada:
545
Reduce acumula la suma de todos los números en la lista, devolviendo un único valor final.
La operación que realiza a los primeros dos elementos es sumar, luego suma el resultado
con el siguiente elemento, y así sucesivamente hasta procesar toda la lista.
"""

#--------------------------------------------------------------
# Usando Lambda

numero_al_cuadrado_lambda = list(map(lambda numero: numero ** 2, lista))
print(numero_al_cuadrado_lambda)
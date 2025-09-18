package com.guerra.actividad2funcional;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Actividad2Funcional {

    public static void main(String[] args) {
        List<Alumno> alumnos = Arrays.asList(
                new Alumno("Ana", 8.5, "Matemáticas"),
                new Alumno("Luis", 6.0, "Física"),
                new Alumno("Marta", 9.0, "Matemáticas"),
                new Alumno("Juan", 7.5, "Física"),
                new Alumno("Lucía", 5.5, "Química"),
                new Alumno("Pedro", 8.0, "Química")
        );

        List<String> aprobados = alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Alumnos aprobados: " + aprobados);

        double promedio = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0);
        System.out.println("Promedio general: " + promedio);

        Map<String, List<Alumno>> agrupados = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));

        System.out.println("Alumnos por curso:");
        agrupados.forEach((curso, listaAlumnos) -> {
            System.out.println("Curso: " + curso);
            listaAlumnos.forEach(a -> System.out.println("  " + a));
        });
        List<Alumno> top3 = alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("Top 3 alumnos:");
        top3.forEach(a -> System.out.println("  " + a));
    }
}

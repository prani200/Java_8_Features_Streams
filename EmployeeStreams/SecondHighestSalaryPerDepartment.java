Map<String, Optional<Employee>> result =
    employees.stream()
        .collect(Collectors.groupingBy(
            Employee::getDept,

            Collectors.collectingAndThen(
                Collectors.toList(),

                list -> list.stream()
                    .sorted(
                        Comparator.comparingDouble(
                            Employee::getSalary
                        ).reversed()
                    )
                    .skip(1)
                    .findFirst()
            )
        ));

//Notice that collectingAndThen() collects a List first, but its final result is Optional<Employee>.

//That's why the Map is declared as:
//Map<String, Optional<Employee>>

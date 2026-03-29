# Smart Container: Introduction to Generics (JavaBasics_Task_281_V0.1)

## 📖 Description
Generic types are a powerful feature in Java that allows classes and methods to operate on objects of various types while providing compile-time type safety. This project evolves the previous "Universal Storage" into a **SmartBox**. By using the placeholder `<T>`, we define a container that locks into a specific type upon instantiation. This eliminates the need for manual type casting and prevents `ClassCastException` at runtime, which is a core principle in modern Java development and framework design (like Spring Data JPA).

## 📋 Requirements Compliance
- **Generic Type Parameter**: Implemented `SmartBox<T>` to handle abstract data types.
- **Type Safety**: Demonstrated that the container enforces specific types (e.g., `Integer`) at compile-time.
- **Autoboxing Support**: Leveraged Java's ability to automatically convert primitive `int` to `Integer` object.
- **Clean Architecture**: Maintained strict separation between the generic logic and the application launcher.

## 🚀 Architectural Stack
- Java 8+ (Generics, Type Erasure, Autoboxing)

## 🏗️ Implementation Details
- **SmartBox<T>**: The generic class template for type-safe storage.
- **BoxLauncherApp**: The entry point illustrating the usage of an integer-specific box.

## 📋 Expected result
```text
42
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_281/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── SmartBox.java
    │                 └── BoxLauncherApp.java
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class BoxLauncherApp {

    public static void main(String[] args) {
        SmartBox<Integer> intBox = new SmartBox<>();
        intBox.store(42);
        Integer value = intBox.getContents();
        System.out.println(value);
    }
}
```
```java
package com.yurii.pavlenko;

public class SmartBox<T> {

    private T contents;

    public void store(T item) {
        this.contents = item;
    }

    public T getContents() {
        return contents;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)

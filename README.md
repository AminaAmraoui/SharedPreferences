# SharedPreferences — Android Example

A pedagogical example demonstrating the use of `SharedPreferences` in Android
to persist simple key-value data across application sessions.

## 🎯 Learning Objectives

By studying this example, students will be able to:

- Initialize a `SharedPreferences` instance within an Activity
- Read persisted values at application startup
- Write and update values using a `SharedPreferences.Editor`
- Refresh the user interface to reflect persisted state

## 📱 Application Behavior

1. The user enters their name in a text field.
2. Upon clicking the button, the name is saved to `SharedPreferences`.
3. The welcome message is updated immediately in the UI.
4. On subsequent launches, the persisted name is retrieved and displayed automatically.

## 🧩 Key Concepts

### Initialization
```java
SharedPreferences sh = getSharedPreferences("MyPreferences", MODE_PRIVATE);
```

| Parameter | Description |
|-----------|-------------|
| `"MyPreferences"` | Name of the preferences file (created automatically by the system) |
| `MODE_PRIVATE` | Access restricted to this application only |

### Reading a Value
```java
String name = sh.getString("name", ""); // key = "name", default value = ""
```

### Writing a Value
```java
SharedPreferences.Editor editor = sh.edit();
editor.putString("name", value);
editor.commit(); // or editor.apply() for asynchronous writing
```

> **`commit()` vs `apply()`**
>
> | Method | Behavior | Return value |
> |--------|----------|--------------|
> | `commit()` | Synchronous write — blocks the calling thread | `boolean` (success/failure) |
> | `apply()` | Asynchronous write — does not block the UI thread | `void` |
>
> `apply()` is generally preferred unless the result of the write operation
> must be confirmed immediately.  
> See the [official documentation](https://developer.android.com/reference/android/content/SharedPreferences.Editor).


## 📂 Project Structure
```
app/
└── src/main/
    ├── java/com/example/sharedpreferences/
    │   └── MainActivity.java
    └── res/layout/
        └── activity_main.xml
```

## 🔧 Requirements

- Android Studio (latest stable release recommended)
- Minimum SDK: API 21 (Android 5.0 Lollipop)
- Language: Java

## 📚 Official References

- [Save key-value data — Android Developers](https://developer.android.com/training/data-storage/shared-preferences)
- [SharedPreferences API Reference](https://developer.android.com/reference/android/content/SharedPreferences)
- [SharedPreferences.Editor API Reference](https://developer.android.com/reference/android/content/SharedPreferences.Editor)
- [Data and file storage overview](https://developer.android.com/training/data-storage)

## 👩‍🏫 Author

Android Development Course — Pedagogical Example.

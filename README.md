# Лабораторная работа №10. UML-моделирование

**Макашова Дарья, 9 группа**

## Университетская информационная система

Консольная программа на Java для работы со сведениями об университете, научными сотрудниками, преподавателями, учебными курсами и научными проектами.

### Предметная область

| Классы | Основные атрибуты |
|---|---|
| University | name, faculties, employees, courses, projects |
| Faculty, Institute | name, dean, address |
| Employee | id (социальный код), name, email |
| AdministrativeEmployee | Наследует Employee |
| ResearchAssociate, Lecturer | fieldOfStudy, institutes, participations, courses |
| Project, Participation | name, startDate, endDate, project, hours |
| Course | id, name, weeklyHours |

Университет состоит из факультетов (композиция), факультет — из кафедр (композиция). Декан факультета является сотрудником университета. Employee — абстрактный класс, от которого наследуются AdministrativeEmployee и ResearchAssociate. Lecturer является разновидностью ResearchAssociate. Связь сотрудника с проектом представлена классом Participation, в котором хранится число часов работы.

Число сотрудников определяется методом `getEmployeeCount()`. Курс имеет уникальный номер в университете.

## UML-диаграммы

Модели созданы в PlantUML (альтернативном средстве UML-моделирования). Исходники моделей доступны для редактирования.

- [Диаграмма классов](uml/class-diagram.png) ([модель](uml/class-diagram.puml))
- [Диаграмма прецедентов](uml/use-case.png) ([модель](uml/use-case.puml))
- [Диаграмма последовательностей](uml/sequence.png) ([модель](uml/sequence.puml))
- [Диаграмма активностей](uml/activity.png) ([модель](uml/activity.puml))
- [Диаграмма классов после обратного инжиниринга](uml/class-reverse.png) ([модель](uml/class-reverse.puml))

Диаграммы последовательностей и активностей описывают один прецедент — добавление участия в проекте.

### Реализованные прецеденты

| Действие | Методы |
|---|---|
| Просмотреть сведения об университете | University.printInfo() |
| Зарегистрировать научного сотрудника | University.findInstitute(), University.registerEmployee() |
| Добавить участие в проекте | University.recordParticipation(), ResearchAssociate.participate() |
| Назначить курс преподавателю | University.assignCourse(), Lecturer.assignCourse() |

Это учебная программа: данные хранятся в памяти, роли показаны на диаграмме прецедентов, авторизация не реализована. Начальные данные демонстрационные.

## Сборка и запуск

Требуется JDK 17 или новее. Используется стандартная библиотека Java; дополнительные зависимости не нужны.

PowerShell (Windows):

```powershell
chcp 65001
New-Item -ItemType Directory -Force out
javac -encoding UTF-8 -parameters -d out (Get-ChildItem src -Filter *.java).FullName
java -cp out Main
```

Linux / macOS:

```bash
mkdir -p out
javac -encoding UTF-8 -parameters -d out src/*.java
java -cp out Main
```

Для запуска в IntelliJ IDEA нужно открыть папку проекта, выбрать JDK, отметить `src` как Sources Root и запустить метод `main` в классе `Main`.

### Результат выполнения

В ходе запуска зарегистрирован новый сотрудник, добавлено участие в проекте на 24 часа, назначен учебный курс. Число сотрудников увеличилось с трёх до четырёх.

![Изображение текста фактического консольного запуска](screenshots/run.png)

[Текстовый журнал запуска](screenshots/run.txt).

Изображение построено из реального журнала запуска; это не скриншот IDE.

## Генерация кода и обратный инжиниринг

Генератор `tools/generate.py` создаёт заготовки Java-классов из исходной модели `uml/class-diagram.puml`. Сгенерированные заготовки дополнены реализацией методов и консольным вводом/выводом; итоговые классы находятся в `src`.

```bash
python tools/generate.py
```

Для обратного инжиниринга скрипт `tools/ReverseModel.java` считывает метаданные скомпилированных классов через Java Reflection и формирует новую диаграмму. Выполнять после компиляции.

Linux / macOS:

```bash
java -cp out tools/ReverseModel.java out > uml/class-reverse.puml
python tools/check_model.py
```

PowerShell:

```powershell
java -cp out tools/ReverseModel.java out | Set-Content -Encoding utf8 uml/class-reverse.puml
python tools/check_model.py
```

Проверка подтверждает совпадение всех 11 классов, атрибутов, конструкторов и сигнатур методов. Java Reflection определяет наследование, типы полей и связи, но не восстанавливает точные ограничения кратности и семантику композиции/агрегации без дополнительной информации. Они указаны на исходной диаграмме.

Для просмотра и повторной отрисовки моделей можно использовать PlantUML.

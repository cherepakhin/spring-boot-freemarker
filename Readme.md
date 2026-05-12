# Примитивный проект со Spring Boot MVC, Freemarker    

Основная цель изучение работы связки Spring Boot MVC и __Freemarker__.

````shell
echo $JAVA_HOME
````
/usr/lib/jvm/java-1.8.0-openjdk-amd64

````shell
mvn spring-boot:run
````

с Java 11 тоже работает

````shell
export JAVA_HOME=/usr/lib/jvm/java-1.11.0-openjdk-amd64
````

[http://127.0.0.1:8080/](http://127.0.0.1:8080/)

[http://127.0.0.1:8080/employee/id/1](http://127.0.0.1:8080/employee/id/1)

![empl](doc/empl.png)

[http://127.0.0.1:8080/team/1](http://127.0.0.1:8080/team/1)

![team](doc/team.png)

Возвращаются не имена template, а ModelAndView.

````java
	@GetMapping("/employees/{name}")
	public ModelAndView welcome(@PathVariable String name) {
		ModelAndView mv = new ModelAndView();
		// Placeholders, later used in template file
		mv.addObject("name", name);
		mv.addObject("location", "India");
		// Template file name
		mv.setViewName("welcome");
		return mv;
	}

````

Использован org.springframework.boot:spring-boot-starter-freemarker

Демонстрация  работы со списком в [team.ftlh](src/main/resources/templates/team/team.ftlh).

![team](doc/team.png)

![index](doc/index.png)

![show_team](doc/show_team.png)

![show_employee_team](doc/show_employee.png)
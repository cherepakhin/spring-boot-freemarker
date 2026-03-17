# Spring Boot MVC, Freemarker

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

[http://127.0.0.1:8080/employees/aaa/](http://127.0.0.1:8080/employees/aaa/)

![empl](doc/empl.png)

[http://127.0.0.1:8080/employees/aaa/team](http://127.0.0.1:8080/employees/aaa/team)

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

В [team.ftlh](src/main/resources/templates/team.ftlh) демонстрация списка.

![team](doc/team.png)
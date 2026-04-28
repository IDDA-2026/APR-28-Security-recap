# Recap on Security (Apr 28)

To test this project you can create a new schema on MySql with the name: `iron_security`
Modify the **application.properties** with your credentials.

## Step 1
[Basic Authentication](https://github.com/IDDA-2026/APR-28-Security-recap/tree/step1)
Adding the dependency in pom.xml is going to enable the security for all endpoints. You can test the basic authentication in postman using this credentials:
![img.png](img.png)
The password is going to be provided by your app when you run it. 

## Step 2
[Basic security configuration](https://github.com/IDDA-2026/APR-28-Security-recap/tree/step2)
This branch starts with the basic configuration class. You can test to modify the endpoints between `/user` and `/videogame` and see what happens.

@smokeor  @regression  @Functional
Feature: Login Function Test 
Background:
Given open the browser 
And go to application 
@positive @TC001
Scenario: user should pass with valid credentials 

When enter valid username
And enter valid password 
Then Click sign-in button 

@Negative @TC002
Scenario: Login should fail with invalid credentials 

When enter invalid username 
And enter valid password 
Then Click sign-in button 

@Negative @TC003
Scenario: login should fail with invalid credentilas 

When enter valid username 
And enter invalid password 
Then click sign-in button  
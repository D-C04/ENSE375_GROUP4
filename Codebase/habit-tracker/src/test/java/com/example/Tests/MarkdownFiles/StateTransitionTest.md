<h1>State Transition Diagram</h1>
<line>

For this testing, we created a state transition graph for the process of logging in. We tracked what events the users will take and how the system will respond to user actions. 



![Screenshot of the graph](DiagramsAndTables/StateTransition.png)
Figure 1: State Transition Graph for Login Functionality



| Current State          | Event                                          | Next State             | System Action                             |
|------------------------|------------------------------------------------|------------------------|-------------------------------------------|
| Wait for credentials   | User enters username and password, then submits | Validating credentials | System checks credentials                 |
| Validating credentials | Credentials are valid                          | Dashboard              | Redirect user to dashboard page           |
| Validating credentials | Username or password is incorrect              | Display error message  | System displays an error message to user  |
| Display error message  | User tries again                               | Wait for credentials   | Remove error, show form                   |

Table 1: tabular representation
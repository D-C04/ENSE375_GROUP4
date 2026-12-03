<h1>Path Testing</h1>
<line>

For path testing, we decided to test the 'signUp' function that is under the UserAuth.java file. This signup function is crucial to verify user credentails and testing if they meet the standard and requirements set by the designer. 

When a user signs up they are asked to provide a username and password which both have to be longer than 8 characters. Username and password must be unique and not taken by other users. Email must also be unique and valid. The Path testing provided goes through all these possibilites and address the paths taken to each possibility. 

[Use this link to view the full function](../../../../../../../src/main/java/com/example/UserAuth.java#25) 


***

**<h3>Test Requirements:</h3>**
+ Find all Prime Paths by:
    + Finding the simple paths of length: 0,1,2,3,4,5,6,7
    + Reducing simple paths to the paths that cannot be extended further without repeating internal nodes
    + Mark paths that end at the end node with “!” 
    + Mark paths that start and end at the same node with “*”

![Screenshot of the graph](DiagramsAndTables/PathTesting.png)
Figure 1: Control Flow Graph of signup function


| Path Length | Paths |
|:-----------:|-------|
| 0 | `[1]`, `[2]`, `[4]`, `[5]`, `[6]`, `[7]`, `[8]`, `[9]`, `[10]`, `[11]`, `[12]`, `[3]!` |
| 1 | `[1,2]`, `[2,3]!`, `[2,4]`, `[4,3]!`, `[4,5]`, `[5,3]!`, `[5,6]`, `[6,3]!`, `[6,7]`, `[7,8]`, `[8,9]`, `[9,3]!`, `[9,10]`, `[10,3]!`, `[8,11]`, `[11,12]`, `[12,3]!` |
| 2 | `[1,2,3]!`, `[1,2,4]`, `[2,4,3]!`, `[2,4,5]`, `[4,5,3]!`, `[4,5,6]`, `[5,6,3]!`, `[5,6,7]`, `[6,7,8]`, `[7,8,11]`, `[7,8,9]`, `[8,9,3]!`, `[8,9,10]`, `[8,11,12]`, `[11,12,3]!`, `[9,10,3]!` |
| 3 | `[1,2,4,3]!`, `[1,2,4,5]`, `[2,4,5,3]!`, `[2,4,5,6]`, `[4,5,6,3]!`, `[4,5,6,7]`, `[5,6,7,8]`, `[6,7,8,11]`, `[6,7,8,9]`, `[7,8,11,12]`, `[7,8,9,3]!`, `[7,8,9,10]`, `[8,11,12,3]!`, `[8,9,10,3]!` |
| 4 | `[1,2,4,5,6]`, `[1,2,4,5,3]!`, `[2,4,5,6,7]`, `[2,4,5,6,3]!`, `[4,5,6,7,8]`, `[5,6,7,8,11]`, `[5,6,7,8,9]`, `[6,7,8,11,12]`, `[6,7,8,9,10]`, `[6,7,8,9,3]!`, `[7,8,11,12,3]!`, `[7,8,9,10,3]!` |
| 5 | `[1,2,4,5,6,7]`, `[1,2,4,5,6,3]!`, `[2,4,5,6,7,8]`, `[4,5,6,7,8,11]`, `[4,5,6,7,8,9]`, `[5,6,7,8,9,3]!`, `[5,6,7,8,9,10]`, `[5,6,7,8,11,12]`, `[6,7,8,9,10,3]!`, `[6,7,8,11,12,3]!` |
| 6 | `[1,2,4,5,6,7,8]`, `[2,4,5,6,7,8,9]`, `[2,4,5,6,7,8,11]`, `[4,5,6,7,8,11,12]`, `[4,5,6,7,8,9,3]!`, `[4,5,6,7,8,9,10]`, `[5,6,7,8,9,10,3]!`, `[5,6,7,8,11,12,3]!` |
| 7 | `[1,2,4,5,6,7,8,9]`, `[1,2,4,5,6,7,8,11]`, `[2,4,5,6,7,8,9,3]!`, `[2,4,5,6,7,8,9,10]`, `[2,4,5,6,7,8,11,12]`, `[4,5,6,7,8,11,12,3]!`, `[4,5,6,7,8,9,10,3]!` |
| 8 | `[1,2,4,5,6,7,8,9,3]!`, `[1,2,4,5,6,7,8,9,10]`, `[1,2,4,5,6,7,8,11,12]`, `[2,4,5,6,7,8,9,10,3]!`, `[2,4,5,6,7,8,11,12,3]!` |
| 9 | `[1,2,4,5,6,7,8,9,10,3]!`, `[1,2,4,5,6,7,8,11,12,3]!` |

**Prime Paths**

| Prime Path |
|------------|
| `[1,2,4,5,6,7,8,11,12,3]!` |
| `[8,9,10,3]!` |
| `[9,3]!` |
| `[2,3]!` |
| `[4,3]!` |
| `[5,3]!` |
| `[6,3]!` |



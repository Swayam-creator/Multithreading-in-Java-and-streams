## Mulithreading in Java 
`What  is CPU?`
 - 
  - Central processing unit whose abbreviation is `cpu` is a small computer chip which executes instructions ,performs calculations and manages all other components and software to make computer function

`What is core?`
-
 - `Core` is responsible for execution of threads/process  independently.
 - So more the no. of cores like quad core or octa core you will have more faster processing of application and switching between applications.

`What is multithreading in java ?`
-
  - In java multithreading is concurrent execution of two or more threads to maxmize the cpu utilization.
  - `Java multithreading` | `-->` : `java.lang.package`
  - This is responsible for making concurrent execution more simpler.

  ## Single Core environment
   - Here multithreading is managed by the JVM and the operating system which provides illusion of concurrency.

   - They use time slicing and core sharing to achieve mutithreading.

 # How can we create Threads in java?
 - By using 
   - 
     - Thread class 
     - Runnable class

# execution of thread in jvm
   
  `process is created` `->` `main thread` `->` `user thread` `->` `daemon thread (complete execution not guarantee)`

 ## Methods in Threads
  - `start()`-> This function is used to invoke thread execution
  - `join()` -> This function is used to complete execution of current thread
  - `sleep()` -> this function is used to pause the execution of given thread for specified interval of time.
  - `yield()` -> This provides a hint to scheduler that current thread is willing yield its current use of processor. This aims at providing cpu to other threads (Refer Yield.java )
  - `interrupt()` -> This creates interrupt or stop the execution of current thread subsequently creating exception.
  - `setDaemon()` -> This creates a background thread to which jvm gives least priority and may not complete it's entire execution.


# Synchronisation
Let’s see an example where two threads are incrementing same couter. (Refer to Sync.java)
 - The output of the code is not 2000 because the increment method in the Counter class is not synchronized. This results in a race condition when both threads try to increment the count variable concurrently.

- Without synchronization, one thread might read the value of count before the other thread has finished writing its incremented value. This can lead to both threads reading the same value, incrementing it, and writing it back, effectively losing one of the increments.
 
- By synchronizing the increment method, you ensure that only one thread can execute this method at a time, which prevents the race condition. With this change, the output will consistently be 2000.
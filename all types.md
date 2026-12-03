list that would have the datatype name and a short description
Java Data Types
1. Primitive Data Types
Data Type

Description

byte

8-bit integer (-128 to 127).

short

16-bit integer.

int

32-bit integer.

long

64-bit integer.

float

32-bit floating-point number.

double

64-bit floating-point number.

char

16-bit Unicode character.

boolean

Stores true or false.

2. Non-Primitive (Reference) Data Types
Data Type

Description

String

Stores a sequence of characters.

Array

Stores multiple values of the same type.

Class

Defines objects, their properties and methods.

Interface

Defines a contract that classes can implement.

Enum

Defines a fixed set of named constants.

Record

Defines a data carrier with immutable components.

Object

The root superclass of Java classes.

ArrayList

A resizable array implementation.

LinkedList

A list implemented using linked nodes.

HashMap

Stores key-value pairs.

HashSet

Stores unique elements.


Java Built-in Non-Primitive (Reference) Types
Java has a large standard library, so there are hundreds of built-in reference types. Below is a categorized list of the main standard types provided by Java SE.
1. Core Types (java.lang)
Type	Description
String	Stores text.
Object	Root superclass of Java classes.
Boolean	Wrapper for boolean.
Byte	Wrapper for byte.
Short	Wrapper for short.
Integer	Wrapper for int.
Long	Wrapper for long.
Float	Wrapper for float.
Double	Wrapper for double.
Character	Wrapper for char.
Number	Base class for numeric wrappers.
StringBuilder	Mutable string builder.
StringBuffer	Thread-safe mutable string builder.
Math	Mathematical utility methods.
System	System-level operations.
Thread	Represents a thread of execution.
Throwable	Base class for exceptions and errors.
Exception	Represents recoverable exceptional conditions.
RuntimeException	Base class for unchecked exceptions.
Class	Represents class metadata at runtime.
Enum	Base class for enumerations.
Record	Base class for records.

2. Collection Framework (java.util)
Lists
Type	Description
ArrayList	Resizable array.
LinkedList	Doubly linked list.
Vector	Synchronized resizable array.
Stack	Last-in, first-out collection.

Sets
Type	Description
HashSet	Stores unique elements without guaranteed order.
LinkedHashSet	Stores unique elements while preserving insertion order.
TreeSet	Stores unique elements in sorted order.
EnumSet	Specialized set for enum values.

Maps
Type	Description
HashMap	Key-value pairs without guaranteed order.
LinkedHashMap	Key-value pairs preserving insertion order.
TreeMap	Key-value pairs sorted by keys.
Hashtable	Synchronized key-value collection.
WeakHashMap	Map with weak references to keys.
IdentityHashMap	Compares keys using reference identity.
EnumMap	Map specialized for enum keys.

Queues and Deques
Type	Description
PriorityQueue	Queue ordered by priority.
ArrayDeque	Resizable double-ended queue.
PriorityBlockingQueue	Thread-safe priority queue.
ConcurrentLinkedQueue	Thread-safe non-blocking queue.
LinkedBlockingQueue	Blocking queue based on linked nodes.
ArrayBlockingQueue	Bounded blocking queue.
DelayQueue	Queue that releases elements after a delay.

3. Date and Time (java.time)
Type	Description
LocalDate	Date without time.
LocalTime	Time without date.
LocalDateTime	Date and time without timezone.
ZonedDateTime	Date and time with timezone.
OffsetDateTime	Date and time with UTC offset.
Instant	Specific point on the UTC timeline.
Duration	Amount of time in seconds and nanoseconds.
Period	Amount of time in years, months and days.
Year	Represents a year.
YearMonth	Represents a year and month.
MonthDay	Represents a month and day.
ZoneId	Represents a timezone identifier.
ZoneOffset	Represents a UTC offset.

4. Input and Output (java.io)
Type	Description
File	Represents a filesystem path.
FileInputStream	Reads bytes from a file.
FileOutputStream	Writes bytes to a file.
BufferedReader	Efficiently reads text.
BufferedWriter	Efficiently writes text.
FileReader	Reads characters from a file.
FileWriter	Writes characters to a file.
InputStream	Base class for byte input streams.
OutputStream	Base class for byte output streams.
Reader	Base class for character input.
Writer	Base class for character output.
PrintWriter	Writes formatted text.
Serializable	Marks objects eligible for serialization.

5. Concurrency (java.util.concurrent)
Type	Description
Executor	Executes submitted tasks.
ExecutorService	Manages asynchronous task execution.
Future	Represents a pending computation result.
CompletableFuture	Supports asynchronous computation chains.
Callable	Represents a task that returns a result.
CountDownLatch	Synchronizes threads using a countdown.
Semaphore	Controls access to limited resources.
CyclicBarrier	Synchronizes threads at a common point.
ConcurrentHashMap	Thread-safe hash map.
CopyOnWriteArrayList	Thread-safe list using copy-on-write.
AtomicInteger	Thread-safe atomic integer.
AtomicBoolean	Thread-safe atomic boolean.
ReentrantLock	Explicit mutual-exclusion lock.

6. Utility Types (java.util)
Type	Description
Optional	Represents a potentially absent value.
Scanner	Parses input into tokens.
Random	Generates pseudorandom values.
UUID	Represents a universally unique identifier.
Properties	Stores configuration key-value pairs.
Locale	Represents language and regional settings.
Currency	Represents a currency.
Collections	Utility methods for collections.
Arrays	Utility methods for arrays.
Objects	General-purpose object utility methods.
BitSet	Stores and manipulates individual bits.

7. Networking (java.net)
Type	Description
URL	Represents a web resource URL.
URI	Represents a resource identifier.
Socket	Represents a TCP client connection.
ServerSocket	Accepts TCP connections.
InetAddress	Represents an IP address.
DatagramSocket	Sends and receives UDP packets.
HttpClient	Sends HTTP requests.
HttpRequest	Represents an HTTP request.
HttpResponse	Represents an HTTP response.

8. Regular Expressions (java.util.regex)
Type	Description
Pattern	Represents a compiled regular expression.
Matcher	Performs matching operations.
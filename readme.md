# odbr - ODBC Bridge

*Copyright 2026 softwarewerke.com*

**odbr** is a HTTP bridge to (legacy) ODBC databases for Windows.

Offers a HTTP services that executes SQL statements through Java's Jdbc-Odbc Driver.

NB: This service should not expose other than on localhost (127.0.0.1).

**DO NOT USE IN PRODUCTION** *- you were warned*

Stack:

- Windows 7/10/11
- Jdk 7
- Odbc Windows configuration

## Running

    java -jar odbr.jar [--name=vale]

- --server.address=127.0.0.1
- --server.port=8080
- --odbc.dsn=jdbc:odbc:name
- --odbc.user=sa
- --odbc.pass=password

Example:

    /bin/jdk-7/java -Xmx100m -jar odbr.jar --server.port=8080 --odbr.dsn=data

## Api

### Endpoint /sql

    curl -X POST "http://localhost:8080/sql" -H "accept: */*" -H "Content-Type: application/json" \
       -d "{ \"statements\": [ \"select 1\" ]}"

All statements are executed in one transaction.

Any error in any statement will roll back the whole transaction.

The endpoint always return 200 OK.

The return is an object with an unic field "results". "results" is a list of lists
that contains the result for every column in the result set for every row:

    {
        "results" : [
            [
                {
                    "name": "COLUMN-NAME",
                    "type": "COLUMN-TYPE",
                    "value": COLUMN-VALUE
                }
            ],
            ...
        ]
    }

in case of an error in a statement, there will be a object with 1 field "error", eg.

    {
        "results" : [
            [
                {
                    "error": "ERROR-MESSAGE"
                }
            ],
            ...
        ]
    }

### OpenApi

Available at http://localhost:8080/

## Windows

### MS-Access 97

MS-Access is 32bit. Get Java 1.7 32bit, the last Java version with JdbcOdbcBridge.

https://www.oracle.com/es/java/technologies/javase/javase7-archive-downloads.html

To configure a ODBC connections (DSN):

    C:\Windows\SysWOW64\odbcad32.exe


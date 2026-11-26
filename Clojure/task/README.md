# Clojure Practical Assignment: Data Pipeline with Web and Database

This small application meets all four practical-assignment requirements.

1. `process-students` uses `filter`, `map`, and `reduce`. It keeps students
   with 50 or more marks, adds 5 bonus marks, and totals the marks.
2. A Ring web endpoint at `/results` returns the processed data.
3. An H2 relational database stores and reads students. Each database action
   has `try/catch` error handling.
4. The code uses Java JDBC classes (`DriverManager`, `PreparedStatement`, and
   `ResultSet`) through Clojure's Java interop.

## Run the console demonstration

From this folder, run:

```powershell
lein run
```

It creates an in-memory database, saves example students, reads them back,
and prints the processed result.

## Run the web server

```powershell
lein run server
```

Then open these addresses in a browser:

- `http://localhost:3000/results` — processed students and total marks
- `http://localhost:3000/students` — students read from the database

The responses are EDN, Clojure's simple data format. Stop the server with
`Ctrl+C`.

## Run tests

```powershell
lein test
```

Copyright © 2026 FIXME

This program and the accompanying materials are made available under the
terms of the Eclipse Public License 2.0 which is available at
https://www.eclipse.org/legal/epl-2.0.

This Source Code may also be made available under the following Secondary
Licenses when the conditions for such availability set forth in the Eclipse
Public License, v. 2.0 are satisfied: GNU General Public License as published by
the Free Software Foundation, either version 2 of the License, or (at your
option) any later version, with the GNU Classpath Exception which is available
at https://www.gnu.org/software/classpath/license.html.


(ns task.labassessment.DataPipeline
  (:require [ring.adapter.jetty :refer [run-jetty]]
            [ring.util.response :as response]
            [cheshire.core :as json])
  (:import [java.sql DriverManager])
  (:gen-class))



(def students
  [{:id 1 :name "Sidharth" :marks 85}
   {:id 2 :name "Ankit" :marks 45}
   {:id 3 :name "Kartik" :marks 90}
   {:id 4 :name "Diwakar" :marks 72}
   {:id 5 :name "Vignesh" :marks 35}])




(def database-url
  "jdbc:mariadb://127.0.0.1:3306/student_labassessment")

(def database-user "root")

(def database-password "")




(defn connect-database []
  (DriverManager/getConnection
   database-url
   database-user
   database-password))


;; STEP 4: Create database and table

(defn create-table []
  (try

    ;; Connect to MariaDB server
    (with-open [con
                (DriverManager/getConnection
                 "jdbc:mariadb://127.0.0.1:3306/"
                 database-user
                 database-password)

                stmt (.createStatement con)]

      ;; Create database
      (.execute stmt
                "CREATE DATABASE IF NOT EXISTS student_labassessment"))

    ;; Connect to the new database
    (with-open [con (connect-database)
                stmt (.createStatement con)]

      ;; Create students table
      (.execute stmt
                "CREATE TABLE IF NOT EXISTS students
         (id INT PRIMARY KEY,
          name VARCHAR(100),
          marks INT)"))

    (println "Database and table created successfully!")

    (catch Exception e
      (println "Database error:")
      (println (.getMessage e)))))


;; STEP 5: Insert students into database

(defn save-students []

  (try

    (with-open [con (connect-database)
                stmt (.createStatement con)]

      ;; Delete old records
      (.executeUpdate stmt "DELETE FROM students"))

    ;; Insert all students
    (doseq [student students]

      (with-open [con (connect-database)
                  ps (.prepareStatement con
                                        "INSERT INTO students
                      (id, name, marks)
                      VALUES (?, ?, ?)")]

        (.setInt ps 1 (:id student))
        (.setString ps 2 (:name student))
        (.setInt ps 3 (:marks student))

        (.executeUpdate ps)))

    (println "Students saved successfully!")

    (catch Exception e
      (println "Error saving students:")
      (println (.getMessage e)))))


;; STEP 6: Read students from database

(defn read-students []

  (try

    (with-open [con (connect-database)
                stmt (.createStatement con)
                rs (.executeQuery stmt
                                  "SELECT * FROM students ORDER BY id")]

      (loop [result []]

        (if (.next rs)

          (recur
           (conj result
                 {:id (.getInt rs "id")
                  :name (.getString rs "name")
                  :marks (.getInt rs "marks")}))

          result)))

    (catch Exception e
      (println "Error reading students:")
      (println (.getMessage e))
      [])))


;; STEP 7: Process student data
;; Use filter, map and reduce

(defn process-students [student-list]

  (let [        ;; Select students who passed
        passed (filter
                #(>= (:marks %) 50)
                student-list)

        ;; Add 5 bonus marks
        bonus (map
               #(update % :marks + 5)
               passed)

        ;; Convert into vector
        final-students (vec bonus)

        ;; Calculate total marks
        total (reduce
               +
               0
               (map :marks final-students))]

    ;; Return final result
    {:students final-students
     :total-marks total}))


;; STEP 8: Process example data

(defn process-data []

  (process-students students))


;; STEP 9: Create JSON response

(defn json-response [data]

  (-> (response/response
       (json/generate-string data))

      (response/content-type
       "application/json")))


;; STEP 10: Create web application

(defn app [request]

  (case (:uri request)

    ;; Home page
    "/"
    (response/response
     "Clojure Data Pipeline is running!")

    ;; Show processed results
    "/results"
    (json-response
     (process-data))

    ;; Show database students
    "/students"
    (json-response
     (read-students))

    ;; If URL is incorrect
    (-> (response/response
         "404 - Page Not Found")

        (response/status 404))))


;; STEP 11: Start web server

(defn start-server []

  ;; Create database and table
  (create-table)

  ;; Save student data
  (save-students)

  ;; Start server
  (println "Server started at http://localhost:3000")

  (run-jetty app
             {:port 3000
              :join? true}))


;; STEP 12: Main function

(defn -main [& args]

  (if (= (first args) "server")

    ;; Start web server
    (start-server)

    ;; Run normal program
    (do

      (println "Creating database...")

      (create-table)

      (println "Saving students...")

      (save-students)

      (println "Students from database:")

      (println (read-students))

      (println "Processed student results:")

      (println (process-data)))))


(ns student-app.core
  (:require [ring.adapter.jetty :refer [run-jetty]]
            [ring.middleware.json :refer [wrap-json-response]])
  (:import [java.sql DriverManager SQLException]))

;; Database connection
(def db-url "jdbc:sqlite:students.db")

;; Create database table
(defn create-table! []
  (try
    (with-open [conn (DriverManager/getConnection db-url)
                stmt (.createStatement conn)]
      (.execute stmt
        "CREATE TABLE IF NOT EXISTS students
         (id INTEGER PRIMARY KEY, name TEXT, marks REAL)"))
    (println "Database table created")

    (catch SQLException e
      (println "Database Error:" (.getMessage e)))))

;; CREATE operation
(defn add-student! [id name marks]
  (try
    (with-open [conn (DriverManager/getConnection db-url)
                stmt (.prepareStatement conn
                  "INSERT OR IGNORE INTO students VALUES (?, ?, ?)")]

      (.setInt stmt 1 id)
      (.setString stmt 2 name)
      (.setDouble stmt 3 marks)

      (.executeUpdate stmt))

    (catch SQLException e
      (println "Insert Error:" (.getMessage e))
      0)))

;; READ operation
(defn get-students []
  (try
    (with-open [conn (DriverManager/getConnection db-url)
                stmt (.createStatement conn)
                rs (.executeQuery stmt "SELECT * FROM students")]

      (loop [result []]
        (if (.next rs)
          (recur
            (conj result
              {:id (.getInt rs "id")
               :name (.getString rs "name")
               :marks (.getDouble rs "marks")}))
          result)))

    (catch SQLException e
      (println "Read Error:" (.getMessage e))
      [])))

;; UPDATE operation
(defn update-student! [id marks]
  (try
    (with-open [conn (DriverManager/getConnection db-url)
                stmt (.prepareStatement conn
                  "UPDATE students SET marks = ? WHERE id = ?")]

      (.setDouble stmt 1 marks)
      (.setInt stmt 2 id)

      (.executeUpdate stmt))

    (catch SQLException e
      (println "Update Error:" (.getMessage e))
      0)))

;; DELETE operation
(defn delete-student! [id]
  (try
    (with-open [conn (DriverManager/getConnection db-url)
                stmt (.prepareStatement conn
                  "DELETE FROM students WHERE id = ?")]

      (.setInt stmt 1 id)
      (.executeUpdate stmt))

    (catch SQLException e
      (println "Delete Error:" (.getMessage e))
      0)))

;; Process dataset using map, filter and reduce
(defn process-data [students]

  (let [passed
        (filter #(>= (:marks %) 40) students)

        names
        (map :name passed)

        total-marks
        (reduce + 0 (map :marks students))

        average
        (if (seq students)
          (/ total-marks (count students))
          0)]

    {:total-students (count students)
     :passed-students (count passed)
     :student-names (vec names)
     :average-marks average}))

;; Ring HTTP endpoint
(defn app [request]

  (case (:uri request)

    "/students"
    {:status 200
     :body (get-students)}

    "/students/stats"
    {:status 200
     :body (process-data (get-students))}

    {:status 404
     :body {:error "Endpoint not found"}}))

;; Main function
(defn -main [& args]

  (create-table!)

  ;; Insert sample records
  (add-student! 1 "Rahul" 85)
  (add-student! 2 "Aman" 35)
  (add-student! 3 "Priya" 75)
  (add-student! 4 "Rohit" 60)

  (println "Starting Student Management Server...")

  ;; Start HTTP server
  (run-jetty
    (wrap-json-response app)
    {:port 3000
     :join? true}))

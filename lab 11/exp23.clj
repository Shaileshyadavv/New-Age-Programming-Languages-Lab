;; 1. Function to throw a custom exception
(defn check-age [age]
  (if (< age 18)
    (throw (ex-info "Age must be 18 or above"
                    {:age age :type :invalid-age}))
    (println "Eligible to vote")))

;; 2. ArithmeticException
(try
  (/ 10 0)
  (catch ArithmeticException e
    (println "Arithmetic Error:" (.getMessage e)))
  (finally
    (println "Arithmetic operation completed")))

;; 3. NullPointerException
(try
  (.length nil)
  (catch NullPointerException e
    (println "Null Error:" (.getMessage e)))
  (finally
    (println "Null check completed")))

;; 4. Custom exception and graceful recovery
(try
  (check-age 16)
  (catch clojure.lang.ExceptionInfo e
    (println "Custom Error:" (ex-message e))
    (println "Error Details:" (ex-data e))
    (println "Recovery: Please enter a valid age"))
  (finally
    (println "Age verification completed")))

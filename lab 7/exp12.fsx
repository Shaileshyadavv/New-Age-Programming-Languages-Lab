
(ns lab11.core
  (:import [java.util ArrayList HashMap]))

;; 1. Calling Java static methods
(println "Absolute value:" (Math/abs -25))
(println "Square root:" (Math/sqrt 64))
(println "Current time:" (System/currentTimeMillis))

;; 2. Creating Java objects
(def list1 (new ArrayList))
(def map1 (new HashMap))

;; 3. Calling instance methods
(.add list1 "Apple")
(.add list1 "Mango")
(.put map1 "Name" "Shailesh")
(.put map1 "Age" 22)

(println "Java ArrayList:" list1)
(println "Java HashMap:" map1)
(println "List size:" (.size list1))
(println "Map value:" (.get map1 "Name"))

;; 4. Converting Clojure and Java collections
(def clj-list (into [] list1))
(def java-list (ArrayList. [10 20 30]))

(println "Java to Clojure:" clj-list)
(println "Clojure to Java:" java-list)

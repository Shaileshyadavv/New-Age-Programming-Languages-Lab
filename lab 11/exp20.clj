
(import '(java.util ArrayList HashMap))

;; 1. Calling Java static methods
(println "Absolute Value:" (Math/abs -25))
(println "Square Root:" (Math/sqrt 64))
(println "Current Time:" (System/currentTimeMillis))

;; 2. Creating Java objects
(def list1 (new ArrayList))
(def map1 (new HashMap))

;; 3. Invoking instance methods
(.add list1 "Java")
(.add list1 "Clojure")
(.put map1 "Name" "Shailesh")
(.put map1 "Course" "B.Tech")

(println "Java List:" list1)
(println "Java Map:" map1)
(println "List Size:" (.size list1))
(println "Student Name:" (.get map1 "Name"))

;; 4. Converting Clojure and Java collections
(def clj-list (into [] list1))
(def java-list (ArrayList. clj-list))

(println "Clojure Collection:" clj-list)
(println "Converted Java Collection:" java-list)

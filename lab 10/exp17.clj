;; 1. LIST
(def l '(10 20 30))
(println "Original List:" l)
(println "First:" (first l))
(println "Rest:" (rest l))
(println "New List:" (conj l 5))
(println "Original List:" l)

;; 2. VECTOR
(def v [10 20 30])
(println "\nOriginal Vector:" v)
(println "Get index 1:" (get v 1))
(println "Count:" (count v))
(println "New Vector:" (conj v 40))
(println "Original Vector:" v)

;; 3. MAP
(def m {:a 10 :b 20})
(println "\nOriginal Map:" m)
(println "Get :a:" (get m :a))
(println "New Map:" (assoc m :c 30))
(println "After Dissoc:" (dissoc m :a))
(println "Original Map:" m)

;; 4. SET
(def s #{10 20 30})
(println "\nOriginal Set:" s)
(println "Contains 20:" (contains? s 20))
(println "New Set:" (conj s 40))
(println "After Disj:" (disj s 10))
(println "Original Set:" s)

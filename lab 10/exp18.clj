;; First Collection
(def nums [1 2 3 4 5 6])

(println "Original:" nums)

;; 1. MAP - Square each element
(println "Squares:" (map #(* % %) nums))

;; 2. FILTER - Select even numbers
(println "Even Numbers:" (filter even? nums))

;; 3. REDUCE - Calculate sum
(println "Sum:" (reduce + nums))

;; 4. TAKE and DROP
(println "Take 3:" (take 3 nums))
(println "Drop 3:" (drop 3 nums))

;; 5. Threading Macro (->>)
(println "Threading Result:"
  (->> nums
       (filter even?)
       (map #(* % %))
       (take 2)))

;; Second Collection
(def nums2 '(2 4 6 8 10))

(println "\nSecond Collection:" nums2)
(println "Squares:" (map #(* % %) nums2))
(println "Even Numbers:" (filter even? nums2))
(println "Sum:" (reduce + nums2))
(println "Take 2:" (take 2 nums2))
(println "Drop 2:" (drop 2 nums2))

;; Threading Macro on Second Collection
(println "Threading Result:"
  (->> nums2
       (filter even?)
       (map inc)
       (take 3)))

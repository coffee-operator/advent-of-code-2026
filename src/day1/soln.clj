(ns day1.soln
  (:require [clojure.string :as str]))

(def input-file-to-list (str/split-lines (slurp "src/day1/input.txt")))
(def map-number-freqs (frequencies input-file-to-list))
(def top-3-frequencies (take 3 (sort-by val > map-number-freqs))) 
(def top-3-numbers (mapv parse-long (vec (keys top-3-frequencies))))
(def total-product (reduce * top-3-numbers))

(println total-product)

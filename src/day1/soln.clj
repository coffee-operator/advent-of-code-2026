(ns day1.soln
  (:require [clojure.string :as str]))


(defn find-product-of-top-3-occurring-numbers
  "Takes a path to a tab-delimited series of numbers,
   finds the three numbers with the highest frequencies,
   and returns the product of those numbers."
  [input-path]
  (let [lines (str/split-lines (slurp input-path))
        freqs (frequencies lines)
        top-3-freqs (take 3 (sort-by val > freqs))
        top-3-nums (mapv parse-long (keys top-3-freqs))]
    (reduce * top-3-nums)))

(def soln1 (find-product-of-top-3-occurring-numbers "src/day1/input.txt"))
(println soln1)


(defn find-product-of-bottom-3-occurring-numbers
  "Takes a path to a tab-delimited series of numbers,
   finds the three numbers with the lowest frequencies,
   and returns the product of those numbers."
  [input-path]
  (let [lines (str/split-lines (slurp input-path))
        freqs (frequencies lines)
        bot-3-freqs (take 3 (sort-by val < freqs))
        bot-3-nums (mapv parse-long (keys bot-3-freqs))]
    (reduce * bot-3-nums)))

(def soln2 (find-product-of-bottom-3-occurring-numbers "src/day1/input.txt"))
(println soln2)



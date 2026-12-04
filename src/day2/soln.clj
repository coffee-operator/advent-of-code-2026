(ns day2.soln
  (:require [clojure.string :as str]))


(defn find-distance-from-r [input-path]
  (-> input-path
      slurp
      str/trim-newline))


(def soln1 (find-distance-from-r "src/day2/input.txt"))
(println soln1)

(defn calculate-jump-distances [base-str instructions]
  ;; `rest` puts our initial position ON the first character ("r")
  ;; so searching for "r" again wraps around the full length (6)
  (let [infinite-chars (rest (cycle base-str))]
    (:distances
     (reduce
      (fn [{:keys [stream distances]} target-char]
        (let [[skipped [_ & rest-stream]] (split-with #(not= % target-char) stream)
              distance (inc (count skipped))]
          {:stream rest-stream
           :distances (conj distances distance)}))
      {:stream infinite-chars
       :distances []}
      instructions))))

(calculate-jump-distances "abc" "cab")

(reduce + (calculate-jump-distances "roygbv" soln1))

(def stream (rest (cycle "roygbv")))
(println (take 20 stream))
(println split-with #(not= % \c) stream)

(ns day2.soln
  (:require [clojure.string :as str]))

(defn find-distance-from-r [input-path]
  (-> input-path
      slurp
      str/trim-newline))

(def input-directions (find-distance-from-r "src/day2/input.txt"))

(defn- step-jump [{:keys [stream distances]} target-char]
  (let [[skipped [_ & rest-stream]] (split-with #(not= % target-char) stream)
        distance (inc (count skipped))]
    {:stream rest-stream
     :distances (conj distances distance)}))

(defn calculate-jump-distances [base-str instructions]
  (let [initial-state {:stream (->> base-str cycle rest)
                       :distances []}]
    (->> instructions
         (reduce step-jump initial-state)
         :distances)))

;; Solution 1
(reduce + (calculate-jump-distances "roygbv" input-directions))

(def freqs (frequencies input-directions))

(defn expand-string [s freqs]
  (->> s
       (mapcat (fn [ch] (repeat (freqs ch 0) ch)))
       (apply str)))

(def revised-instructions (expand-string "rvbgyo" freqs))

;; Solution 2
(reduce + (calculate-jump-distances "roygbv" revised-instructions))

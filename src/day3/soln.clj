(ns day3.soln
  (:require [clojure.string :as str]))

(defn read-file [path]
  (-> path
      slurp
      str/split-lines))

(def grid (read-file "src/day3/input1.txt"))


(def trees (into #{} (for [[x row] (map-indexed vector grid)
                           [y col] (map-indexed vector row)
                           :when (= \# col)]
                       [x y])))

;; solution 1
(count
 (for [[x y] trees
       size (range 1 (count grid))
       :when (and
              ;; right
              (contains? trees [x (+ y size)])
              ;; bottom right
              (contains? trees [(+ x size) (+ y size)])
              ;; bottom left
              (contains? trees [(+ x size) y]))]
   1))

;; solution 2

(+
 (count
  (for [[x y] trees
        size (range 1 (count grid))
        :let [square (and
                      ;; right
                      (contains? trees [x (+ y size)])
                      ;; bottom right
                      (contains? trees [(+ x size) (+ y size)])
                      ;; bottom left
                      (contains? trees [(+ x size) y]))]
        matched? [square]
        :when matched?]
    1))
 (count
  (for [[x y] trees
        size (range 1 (count grid))
        offset (range 1 size)
        :let [rotated-square (and
                              ;; right
                              (contains? trees [(+ x offset) (- (+ y size) offset)])
                              ;; bottom right
                              (contains? trees [(+ x size) (+ y (- size (* offset 2)))])
                              ;; bottom left
                              (contains? trees [(+ x (- size offset)) (- y offset)]))]
        matched? [rotated-square]
        :when matched?]
    1)))


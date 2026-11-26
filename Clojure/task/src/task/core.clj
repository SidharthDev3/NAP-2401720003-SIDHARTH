(ns task.core
  (:require [task.labassessment.DataPipeline :as pipeline])
  (:gen-class))

(defn -main
  "Forwards `lein run` to the complete DataPipeline program."
  [& args]
  (apply pipeline/-main args))

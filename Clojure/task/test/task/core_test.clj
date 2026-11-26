(ns task.core-test
  (:require [clojure.test :refer :all]
            [task.labassessment.DataPipeline :as pipeline]))

(deftest sequence-pipeline-test
  (testing "Only students with 50 or more marks pass and receive 5 bonus marks"
    (let [result (pipeline/process-students [{:id 1 :name "A" :marks 40}
                                             {:id 2 :name "B" :marks 60}])]
      (is (= [{:id 2 :name "B" :marks 65}] (:students result)))
      (is (= 65 (:total-marks result))))))

(deftest database-test
  (testing "A student can be written to and read from the relational database"
    (is (:ok (pipeline/setup-database!)))
    (is (:ok (pipeline/clear-students!)))
    (is (:ok (pipeline/save-student! {:id 99 :name "Test Student" :marks 70})))
    (is (= [{:id 99 :name "Test Student" :marks 70}]
           (pipeline/read-students)))))

(deftest ring-endpoint-test
  (testing "The /results endpoint returns processed data"
    (let [http-response (pipeline/app {:uri "/results"})]
      (is (= 200 (:status http-response)))
      (is (.contains (:body http-response) ":total-marks")))))

(defproject task "0.1.0-SNAPSHOT"
  :description "A beginner-friendly Clojure data pipeline, web API, and database example"
  :url "https://example.com/clojure-data-pipeline"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.12.2"]
                 [ring/ring-core "1.13.0"]
                 [ring/ring-jetty-adapter "1.13.0"]
                 [com.h2database/h2 "2.3.232"]]
  :main ^:skip-aot task.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all
                       :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}})

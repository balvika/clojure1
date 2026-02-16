(def low (atom nil))
(def high (atom nil))

(defn start [n m]
  (reset! low n)
  (reset! high m)
  "ready...")

(defn guess-my-number []
  (int (/ (+ @low @high) 2)))

(defn smaller []
  (swap! high (constantly (guess-my-number)))
  (guess-my-number))

(defn bigger []
  (swap! low (constantly (guess-my-number)))
  (guess-my-number))
import { useState } from "react";
import "./App.css";

function App() {
  const [text, setText] = useState("");
  const [message, setMessage] = useState("");
  const [result, setResult] = useState(null);

  const calculateAI = (inputText) => {
    const words = inputText.trim().split(/\s+/).filter(Boolean).length;

    let aiPercent = 35;

    if (words > 30) aiPercent += 20;
    if (words > 60) aiPercent += 15;

    if (
      inputText.includes("artificial intelligence") ||
      inputText.includes("technology") ||
      inputText.includes("modern") ||
      inputText.includes("process")
    ) {
      aiPercent += 15;
    }

    aiPercent = Math.min(aiPercent, 95);
    const humanPercent = 100 - aiPercent;

    return { aiPercent, humanPercent };
  };

  const submitText = async () => {
    if (!text.trim()) {
      setMessage("Please write some text first.");
      setResult(null);
      return;
    }

    const percentages = calculateAI(text);
    setResult(percentages);

    try {
      const response = await fetch(
        "http://localhost:8080/api/text-submissions",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify({
            title: "AI Detection",
            text: text,
          }),
        },
      );

      if (response.ok) {
        setMessage("Text analyzed and saved successfully!");
      } else {
        setMessage("Text analyzed, but saving failed.");
      }
    } catch (error) {
      setMessage("Text analyzed, but backend connection failed.");
    }
  };

  return (
    <div className="page">
      <div className="card">
        <div className="iconBox">🧠</div>

        <h1>
          AI Text <span>Detection</span>
        </h1>

        <div className="line">
          <div></div>
          <span></span>
          <div></div>
        </div>

        <textarea
          placeholder="Write your text here..."
          value={text}
          onChange={(e) => setText(e.target.value)}
        />

        <button onClick={submitText}>✨ Analyze Text</button>

        {result && (
          <div className="resultBox">
            <h2>Detection Result</h2>

            <div className="percentRow">
              <span>AI Generated</span>
              <strong>{result.aiPercent}%</strong>
            </div>

            <div className="bar">
              <div style={{ width: `${result.aiPercent}%` }}></div>
            </div>

            <div className="percentRow">
              <span>Human Written</span>
              <strong>{result.humanPercent}%</strong>
            </div>

            <div className="bar human">
              <div style={{ width: `${result.humanPercent}%` }}></div>
            </div>
          </div>
        )}

        <p>{message}</p>
      </div>
    </div>
  );
}

export default App;

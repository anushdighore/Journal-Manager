import { useState } from "react";
import reactLogo from "./assets/react.svg";
import viteLogo from "/vite.svg";
import "./App.css";

function App() {
  const [count, setCount] = useState(0);
  const [name, setName] = useState("");
  const [id, setId] = useState();
  const [content, setContent] = useState("");

  const handleNameChange = (e) => {
    setName(e.target.value);
  };

  const handleIdChange = (e) => {
    setId(e.target.value);
  };

  const handleContentChange = (e) => {
      setContent(e.target.value);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    console.log("Name: ", name);
    console.log("id: ", id);
    console.log("content: ", content);
    
    const entryData = {id,name,content};

    try{
      const res = await createEntry(entryData)
      console.log("Entry created: ",res)
      setName("")
      setId("")
      setContent("")
    }
    catch(error){
      console.error("Failed to create entry:", error);
    }

  };

  return (
    <>
      <h1>Hello My Good Sir!</h1>
      <p>How may i help you ?</p>

      <form onSubmit={handleSubmit}>
        <label>Name : </label>
        <input
          type="name"
          placeholder="Enter name"
          value={name}
          onChange={handleNameChange}
        />
        <label>Id : </label>
        <input 
          type="number"
          placeholder="enter id"
          value={id}
          onChange={handleIdChange}
        /> 
        <label>Content : </label>
        <input
          type="text"
          value={content}
          onChange={handleContentChange}
        />
        <button type="submit">Submit</button>
      </form>
    </>
  );
}

export default App;

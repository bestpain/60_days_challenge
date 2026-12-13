import { useEffect, useState, useCallback, useRef } from "react";
import { userDummyData } from "./data";
import { SearchBar } from "./SearchBar";
import "../App.css";

// const debounce = (fn, delay) => {
//   return (...args) => {
//     timeout = setTimeout(() => fn(...args), delay);
//   };
// };

function App() {
  const [searchTerm, setSearchTerm] = useState("");
  const [filteredUsers, setFilteredUsers] = useState([]);
  const timeout = useRef(null);

  const handleFiltering = (searchTerm) => {
    console.log("running for input:: ", searchTerm);
    setFilteredUsers(
      userDummyData.filter((user) =>
        user.name.toLowerCase().includes(searchTerm),
      ),
    );
  };

  useEffect(() => {
    if (searchTerm.length > 2) {
      timeout.current = setTimeout(() => handleFiltering(searchTerm), 3000);
    }
    return () => {
      if (timeout.current) clearTimeout(timeout.current);
    };
  }, [searchTerm]);

  const onSearchTermChange = useCallback((e) => {
    setSearchTerm(e.target.value);
  }, []);

  // const start = performance.now();

  // const debouncedFiltering = useMemo(() => debounce(handleFiltering, 3000), []);

  // useEffect(() => {
  //   console.log("entering usemeo");
  //   if (searchTerm.length > 2) debouncedFiltering(searchTerm);
  // }, [searchTerm, debouncedFiltering]);

  // const end = performance.now();

  // console.log(`Filtering users took ${(end - start).toFixed(2)} ms`);

  const renderUsers = () => {
    return filteredUsers.map((user) => (
      <div key={user.id} className="user">
        <p>{user.name}</p>
        <p>{user.email}</p>
      </div>
    ));
  };

  return (
    <div className="homepage">
      <SearchBar term={searchTerm} handleChange={onSearchTermChange} />
      {renderUsers()}
    </div>
  );
}

export default App;

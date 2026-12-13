//components
// user , search bar

import { useCallback, useEffect, useState } from "react";
import SearchBar from "./SearchBar";
import UserList from "./UserList";
import "./style.css";

const UserSearch = () => {
  const [isLoading, setIsLoading] = useState(false);
  const [usersResult, setUserResult] = useState([]);
  const [status, setStatus] = useState("");
  const [searhTerm, setSearchTerm] = useState("");

  const onSearchChange = useCallback((e) => {
    setSearchTerm(e.target.value);
  }, []);

  const delay = (ms) => new Promise((resolve) => setTimeout(resolve, ms));

  useEffect(() => {
    let abortController = new AbortController();
    const fetchUser = async () => {
      const url = searhTerm
        ? `https://dummyjson.com/users/search?q=${encodeURIComponent(searhTerm)}`
        : "https://dummyjson.com/users";

      setIsLoading(true);

      const requestDelay =
        searhTerm.length === 1 ? 3000 : searhTerm.length === 2 ? 2000 : 1000;

      try {
        let response = await fetch(url, {
          signal: abortController.signal,
        });

        await delay(requestDelay);

        setIsLoading(false);

        if (response.ok) {
          let data = await response.json();
          if (data.users.length === 0) setStatus("No users found");
          else {
            setUserResult(data.users);
          }
        } else {
          setStatus("Failed to load users");
        }
      } catch (e) {
        if (e.name !== "AbortError") {
          setIsLoading(false);
          setStatus("Failed to load users");
        }
      }
    };

    fetchUser();

    return () => abortController.abort();
  }, [searhTerm]);

  return (
    <div>
      <SearchBar search={searhTerm} handleSearchChange={onSearchChange} />
      {isLoading ? (
        <p>Loading ... </p>
      ) : status === "Failed to load users" ? (
        <p>"Failed to load users"</p>
      ) : (
        <UserList users={usersResult} status={status} />
      )}
    </div>
  );
};

export default UserSearch;

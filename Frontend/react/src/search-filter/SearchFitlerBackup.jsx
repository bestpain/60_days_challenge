
const debounce = (fn, delay) => {
  let timeout = null;
  return (...args) => {
    if (timeout) clearTimeout(timeout);
    timeout = setTimeout(() => fn(...args), delay);
  };
};

function App() {
  const [searchTerm, setSearchTerm] = useState("");
  const [filteredUsers, setFilteredUsers] = useState([]);

  const onSearchTermChange = useCallback((e) => {
    setSearchTerm(e.target.value);
  }, []);

  const start = performance.now();

  const handleFiltering = (searchTerm) => {
    console.log("running for input:: ", searchTerm);
    setFilteredUsers(
      userDummyData.filter((user) =>
        user.name.toLowerCase().includes(searchTerm),
      ),
    );
    console.log(filteredUsers);
  };

  const debouncedFiltering = useMemo(() => debounce(handleFiltering, 3000), []);

  useMemo(() => {
    console.log("entering usemeo");
    if (searchTerm.length > 2) debouncedFiltering(searchTerm);
  }, [searchTerm, debouncedFiltering]);

  const end = performance.now();

  console.log(`Filtering users took ${(end - start).toFixed(2)} ms`);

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

just review without solution , we hvae to make it production ready
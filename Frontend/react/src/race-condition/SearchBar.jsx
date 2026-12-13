const SearchBar = ({ search, handleSearchChange }) => {
  return (
    <div className="">
      <input
        placeholder="search users"
        value={search}
        onChange={handleSearchChange}
      />
    </div>
  );
};

export default SearchBar;

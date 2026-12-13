export const SearchBar = ({ term, handleChange }) => {
  return (
    <div className="search">
      <input
        className="search-input"
        placeholder="Search User"
        value={term}
        onChange={handleChange}
      />
    </div>
  );
};

export const Product = ({ item, onSelect, isSelected }) => {
  return (
    <div className="product">
      <label className="">
        <input
          type="checkbox"
          name="products"
          value={item.id}
          checked={isSelected}
          onChange={() => onSelect(item.id)}
        />
        <p>{item.name}</p>
        <p>{item.price}</p>
      </label>
    </div>
  );
};

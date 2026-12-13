import { useState } from "react";
import { dummyProducts } from "./sample";
import { Product } from "./Product";
import "./style.css";

const ProductListV1 = () => {
  const [cartItems, setCartItems] = useState(() => dummyProducts);
  const [selectedItemsIds, setSelectedItemsIds] = useState(new Set());

  const handleProductSelect = (productId) => {
    setSelectedItemsIds((prevItems) => {
      let newSet = new Set(prevItems);
      if (newSet.has(productId)) newSet.delete(productId);
      else newSet.add(productId);
      return newSet;
    });
  };

  const renderProducts = () => {
    console.log(selectedItemsIds);
    return cartItems.map((product) => (
      <Product
        key={product.id}
        item={product}
        isSelected={selectedItemsIds.has(product.id)}
        onSelect={handleProductSelect}
      />
    ));
  };

  const handleSelectAll = () => {
    const allProductsIds = cartItems.map((item) => item.id);
    setSelectedItemsIds(new Set(allProductsIds));
  };

  const handleClearAll = () => {
    setSelectedItemsIds(new Set());
  };

  const getCartValue = () => {
    return cartItems.reduce(
      (acc, item) => {
        if (selectedItemsIds.has(item.id)) {
          acc.totalValue += item.price;
          acc.totalItem++;
        }
        return acc;
      },
      { totalValue: 0, totalItem: 0 },
    );
  };

  const cartDetails = getCartValue();

  return (
    <div>
      <label>Products List ::</label>
      <div>{renderProducts()}</div>
      <div>
        <label htmlFor="">Cart Items</label>
        <div>
          <p>Cart Items : {cartDetails.totalItem}</p>
          <p>Cart Value : {cartDetails.totalValue}</p>
        </div>
      </div>
      <div>
        <button onClick={handleSelectAll}>Select All</button>
        <button onClick={handleClearAll}>Clear All</button>
      </div>
    </div>
  );
};

export default ProductListV1;

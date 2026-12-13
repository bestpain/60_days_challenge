import { useState } from "react";
import { dummyProducts } from "./sample";
import { Product } from "./Product";
import "./style.css";

const ProductList = () => {
  const [cartItems, setCartItems] = useState(() =>
    dummyProducts.map((product) => ({ ...product, isSelected: false })),
  );

  const addItemToCart = (e) => {
    const { value: productId } = e.target;
    setCartItems((prevItems) => {
      return prevItems.map((item) => {
        if (item.id === Number(productId)) {
          return { ...item, isSelected: !item.isSelected };
        }
        return item;
      });
    });
  };

  const renderProducts = () => {
    return cartItems.map((product) => (
      <Product
        key={product.id}
        item={product}
        handleProductSelect={addItemToCart}
      />
    ));
  };

  const handleSelectAll = () => {
    setCartItems((prevItems) => {
      return prevItems.map((item) => ({
        ...item,
        isSelected: true,
      }));
    });
  };

  const handleClearAll = () => {
    setCartItems((prevItems) => {
      return prevItems.map((item) => ({
        ...item,
        isSelected: false,
      }));
    });
  };

  const getCartValue = () => {
    const cartDetails = { totalValue: 0, totalItem: 0 };
    cartItems.forEach((item) => {
      if (item.isSelected) {
        cartDetails.totalValue += item.price;
        cartDetails.totalItem++;
      }
    });
    return cartDetails;
  };

  return (
    <div>
      <label>Products List ::</label>
      <div>{renderProducts()}</div>
      <div>
        <label htmlFor="">Cart Items</label>
        <div>
          <p>Cart Items : {getCartValue().totalItem}</p>
          <p>Cart Value : {getCartValue().totalValue}</p>
        </div>
      </div>
      <div>
        <button onClick={handleSelectAll}>Select All</button>
        <button onClick={handleClearAll}>Clear All</button>
      </div>
    </div>
  );
};

export default ProductList;

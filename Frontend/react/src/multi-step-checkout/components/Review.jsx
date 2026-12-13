export const Review = ({ formValue }) => {
  const { customerDetails, shippingAddress } = formValue;
  return (
    <div>
      {" "}
      <h3>Review & Submit</h3>{" "}
      <section>
        {" "}
        <h4>Customer Details</h4>{" "}
        <p>
          {" "}
          <strong>Name:</strong> {customerDetails.name}{" "}
        </p>{" "}
        <p>
          {" "}
          <strong>Email:</strong> {customerDetails.email}{" "}
        </p>{" "}
        <p>
          {" "}
          <strong>Phone:</strong> {customerDetails.phone}{" "}
        </p>{" "}
      </section>{" "}
      <section>
        {" "}
        <h4>Shipping Address</h4>{" "}
        <p>
          {" "}
          <strong>Address:</strong> {shippingAddress.address}{" "}
        </p>{" "}
        <p>
          {" "}
          <strong>City:</strong> {shippingAddress.city}{" "}
        </p>{" "}
        <p>
          {" "}
          <strong>Pincode:</strong> {shippingAddress.pincode}{" "}
        </p>{" "}
      </section>{" "}
    </div>
  );
};

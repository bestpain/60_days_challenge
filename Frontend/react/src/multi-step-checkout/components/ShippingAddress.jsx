import { useEffect } from "react";
export const ShippingAddress = ({
  formValue,
  errors,
  handleFormChange,
  validationRegistration,
}) => {
  const validate = (data) => {
    const errors = {};
    if (!data.address.trim()) {
      errors.address = "Address is required";
    }
    if (!data.city.trim()) {
      errors.city = "City is required";
    }
    if (!data.pincode.trim()) {
      errors.pincode = "Pincode is required";
    } else if (!/^\d{6}$/.test(data.pincode)) {
      errors.pincode = "Pincode must be 6 digits";
    }
    return { isValid: Object.keys(errors).length === 0, errors };
  };

  useEffect(() => {
    validationRegistration(validate);
  }, []);

  return (
    <div>
      <div>
        <label htmlFor="address">Address:</label>

        <input
          id="address"
          type="text"
          placeholder="Address"
          name="address"
          value={formValue.address}
          onChange={handleFormChange}
        />

        {errors?.address && <p>{errors.address}</p>}
      </div>

      <div>
        <label htmlFor="city">City:</label>

        <input
          id="city"
          type="text"
          placeholder="City"
          name="city"
          value={formValue.city}
          onChange={handleFormChange}
        />

        {errors?.city && <p>{errors.city}</p>}
      </div>

      <div>
        <label htmlFor="pincode">Pincode:</label>

        <input
          id="pincode"
          type="text"
          inputMode="numeric"
          placeholder="Pincode"
          name="pincode"
          value={formValue.pincode}
          onChange={handleFormChange}
        />

        {errors?.pincode && <p>{errors.pincode}</p>}
      </div>
    </div>
  );
};

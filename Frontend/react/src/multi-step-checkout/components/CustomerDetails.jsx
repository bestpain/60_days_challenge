import { useEffect } from "react";
export const CustomerDetails = ({
  formValue,
  errors,
  handleFormChange,
  validationRegistration,
}) => {
  const validate = (data) => {
    const errors = {};
    if (!data.name.trim()) {
      errors.name = "Name is required";
    }
    if (!data.email.trim()) {
      errors.email = "Email is required";
    } else if (!/^\S+@\S+\.\S+$/.test(data.email)) {
      errors.email = "Invalid email";
    }
    if (!data.phone.trim()) {
      errors.phone = "Phone is required";
    }
    return { isValid: Object.keys(errors).length === 0, errors };
  };

  useEffect(() => {
    validationRegistration(validate);
  }, []);

  return (
    <div>
      <div>
        <label htmlFor="name">Name:</label>

        <input
          id="name"
          type="text"
          placeholder="Name"
          name="name"
          value={formValue.name}
          onChange={handleFormChange}
        />
        {errors?.name && <p>{errors.name}</p>}
      </div>

      <div>
        <label htmlFor="email">Email:</label>

        <input
          id="email"
          type="email"
          placeholder="Email"
          name="email"
          value={formValue.email}
          onChange={handleFormChange}
        />

        {errors?.email && <p>{errors.email}</p>}
      </div>

      <div>
        <label htmlFor="phone">Phone:</label>

        <input
          id="phone"
          type="tel"
          placeholder="Phone"
          name="phone"
          value={formValue.phone}
          onChange={handleFormChange}
        />

        {errors?.phone && <p>{errors.phone}</p>}
      </div>
    </div>
  );
};

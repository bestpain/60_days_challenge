import { useForm } from "react-hook-form";
import { useState } from "react";
import "./style.css";

function UserForm() {
  const {
    register,
    getValues,
    reset,
    handleSubmit,
    formState: { errors, isSubmitting },
  } = useForm();

  const [status, setStatus] = useState(null);
  const onSubmit = async (data) => {
    console.log(data);
    setStatus(null);
    await new Promise((res) => setTimeout(() => res(), 2000));
    setStatus("success");

    reset();
  };

  return (
    <div className="">
      <form onSubmit={handleSubmit(onSubmit)} className="form">
        <label>Name </label>
        <input
          {...register("name", {
            minLength: {
              value: 4,
              message: "Minimum 4 characters.",
            },
            required: "Name is required.",
          })}
        />
        {errors.name && <p>{errors.name.message}</p>}

        <label>Email </label>
        <input
          {...register("email", {
            pattern: {
              value: /^\S+@\S+\.\S+$/,
              message: "Invalid email",
            },
            required: "Email cannot be empty",
          })}
        />
        {errors.email && <p>{errors.email.message}</p>}

        <label>Age </label>
        <input
          {...register("age", {
            required: "Age is required",
            valueAsNumber: true,
            validate: (value) => value >= 18 || "Must be at least 18",
          })}
        />
        {errors.age && <p>{errors.age.message}</p>}

        <label>Password </label>
        <input
          type="password"
          {...register("password", {
            minLength: {
              value: 8,
              message: "Minimum 8 characters",
            },
            required: "Password cannot be empty",
          })}
        />
        {errors.password && <p>{errors.password.message}</p>}

        <label>Confirm Password </label>
        <input
          type="password"
          {...register("confirmPassword", {
            validate: (value) => {
              let password = getValues("password");
              return value === password || "Password do not match";
            },
            required: "Please confirm your password",
          })}
        />
        {errors.confirmPassword && <p>{errors.confirmPassword.message}</p>}

        <button type="submit" disabled={isSubmitting}>
          {isSubmitting ? "Submitting..." : "Submit"}
        </button>
      </form>
      {status && <p>{status}</p>}
    </div>
  );
}

export default UserForm;

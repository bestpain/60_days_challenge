// store steps in a config
// calulcate steps based on config size
// on click of next change step number

// shared form state across steps
// next/back navigation
// validation before moving forward
// preserve entered data when navigating backward
// prevent submission until all required data is valid
// submit the final combined object

import { useState, useRef } from "react";
import { CustomerDetails } from "./CustomerDetails";
import { Review } from "./Review";
import { ShippingAddress } from "./ShippingAddress";

const config = [
  { component: CustomerDetails, name: "customerDetails" },
  { component: ShippingAddress, name: "shippingAddress" },
  { component: Review, name: "review" },
];

const Checkout = () => {
  const [currentStep, setCurrentStep] = useState(0);
  let currentStepName = config[currentStep].name;

  const [checkoutData, setCheckOutData] = useState({
    customerDetails: {
      name: "",
      email: "",
      phone: "",
    },
    shippingAddress: {
      address: "",
      city: "",
      pincode: "",
    },
  });

  const [errors, setErrors] = useState({
    customerDetails: {
      name: "",
      email: "",
      phone: "",
    },
    shippingAddress: {
      address: "",
      city: "",
      pincode: "",
    },
  });

  const register = useRef(null);

  const onFormChangeHandler = (e) => {
    const { value, name } = e.target;
    setCheckOutData((prev) => ({
      ...prev,
      [currentStepName]: { ...prev[currentStepName], [name]: value },
    }));
  };

  const registerValidation = (validateFn) => {
    register.current = validateFn;
  };

  const moveToNextStep = () => {
    setCurrentStep((prev) => prev + 1);
  };

  const moveToPreviousStep = () => {
    setCurrentStep((prev) => prev - 1);
  };

  const handleNext = () => {
    let status = register.current(checkoutData[currentStepName]);
    console.log(status);
    if (status) moveToNextStep();
  };

  const renderFormForCurrentStep = () => {
    const Component = config[currentStep].component;
    return (
      <Component
        // error={error[currentStepName]}
        // handleError={setError}
        formValue={
          currentStepName == "review"
            ? checkoutData
            : checkoutData[currentStepName]
        }
        handleFormChange={onFormChangeHandler}
        validationRegistration={registerValidation}
      />
    );
  };

  return (
    <div>
      <div>{renderFormForCurrentStep()}</div>
      <div>
        {currentStep != 0 && <button onClick={moveToPreviousStep}>Back</button>}
        {currentStep == config.length - 1 ? (
          <button>Submit</button>
        ) : (
          <button onClick={handleNext}>Next</button>
        )}
      </div>
    </div>
  );
};

export default Checkout;

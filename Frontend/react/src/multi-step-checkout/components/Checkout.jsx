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

const STEPS = [
  { name: "customerDetails", component: CustomerDetails, type: "form" },
  { name: "shippingAddress", component: ShippingAddress, type: "form" },
  { name: "review", component: Review, type: "review" },
];

const INITIAL_CHECKOUT_DATA = {
  customerDetails: { name: "", email: "", phone: "" },
  shippingAddress: { address: "", city: "", pincode: "" },
};

const Checkout = () => {
  const [currentStep, setCurrentStep] = useState(0);
  const [checkoutData, setCheckoutData] = useState(INITIAL_CHECKOUT_DATA);
  const [errors, setErrors] = useState({
    customerDetails: {},
    shippingAddress: {},
  });

  /* * Current step registers its validation * function here. */
  const validationRef = useRef(null);
  const currentStepConfig = STEPS[currentStep];
  const {
    name: currentStepName,
    component: StepComponent,
    type: stepType,
  } = currentStepConfig;
  const isFirstStep = currentStep === 0;
  const isLastStep = currentStep === STEPS.length - 1;

  /* ---------------------------------- */ /* Form Change */ /* ---------------------------------- */
  const handleFormChange = (event) => {
    const { name, value } = event.target;
    setCheckoutData((prev) => ({
      ...prev,
      [currentStepName]: { ...prev[currentStepName], [name]: value },
    }));

    /* * Clear the error for this field once * the user starts correcting it. */
    setErrors((prev) => ({
      ...prev,
      [currentStepName]: { ...prev[currentStepName], [name]: "" },
    }));
  };

  /* ---------------------------------- */ /* Validation Registration */ /* ---------------------------------- */
  const registerValidation = (validate) => {
    validationRef.current = validate;
  };

  /* ---------------------------------- */ /* Next */ /* ---------------------------------- */
  const handleNext = () => {
    if (!validationRef.current) {
      console.error(
        "Validation function is not registered for the current step.",
      );
      return;
    }
    const currentStepData = checkoutData[currentStepName];
    const result = validationRef.current(currentStepData);

    /* * Validator returns: * * { * isValid: boolean, * errors: {...} * } */
    setErrors((prev) => ({ ...prev, [currentStepName]: result.errors }));

    if (!result.isValid) {
      return;
    }
    setCurrentStep((prev) => prev + 1);
  };

  const handleBack = () => {
    setCurrentStep((prev) => prev - 1);
  };

  /* ---------------------------------- */ /* Submit */ /* ---------------------------------- */
  const handleSubmit = () => {
    const payload = {
      customer: checkoutData.customerDetails,
      shipping: checkoutData.shippingAddress,
    };
    console.log(
      "Final payload:",
      payload,
    ); /* * API call: * * await checkoutApi(payload); */
  };

  /* ---------------------------------- */ /* Render Current Step */ /* ---------------------------------- */
  const formValue =
    stepType === "review" ? checkoutData : checkoutData[currentStepName];

  return (
    <div>
      <h2>
        Step {currentStep + 1} of {STEPS.length}{" "}
      </h2>
      <StepComponent
        formValue={formValue}
        errors={errors[currentStepName]}
        handleFormChange={handleFormChange}
        validationRegistration={registerValidation}
      />
      <div>
        {!isFirstStep && (
          <button type="button" onClick={handleBack}>
            Back
          </button>
        )}
        {!isLastStep ? (
          <button type="button" onClick={handleNext}>
            Next
          </button>
        ) : (
          <button type="button" onClick={handleSubmit}>
            Submit
          </button>
        )}
      </div>
    </div>
  );
};

export default Checkout;

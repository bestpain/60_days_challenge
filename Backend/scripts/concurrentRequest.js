let count = 1;

const getURL = (quantity) =>
  `http://localhost:8080/api/inventory/c1532012-8145-4931-8418-5757c9f8624d/reserve?quantity=${quantity}`;

const TOTAL_REQUESTS = 10;

const atomicUpdateUrl = (quantity) =>
  `http://localhost:8080/api/v2/inventory/c1532012-8145-4931-8418-5757c9f8624d/reserve?quantity=${quantity}`;

async function sendRequest(requestNumber) {
  const start = performance.now();

  try {
    const response = await fetch(getURL(count) || getURL(count), {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
    });

    const responseBody = await response.text();

    const duration = performance.now() - start;

    console.log(
      `Request ${requestNumber} | ` +
        `Status: ${response.status} | ` +
        `Time: ${duration.toFixed(2)}ms | ` +
        `Response: ${responseBody}`,
    );

    return {
      requestNumber,
      status: response.status,
      duration,
      responseBody,
    };
  } catch (error) {
    console.error(`Request ${requestNumber} FAILED | ${error.message}`);

    return {
      requestNumber,
      error: error.message,
    };
  }
}

async function runTest() {
  console.log(`Starting ${TOTAL_REQUESTS} concurrent requests...\n`);

  const start = performance.now();

  const requests = Array.from({ length: TOTAL_REQUESTS }, (_, index) => {
    return sendRequest(index + 1);
  });

  const results = await Promise.all(requests);

  const totalTime = performance.now() - start;

  console.log("\n-----------------------------");
  console.log("Concurrency test completed");
  console.log("-----------------------------");

  console.log(`Total requests: ${TOTAL_REQUESTS}`);
  console.log(`Total time: ${totalTime.toFixed(2)}ms`);

  const successful = results.filter(
    (result) => result.status >= 200 && result.status < 300,
  );

  console.log(`Successful: ${successful.length}`);
  console.log(`Failed: ${TOTAL_REQUESTS - successful.length}`);
}

runTest();

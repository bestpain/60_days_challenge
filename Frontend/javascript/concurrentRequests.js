const TOTAL_REQUESTS = 10;

const url = "http://localhost:8080/lab/cpu";

async function sendRequest(id) {
  const start = Date.now();

  try {
    const response = await fetch(url);
    const body = await response.text();

    console.log(
      `Request ${id} → ${response.status} → ${Date.now() - start}ms → ${body}`,
    );
  } catch (error) {
    console.error(`Request ${id} failed:`, error.message);
  }
}

async function main() {
  console.log(`Starting ${TOTAL_REQUESTS} concurrent requests...`);

  const start = Date.now();

  await Promise.all(
    Array.from({ length: TOTAL_REQUESTS }, (_, i) => sendRequest(i + 1)),
  );

  console.log(`All requests completed in ${Date.now() - start}ms`);
}

main();

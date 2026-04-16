## How to run the development server

Start the development server:

Open your browser and navigate to:
http://localhost:5173/

(or the URL shown in your terminal)

Note: Make sure your API server is running locally on
http://localhost:8080
(as configured in src/api.js) for API requests to work.


## How to run E2E tests

This project uses Cypress for E2E testing to ensure the main user flows work as expected.

1. Run the development server in one terminal tab:

npm run dev

    
2. Open the Cypress Test Runner in another terminal tab:

npx cypress open


3. Run tests in headless mode (terminal only):

npx cypress run
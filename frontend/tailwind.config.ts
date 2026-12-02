import type { Config } from "tailwindcss";

const config: Config = {
  content: [
    "./src/pages/**/*.{js,ts,jsx,tsx,mdx}",
    "./src/components/**/*.{js,ts,jsx,tsx,mdx}",
    "./src/app/**/*.{js,ts,jsx,tsx,mdx}",
  ],
  theme: {
    extend: {
      colors: {
        navy: {
          950: "#06101D",
          900: "#0A192F",
          800: "#112645",
          700: "#1B365D",
          600: "#274978",
        },
        brass: {
          50: "#FBF7EC",
          100: "#F5EAD0",
          200: "#EAD29D",
          400: "#D4AF5A",
          500: "#B8903A",
          600: "#967126",
          700: "#73541A",
        },
        slatebg: "#F8F7F4",
      },
      fontFamily: {
        sans: ["Vazirmatn", "Tahoma", "Arial", "sans-serif"],
      },
      boxShadow: {
        editorial: "0 18px 40px -18px rgba(10, 25, 47, 0.20)",
        card: "0 8px 24px -10px rgba(10, 25, 47, 0.10)",
      },
    },
  },
  plugins: [],
};

export default config;

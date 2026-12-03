// Tailwind v4 emits @layer, range media queries and oklch, which the old
// Chromium in the Yodeck signage player can't parse. Lower them after Tailwind.
export default {
  plugins: {
    '@tailwindcss/postcss': {},
    'postcss-preset-env': {
      browsers: 'chrome >= 88',
    },
  },
}

// Simple test to verify VueStripeProvider import
const { VueStripeProvider } = require('@vue-stripe/vue-stripe');

console.log('VueStripeProvider imported:', typeof VueStripeProvider);
console.log('VueStripeProvider has render function:', typeof VueStripeProvider.render === 'function');

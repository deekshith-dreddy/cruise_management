// Custom JS for Cruise Booking

// Example: External link warning
const externalLinks = document.querySelectorAll('a[target="_blank"]');
externalLinks.forEach(link => {
    link.addEventListener('click', (event) => {
        if (!confirm('You are about to open an external link. Continue?')) {
            event.preventDefault();
        }
    });
});
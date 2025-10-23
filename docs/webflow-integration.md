## Webflow Integration

Ensure `CORS_ALLOWED_ORIGINS` includes your Webflow domain (e.g., `https://your-site.webflow.io`).

### Public endpoints
- GET `/api/products/public` — fields: id, sku, name, price, thumbnailUrl, stock
- GET `/api/products/{id}` — product by id
- GET `/api/reports/summary` — totalSales, topProducts[3], lowStock[5]

### Examples
```javascript
// List products for a collection
fetch('https://api.yourdomain.com/api/products/public')
  .then(r => r.json())
  .then(data => {
    // Bind to Webflow CMS via custom code
  });

// Single product
fetch('https://api.yourdomain.com/api/products/123')
  .then(r => r.json())
  .then(product => console.log(product));
```

import { test, expect } from '@playwright/test';

test.describe('Frontend-Backend Integration', () => {
  test('should fetch and display sensors from backend', async ({ page }) => {
    await page.goto('/');

    // wait for sensors to load
    await page.waitForSelector('[data-testid="sensor-list"]', { timeout: 10000 });

    await expect(page.locator('h1')).toBeVisible();
    
    // check that we can see the sensor list container
    const sensorList = page.locator('[data-testid="sensor-list"]');
    await expect(sensorList).toBeVisible();
  });

  test('should connect to backend health endpoint', async ({ request }) => {
    // test backend connectivity
    const response = await request.get('http://localhost:8080/health');
    
    expect(response.ok()).toBeTruthy();
    expect(response.status()).toBe(200);
    
    const data = await response.json();
    expect(data).toHaveProperty('status', 'UP');
  });

  test('should fetch sensors from backend API', async ({ request }) => {
    // test sensors endpoint
    const response = await request.get('http://localhost:8080/sensors');
    
    expect(response.ok()).toBeTruthy();
    expect(response.status()).toBe(200);
    
    const data = await response.json();
    expect(Array.isArray(data)).toBeTruthy();
  });
});

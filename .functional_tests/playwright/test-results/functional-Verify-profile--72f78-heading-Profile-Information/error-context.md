# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: functional.spec.ts >> Verify /profile displays heading Profile Information
- Location: functional.spec.ts:66:5

# Error details

```
Error: expect(locator).toBeVisible() failed

Locator: locator('text=Profile Information')
Expected: visible
Timeout: 5000ms
Error: element(s) not found

Call log:
  - Expect "toBeVisible" with timeout 5000ms
  - waiting for locator('text=Profile Information')

```

```yaml
- heading "Sign in to your account" [level=2]
- textbox "Enter email"
- textbox "Enter password"
- button "Login"
- paragraph:
  - text: Don't have an account?
  - link "Click here to register":
    - /url: /register
```

# Test source

```ts
  1   |         import { test, expect } from '@playwright/test';
  2   | 
  3   | const baseUrl = process.env.BASE_URL || 'http://localhost:52378';
  4   | 
  5   | // Quick application health check (non-blocking — tests proceed even if unavailable)
  6   | test.beforeAll(async ({ request }) => {
  7   |   try {
  8   |     const resp = await request.get(baseUrl);
  9   |     if (resp.status() >= 500) {
  10  |       console.warn(`Warning: Application at ${baseUrl} returned status ${resp.status()}`);
  11  |     }
  12  |   } catch (e) {
  13  |     console.warn(`Warning: Application at ${baseUrl} is not reachable — tests will proceed`);
  14  |   }
  15  | });
  16  | 
  17  | test.describe('Login Page', () => {
  18  |   test.beforeEach(async ({ page }) => {
  19  |     await page.goto(`${baseUrl}/`);
  20  |     await page.waitForLoadState('networkidle');
  21  |     await page.screenshot({ path: 'screenshots/navigate-home.png', fullPage: true });
  22  |   });
  23  | 
  24  |   test('/ displays heading Sign in to your account page renders correctly', async ({ page }) => {
  25  | await expect(page.locator('text=Sign in to your account')).toBeVisible();
  26  |   });
  27  | 
  28  |   test('form submission works correctly', async ({ page }) => {
  29  | await page.locator('[placeholder="Enter email"]').fill('functional_test_1782973550_237858@example.com');  
  30  |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Enter email].png', fullPage: true });
  31  | await page.locator('[placeholder="Enter password"]').fill('TestPassword123!');  
  32  |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Enter password].png', fullPage: true });
  33  | await page.locator('button:has-text("Login"), input[type=submit], button').click();  
  34  |   await page.waitForTimeout(500);  
  35  |   await page.screenshot({ path: 'screenshots/click-button:has-text(Login), input[type=submit], button.png', fullPage: true });
  36  | await expect(page.locator('text=500')).toBeHidden();
  37  | await expect(page.locator('text=Exception')).toBeHidden();
  38  |   });
  39  | });
  40  | test('Page / renders without errors', async ({ page }) => {
  41  |   const response = await page.goto(`${baseUrl}/`);  
  42  |   expect(response).not.toBeNull();  
  43  |   expect(response!.status()).toBeLessThan(500);  
  44  |   await page.waitForLoadState('networkidle');  
  45  |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  46  | await expect(page.locator('text=Internal Server Error')).toBeHidden();
  47  | await expect(page.locator('text=NullPointerException')).toBeHidden();
  48  | await expect(page.locator('body')).toBeVisible();
  49  | await expect(page.locator('text=Sign in to your account')).toBeVisible();
  50  |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  51  | });
  52  | test('Submit empty form on / shows validation error', async ({ page }) => {
  53  |   const response = await page.goto(`${baseUrl}/`);  
  54  |   expect(response).not.toBeNull();  
  55  |   expect(response!.status()).toBeLessThan(500);  
  56  |   await page.waitForLoadState('networkidle');  
  57  |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  58  | await page.locator('button:has-text("Login"), input[type=submit], button').click();  
  59  |   await page.waitForTimeout(500);  
  60  |   await page.screenshot({ path: 'screenshots/click-button:has-text(Login), input[type=submit], button.png', fullPage: true });
  61  | await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  62  | await expect(page.locator('text=NullPointerException')).toBeHidden();
  63  | await expect(page.locator('body')).toBeVisible();
  64  |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  65  | });
  66  | test('Verify /profile displays heading Profile Information', async ({ page }) => {
  67  |   const response = await page.goto(`${baseUrl}/profile`);  
  68  |   expect(response).not.toBeNull();  
  69  |   expect(response!.status()).toBeLessThan(500);  
  70  |   await page.waitForLoadState('networkidle');  
  71  |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
> 72  | await expect(page.locator('text=Profile Information')).toBeVisible();
      |                                                        ^ Error: expect(locator).toBeVisible() failed
  73  |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  74  | });
  75  | test('Page /profile renders without errors', async ({ page }) => {
  76  |   const response = await page.goto(`${baseUrl}/profile`);  
  77  |   expect(response).not.toBeNull();  
  78  |   expect(response!.status()).toBeLessThan(500);  
  79  |   await page.waitForLoadState('networkidle');  
  80  |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  81  | await expect(page.locator('text=Internal Server Error')).toBeHidden();
  82  | await expect(page.locator('text=NullPointerException')).toBeHidden();
  83  | await expect(page.locator('body')).toBeVisible();
  84  | await expect(page.locator('text=Profile Information')).toBeVisible();
  85  |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  86  | });
  87  | test.describe('Registration Page', () => {
  88  |   test.beforeEach(async ({ page }) => {
  89  |     await page.goto(`${baseUrl}/register`);
  90  |     await page.waitForLoadState('networkidle');
  91  |     await page.screenshot({ path: 'screenshots/navigate-register.png', fullPage: true });
  92  |   });
  93  | 
  94  |   test('/register displays heading Registration page renders correctly', async ({ page }) => {
  95  | await expect(page.locator('text=Registration')).toBeVisible();
  96  |   });
  97  | 
  98  |   test('form submission works correctly', async ({ page }) => {
  99  | await page.locator('[placeholder="Firstname"]').fill('Firstname');  
  100 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Firstname].png', fullPage: true });
  101 | await page.locator('[placeholder="Lastname"]').fill('Lastname');  
  102 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Lastname].png', fullPage: true });
  103 | await page.locator('[placeholder="Email"]').fill('functional_test_1782973550_237858@example.com');  
  104 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Email].png', fullPage: true });
  105 | await page.locator('[placeholder="Password"]').fill('TestPassword123!');  
  106 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Password].png', fullPage: true });
  107 | await page.locator('[placeholder="Birthdate"]').fill('2026-01-15');  
  108 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Birthdate].png', fullPage: true });
  109 | await page.locator('[placeholder="Phone"]').fill('Phone');  
  110 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Phone].png', fullPage: true });
  111 | await page.locator('[placeholder="Address"]').fill('Address');  
  112 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Address].png', fullPage: true });
  113 | await page.locator('button:has-text("Register"), input[type=submit], button').click();  
  114 |   await page.waitForTimeout(500);  
  115 |   await page.screenshot({ path: 'screenshots/click-button:has-text(Register), input[type=submit], button.png', fullPage: true });
  116 | await expect(page.locator('text=500')).toBeHidden();
  117 | await expect(page.locator('text=Exception')).toBeHidden();
  118 | await expect(page.locator('a[href*=\'/\']')).toBeVisible();
  119 | await expect(page.locator('a[href*=\'/\']')).toBeVisible();
  120 |   });
  121 | });
  122 | test('Page /register renders without errors', async ({ page }) => {
  123 |   const response = await page.goto(`${baseUrl}/register`);  
  124 |   expect(response).not.toBeNull();  
  125 |   expect(response!.status()).toBeLessThan(500);  
  126 |   await page.waitForLoadState('networkidle');  
  127 |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  128 | await expect(page.locator('text=Internal Server Error')).toBeHidden();
  129 | await expect(page.locator('text=NullPointerException')).toBeHidden();
  130 | await expect(page.locator('body')).toBeVisible();
  131 | await expect(page.locator('text=Registration')).toBeVisible();
  132 |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  133 | });
  134 | test('Submit empty form on /register shows validation error', async ({ page }) => {
  135 |   const response = await page.goto(`${baseUrl}/register`);  
  136 |   expect(response).not.toBeNull();  
  137 |   expect(response!.status()).toBeLessThan(500);  
  138 |   await page.waitForLoadState('networkidle');  
  139 |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  140 | await page.locator('button:has-text("Register"), input[type=submit], button').click();  
  141 |   await page.waitForTimeout(500);  
  142 |   await page.screenshot({ path: 'screenshots/click-button:has-text(Register), input[type=submit], button.png', fullPage: true });
  143 | await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  144 | await expect(page.locator('text=NullPointerException')).toBeHidden();
  145 | await expect(page.locator('body')).toBeVisible();
  146 |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  147 | });
  148 | 
```
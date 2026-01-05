# Banking Frontend - Angular Application

## Quick Start

### Install Dependencies
```bash
npm install
```

### Run Development Server
```bash
npm start
```

Application will open at: http://localhost:4200

### Build for Production
```bash
npm run build
```

Production files will be in `dist/` directory.

### Run Tests
```bash
npm test
```

## Project Structure

```
src/
├── app/
│   ├── components/
│   │   └── dashboard.component.*     # Main dashboard
│   ├── services/
│   │   ├── account.service.ts        # Account API calls
│   │   └── transaction.service.ts    # Transaction API calls
│   ├── models/
│   │   └── banking.models.ts         # TypeScript interfaces
│   ├── app.component.ts              # Root component
│   └── app.module.ts                 # Main module
├── assets/                           # Static assets
├── index.html                        # Main HTML
├── main.ts                          # Bootstrap file
└── styles.css                        # Global styles
```

## Available Scripts

- `npm start` - Start development server
- `npm run build` - Build for production
- `npm test` - Run unit tests
- `npm run lint` - Lint code

## API Configuration

Backend API URL is configured in services:
- Default: `http://localhost:8080/api`

To change, update the `apiUrl` in each service file.

## Features

✅ Dashboard with account overview
✅ Deposit funds
✅ Withdraw funds  
✅ Transfer money
✅ Transaction history
✅ Real-time balance updates
✅ Responsive design

## Browser Support

- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)

import { Navigate, Route, Routes, useLocation } from 'react-router-dom';
import { LayoutShell } from './components/LayoutShell';
import { ErrorBoundary } from './components/ErrorBoundary';
import { DashboardPage } from './pages/DashboardPage';
import { EmployeePage } from './pages/EmployeePage';
import { LoginPage } from './pages/LoginPage';
import { ContractPage } from './pages/ContractPage';
import { SalaryPage } from './pages/SalaryPage';
import { AttendancePage } from './pages/AttendancePage';
import { HousingPage } from './pages/HousingPage';
import { ReportsPage } from './pages/ReportsPage';

function RequireAuth({ children }: { children: React.ReactNode }) {
  const location = useLocation();
  const token = localStorage.getItem('anjuleye_token');
  if (!token) {
    return <Navigate to="/login" replace state={{ from: location }} />;
  }
  return <>{children}</>;
}

export default function App() {
  return (
    <ErrorBoundary>
      <Routes>
        <Route path="/login" element={<LoginPage />} />
        <Route
          path="/"
          element={
            <RequireAuth>
              <LayoutShell>
                <DashboardPage />
              </LayoutShell>
            </RequireAuth>
          }
        />
        <Route
          path="/employees"
          element={
            <RequireAuth>
              <LayoutShell>
                <EmployeePage />
              </LayoutShell>
            </RequireAuth>
          }
        />
        <Route
          path="/contracts"
          element={
            <RequireAuth>
              <LayoutShell>
                <ContractPage />
              </LayoutShell>
            </RequireAuth>
          }
        />
        <Route
          path="/salaries"
          element={
            <RequireAuth>
              <LayoutShell>
                <SalaryPage />
              </LayoutShell>
            </RequireAuth>
          }
        />
        <Route
          path="/attendances"
          element={
            <RequireAuth>
              <LayoutShell>
                <AttendancePage />
              </LayoutShell>
            </RequireAuth>
          }
        />
        <Route
          path="/housing-subsidies"
          element={
            <RequireAuth>
              <LayoutShell>
                <HousingPage />
              </LayoutShell>
            </RequireAuth>
          }
        />
        <Route
          path="/reports"
          element={
            <RequireAuth>
              <LayoutShell>
                <ReportsPage />
              </LayoutShell>
            </RequireAuth>
          }
        />
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>
    </ErrorBoundary>
  );
}


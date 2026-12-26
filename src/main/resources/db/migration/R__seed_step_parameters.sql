INSERT INTO tb_step_parameter
    (area, event_type, product, variant, auxiliary_info, created_at, updated_at)
VALUES
-- FINANCE -> FinanceAuxiliaryInfo
('IT', 'FINANCE', 'MONTHLY_CHARGE', NULL,
 $json$
 {
   "creditParty": {"documentId": "12345678000199", "checkingAccount": "00011234567", "ispb": "12345678"},
   "transactionCode": "MC001",
   "currency": "BRL"
 }
 $json$::jsonb::text, now(), now()),

('IT', 'FINANCE', 'MONTHLY_CHARGE', 'LATE_FEE',
 $json$
 {
   "creditParty": {"documentId": "12345678000199", "checkingAccount": "00011234567", "ispb": "12345678"},
   "transactionCode": "MC002",
   "currency": "BRL"
 }
 $json$::jsonb::text, now(), now()),

('IT', 'FINANCE', 'REFUND', NULL,
 $json$
 {
   "debitParty": {"documentId": "12345678000199", "checkingAccount": "00011234567", "ispb": "12345678"},
   "transactionCode": "RF001",
   "currency": "BRL"
 }
 $json$::jsonb::text, now(), now()),

-- REPORT -> ReportAuxiliaryInfo
('GPS', 'REPORT', 'VEHICLE_ACTIVITY_SUMMARY', NULL,
 $json$
 {
   "reportType": "PDF",
   "isHistorical": false
 }
 $json$::jsonb::text, now(), now()),

('GPS', 'REPORT', 'VEHICLE_ACTIVITY_SUMMARY', 'HISTORICAL',
 $json$
 {
    "reportType": "XLSX",
    "isHistorical": true
 }
 $json$::jsonb::text, now(), now()),

('IT', 'REPORT', 'INVOICE_SUMMARY', NULL,
 $json$
 {
   "reportType": "PDF",
   "isHistorical": false
 }
 $json$::jsonb::text, now(), now()),

-- TICKET -> TicketAuxiliaryInfo
('IT', 'TICKET', 'SETTLEMENT_TICKET', NULL,
 $json$
 {
 }
 $json$::jsonb::text, now(), now()),

('IT', 'TICKET', 'SETTLEMENT_TICKET', 'MANUAL',
 $json$
 {
 }
 $json$::jsonb::text, now(), now())

ON CONFLICT ON CONSTRAINT uk_step_parameter
DO UPDATE SET
    auxiliary_info = EXCLUDED.auxiliary_info,
    updated_at     = now();
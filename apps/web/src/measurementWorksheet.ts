// Worksheet notes are client-side, temporary, and never production dimensions.
export const WORKSHEET_ROWS = ['Wall 1', 'Wall 2', 'Wall 3', 'Wall 4', 'Ceiling height', 'Door', 'Window', 'Sink drain center', 'Range', 'Refrigerator', 'Dishwasher', 'Utility / obstruction'] as const;
export const WORKSHEET_COLUMNS = ['From starting corner', 'Width / length', 'Above floor', 'Height'] as const;
export type WorksheetValues = Record<string, string>;

export function worksheetKey(row: string, column: string): string {
  return row + ':' + column;
}

export function formatWorksheet(values: WorksheetValues): string {
  const lines = ['RTA Cabinet Factory — customer measurement notes (inches)', 'Not verified dimensions. Confirm with your planner or designer before ordering.', ''];
  for (const row of WORKSHEET_ROWS) {
    const measurements = WORKSHEET_COLUMNS.map((column) => {
      const value = (values[worksheetKey(row, column)] ?? '').trim().replace(/[\r\n\t]+/g, ' ');
      return column + ': ' + (value || 'Not measured');
    });
    lines.push(row, ...measurements.map((measurement) => '  ' + measurement), '');
  }
  return lines.join('\n');
}

import { describe, expect, it } from 'vitest';
import { formatWorksheet, WORKSHEET_COLUMNS, WORKSHEET_ROWS, worksheetKey } from '../src/measurementWorksheet';

describe('measurement worksheet notes', () => {
  it('exports explicit units and unverified status without inventing missing measurements', () => {
    const notes = formatWorksheet({});
    expect(notes).toContain('(inches)');
    expect(notes).toContain('Not verified dimensions');
    expect(notes.match(/Not measured/g)).toHaveLength(WORKSHEET_ROWS.length * WORKSHEET_COLUMNS.length);
  });
  it('keeps fractional input and zero offsets while distinguishing unknown values', () => {
    const notes = formatWorksheet({
      [worksheetKey('Wall 1', 'Width / length')]: ' 35 3/8 ',
      [worksheetKey('Window', 'From starting corner')]: '0',
      [worksheetKey('Dishwasher', 'Height')]: '   ',
    });
    expect(notes).toContain('Wall 1\n  From starting corner: Not measured\n  Width / length: 35 3/8');
    expect(notes).toContain('Window\n  From starting corner: 0');
    expect(notes).toContain('Dishwasher\n  From starting corner: Not measured\n  Width / length: Not measured\n  Above floor: Not measured\n  Height: Not measured');
  });
  it('flattens pasted newlines and tabs and omits unexpected keys', () => {
    const notes = formatWorksheet({
      [worksheetKey('Door', 'Height')]: '81\n  1/8\t',
      unexpected: 'should not export',
    });
    expect(notes).toContain('Height: 81   1/8');
    expect(notes).not.toContain('should not export');
  });
});

// extract_rules.js
// Run in VS Code terminal: node extract_rules.js
//
// Reads your SonarQube JSON and prints out all the rule details
// you need to build your LLM prompt.

const fs = require('fs');

// ── Change this to your JSON file path ───────────────────────────────────────
const JSON_FILE = './before_rq2.json';
// ─────────────────────────────────────────────────────────────────────────────

const raw = fs.readFileSync(JSON_FILE, 'utf8');
const issues = JSON.parse(raw);

// Step 1: Collect unique rules with their details
const ruleMap = {};

for (const issue of issues) {
  const id = issue.rule;

  if (!ruleMap[id]) {
    ruleMap[id] = {
      id: id,
      type: issue.type,
      severity: issue.severity,
      count: 0,
      messages: [], // real example messages from SonarQube
    };
  }

  ruleMap[id].count++;

  // Collect up to 3 unique example messages per rule
  if (
    ruleMap[id].messages.length < 3 &&
    !ruleMap[id].messages.includes(issue.message)
  ) {
    ruleMap[id].messages.push(issue.message);
  }
}

// Step 2: Sort by severity (most critical first)
const severityOrder = { BLOCKER: 0, CRITICAL: 1, MAJOR: 2, MINOR: 3, INFO: 4 };
const rules = Object.values(ruleMap).sort(
  (a, b) => (severityOrder[a.severity] ?? 9) - (severityOrder[b.severity] ?? 9),
);

// Step 3: Print everything out cleanly
console.log('='.repeat(60));
console.log('SONARQUBE RULES EXTRACTED FROM YOUR JSON');
console.log(`Total issues : ${issues.length}`);
console.log(`Unique rules : ${rules.length}`);
console.log('='.repeat(60));

for (const rule of rules) {
  console.log('');
  console.log(`Rule ID   : ${rule.id}`);
  console.log(`Type      : ${rule.type}`);
  console.log(`Severity  : ${rule.severity}`);
  console.log(`Count     : ${rule.count} occurrences in your project`);
  console.log(`Messages  :`);
  rule.messages.forEach((msg) => console.log(`  - "${msg}"`));
  console.log('-'.repeat(60));
}

// Step 4: Print a summary table you can copy into your prompt
console.log('');
console.log('='.repeat(60));
console.log('SUMMARY TABLE  (copy this into your prompt)');
console.log('='.repeat(60));
console.log('');
console.log(
  `${'Rule ID'.padEnd(22)} ${'Type'.padEnd(15)} ${'Severity'.padEnd(10)} Count`,
);
console.log('-'.repeat(60));
for (const rule of rules) {
  console.log(
    `${rule.id.padEnd(22)} ${rule.type.padEnd(15)} ${rule.severity.padEnd(10)} ${rule.count}`,
  );
}

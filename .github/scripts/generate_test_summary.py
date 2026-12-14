import json
import os
import html
from pathlib import Path
from datetime import datetime, timezone

REPORT_PATH = Path("target/cucumber-reports/cucumber.json")
OUTPUT_DIR = Path("target/cucumber-reports")

OUTPUT_DIR.mkdir(parents=True, exist_ok=True)

# Initialize counters
scenario_counts = {
    "passed": 0,
    "failed": 0,
    "skipped": 0,
    "undefined": 0,
    "other": 0
}

step_counts = {
    "passed": 0,
    "failed": 0,
    "skipped": 0,
    "undefined": 0,
    "pending": 0,
    "ambiguous": 0,
    "other": 0
}

def get_status(result):
    return result.get("status", "undefined").lower()

if REPORT_PATH.exists():

    with REPORT_PATH.open(encoding="utf-8") as file:
        features = json.load(file)

    for feature in features:

        for scenario in feature.get("elements", []):

            # Ignore background elements
            if scenario.get("type") == "background":
                continue

            scenario_statuses = []

            # Include scenario steps
            all_results = scenario.get("steps", [])

            # Include before/after hook results
            all_results += scenario.get("before", [])
            all_results += scenario.get("after", [])

            for item in all_results:
                status = get_status(item.get("result", {}))

                if status not in step_counts:
                    status = "other"

                step_counts[status] += 1
                scenario_statuses.append(status)

            # Determine overall scenario status
            if "failed" in scenario_statuses:
                scenario_status = "failed"
            elif "undefined" in scenario_statuses:
                scenario_status = "undefined"
            elif "pending" in scenario_statuses or "ambiguous" in scenario_statuses:
                scenario_status = "other"
            elif "skipped" in scenario_statuses:
                scenario_status = "skipped"
            elif scenario_statuses and all(
                status == "passed" for status in scenario_statuses
            ):
                scenario_status = "passed"
            else:
                scenario_status = "other"

            scenario_counts[scenario_status] += 1

else:
    print("WARNING: Cucumber JSON report not found.")

total_scenarios = sum(scenario_counts.values())
total_steps = sum(step_counts.values())

passed = scenario_counts["passed"]
failed = scenario_counts["failed"]
skipped = scenario_counts["skipped"]
undefined = scenario_counts["undefined"]

pass_rate = (
    round((passed / total_scenarios) * 100, 2)
    if total_scenarios > 0 else 0
)

# GitHub Actions metadata
repository = os.getenv("GITHUB_REPOSITORY", "Local Execution")
branch = os.getenv("GITHUB_REF_NAME", "local")
commit = os.getenv("GITHUB_SHA", "local")
event = os.getenv("GITHUB_EVENT_NAME", "local")
workflow_url = os.getenv("WORKFLOW_URL", "#")
workflow_status = os.getenv("WORKFLOW_STATUS", "unknown")

commit_short = commit[:7]
execution_time = datetime.now(timezone.utc).strftime(
    "%Y-%m-%d %H:%M:%S UTC"
)

# Save plain text summary
summary = f"""
AUTOMATION EXECUTION SUMMARY

Repository       : {repository}
Branch           : {branch}
Commit           : {commit_short}
Trigger          : {event}
Workflow Status  : {workflow_status}

TEST SCENARIOS
Total            : {total_scenarios}
Passed           : {passed}
Failed           : {failed}
Skipped          : {skipped}
Undefined        : {undefined}
Other            : {scenario_counts['other']}
Pass Rate        : {pass_rate}%

TEST STEPS
Total            : {total_steps}
Passed           : {step_counts['passed']}
Failed           : {step_counts['failed']}
Skipped          : {step_counts['skipped']}
Undefined        : {step_counts['undefined']}
Pending          : {step_counts['pending']}
Ambiguous        : {step_counts['ambiguous']}

Execution Time   : {execution_time}

Workflow URL     : {workflow_url}
"""

(OUTPUT_DIR / "summary.txt").write_text(summary, encoding="utf-8")

# Generate HTML email
status_color = "#16a34a" if workflow_status == "success" else "#dc2626"

html_content = f"""
<html>
<body style="font-family:Arial,sans-serif;background:#f4f6f8;padding:24px;color:#263238;">
<div style="max-width:700px;margin:auto;background:#ffffff;border-radius:10px;overflow:hidden;">

  <div style="background:#172554;color:white;padding:24px;">
    <h2 style="margin:0;">Automation Execution Report</h2>
    <p style="margin-bottom:0;">Automation Exercise UI Testing</p>
  </div>

  <div style="padding:24px;">
    <p>Hello,</p>
    <p>The latest automation execution has completed.
    Here is the test summary:</p>

    <div style="background:#f8fafc;padding:18px;border-radius:8px;">
      <p><b>Workflow Status:</b>
      <span style="color:{status_color};font-weight:bold;">
      {html.escape(workflow_status.upper())}
      </span></p>

      <p><b>Repository:</b> {html.escape(repository)}</p>
      <p><b>Branch:</b> {html.escape(branch)}</p>
      <p><b>Commit:</b> {html.escape(commit_short)}</p>
      <p><b>Trigger:</b> {html.escape(event)}</p>
      <p><b>Execution Time:</b> {execution_time}</p>
    </div>

    <h3>Test Scenario Summary</h3>

    <table style="width:100%;border-collapse:collapse;text-align:center;">
      <tr style="background:#e2e8f0;">
        <th style="padding:12px;">Total</th>
        <th style="padding:12px;">Passed</th>
        <th style="padding:12px;">Failed</th>
        <th style="padding:12px;">Skipped</th>
      </tr>
      <tr>
        <td style="padding:14px;">{total_scenarios}</td>
        <td style="padding:14px;color:#16a34a;">{passed}</td>
        <td style="padding:14px;color:#dc2626;">{failed}</td>
        <td style="padding:14px;">{skipped}</td>
      </tr>
    </table>

    <p><b>Undefined:</b> {undefined}</p>
    <p><b>Pass Rate:</b> {pass_rate}%</p>

    <h3>Test Step Summary</h3>
    <ul>
      <li>Total steps: {total_steps}</li>
      <li>Passed: {step_counts['passed']}</li>
      <li>Failed: {step_counts['failed']}</li>
      <li>Skipped: {step_counts['skipped']}</li>
      <li>Undefined: {step_counts['undefined']}</li>
      <li>Pending: {step_counts['pending']}</li>
      <li>Ambiguous: {step_counts['ambiguous']}</li>
    </ul>

    <p>
      <a href="{html.escape(workflow_url)}"
         style="background:#2563eb;color:white;padding:12px 18px;
         text-decoration:none;border-radius:6px;display:inline-block;">
         View GitHub Actions Run
      </a>
    </p>

    <p style="font-size:13px;color:#64748b;">
      Detailed Cucumber HTML and JSON reports are attached to this email.
    </p>

    <hr style="border:none;border-top:1px solid #e2e8f0;">
    <p style="font-size:12px;color:#94a3b8;">
      This is an automated notification from GitHub Actions.
    </p>
  </div>
</div>
</body>
</html>
"""

(OUTPUT_DIR / "email-summary.html").write_text(
    html_content,
    encoding="utf-8"
)

print(summary)
print("HTML email summary generated successfully.")
# Understanding KMS Encryption Behavior: CLI vs Java SDK Implementation

## Table of Contents
- [Overview](#overview)
- [Target Audience](#target-audience)
- [Prerequisites](#prerequisites)
- [Technical Summary](#technical-summary)
- [Implementation Steps](#implementation-steps)
- [Troubleshooting](#troubleshooting)
- [References](#references)

## Overview
This document demonstrates the differences in handling plaintext encryption using AWS KMS through both CLI and SDK implementations, focusing on practical implementation and best practices.

## Target Audience
- Security Engineers
- Support Engineers
- Software Development Engineers (SDEs)
- Solutions Architects
- Security Consultants

## Prerequisites

### Required Tools
- AWS CLI installed and configured
- Java Development Kit (JDK) 11 or later
- Maven 3.x or later
Note: This implementation works identically in local environments. If using a local environment, ensure AWS credentials are properly configured using aws config.

### AWS KMS Key ARN Format
The AWS KMS key ARN follows this format:
\`\`\`
arn:aws:kms:<REGION>:<ACCOUNT_ID>:key/<KEY_ID>
\`\`\`
Example: arn:aws:kms:us-east-1:123456789012:key/1234abcd-12ab-34cd-56ef-1234567890ab

To get your KMS key ARN:
\`\`\`bash
aws kms list-keys --query 'Keys[*].KeyId' --output text
aws kms describe-key --key-id <KEY_ID> --query 'KeyMetadata.Arn' --output text
\`\`\`

Tip: Set your KMS ARN as an environment variable:
\`\`\`bash
export KMS_KEY_ARN=arn:aws:kms:<REGION>:<ACCOUNT_ID>:key/<KEY_ID>
\`\`\`

### Required Permissions
- AWS IAM permissions for KMS operations (kms:Encrypt, kms:Decrypt)
- Access to create and manage KMS keys

### Time Requirements
- Setup: 5 minutes
- Implementation: 15 minutes
- Testing: 5 minutes

[Continue with rest of documentation...]

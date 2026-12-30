# Accessibility

## Purpose

This document sets out the project's approach to building and maintaining accessible software, documentation, and contribution experiences. It is a reusable template: adapt it to the project's platforms, users, technology, and applicable requirements. Do not claim conformance until it has been assessed.

## Commitment

The project aims to make its products perceivable, operable, understandable, and robust for people with a wide range of abilities. Accessibility should be considered throughout planning, design, implementation, testing, release, and maintenance. Accessibility is an ongoing responsibility; no checklist or automated scan alone can guarantee an accessible product.

## Standards and guidance

Where applicable, use:

- **WCAG 2.2 Level AA** as the baseline target for web content and interfaces.
- The **WAI-ARIA Authoring Practices Guide** for accessible interaction patterns when native HTML elements are insufficient.
- Platform-specific accessibility guidance for mobile, desktop, and other supported environments.
- Accessibility laws, regulations, and contractual requirements that apply in the jurisdictions where the product is offered.

Document the applicable standard and target for each product surface. WCAG is primarily a web content standard; native applications and other products may require additional platform-specific criteria.

## Design and implementation principles

### Semantics and structure

- Prefer semantic HTML and native platform controls.
- Use a logical heading hierarchy and meaningful page or view structure.
- Give interactive controls accessible names, roles, states, and values.
- Associate form fields with visible labels and clear instructions.
- Group related content and controls programmatically where appropriate.

### Keyboard and alternative input

- Make essential functionality available through a keyboard and supported alternative input methods.
- Provide visible, predictable focus indicators and a logical focus order.
- Do not create keyboard traps; provide clear ways to enter and leave interactive components.
- Follow platform conventions for keyboard interaction.
- Make pointer targets sufficiently large and spaced, considering WCAG and platform guidance.

### Colour and visual presentation

- Never use colour as the only way to convey information.
- Meet applicable contrast requirements for text, controls, and meaningful graphical content.
- Support text resizing and zoom without loss of content or functionality.
- Prevent clipping, overlap, and unnecessary horizontal scrolling at narrow viewport sizes.
- Respect preferences such as reduced motion, increased contrast, and text scaling where supported.
- Avoid flashing content that could trigger photosensitive reactions.

### Images, audio, and video

- Provide meaningful alternative text for informative images and empty alternative text for decorative images where appropriate.
- Provide captions for prerecorded video with audio, and live captions where required and feasible.
- Provide transcripts for audio-only content and useful text alternatives for audiovisual content.
- Do not communicate essential instructions only through images, audio, or video.
- Ensure media controls are accessible and clearly labelled.

### Motion and animation

- Avoid unnecessary movement and animation.
- Respect reduced-motion preferences where supported.
- Do not use motion as the only way to communicate important information.
- Give users control over automatically moving or scrolling content when required by the applicable standard.
- Avoid interactions that depend on precise or rapid gestures without an accessible alternative.

### Forms, errors, and feedback

- Provide persistent labels and clear field instructions.
- Identify errors in text and associate messages with relevant fields.
- Explain how to correct errors; do not rely on colour alone.
- Preserve user-entered information when validation fails, where practical.
- Make important status changes available to assistive technologies without unnecessary interruption.
- Use clear, consistent language.

### Content and documents

- Use descriptive headings, meaningful link text, and useful page titles.
- Explain specialised terms and avoid unnecessary jargon.
- Structure documents with real headings, lists, and table headers.
- Ensure downloadable documents are accessible or provide an equivalent accessible format.

## Accessibility testing

Combine automated checks, manual review, and assistive-technology testing. Depending on the product, consider:

- Keyboard-only navigation and focus visibility.
- Screen-reader testing with relevant browser, operating-system, and assistive-technology combinations.
- Text resizing, zoom, reflow, and narrow viewport testing.
- Colour contrast and non-colour visual cues.
- Form labels, instructions, validation, and error announcements.
- Captions, transcripts, media controls, and reduced-motion behaviour.
- Automated accessibility scans as one source of evidence, not proof of conformance.
- Usability testing with people with disabilities when feasible and appropriate.

Record the environments tested, findings, and known limitations. Re-test affected areas after changes.

## Reporting an accessibility issue

Report accessibility barriers through the project's established issue or support process. Include, where possible:

- The affected page, screen, feature, or workflow.
- Steps to reproduce the barrier.
- Expected and actual behaviour.
- Browser, operating system, device, and assistive technology, including versions where known.
- The impact on completing the task and any workaround.
- Supporting screenshots or recordings, where safe and appropriate.

Do not include passwords, tokens, personal information, or other sensitive data in public reports. If an issue may also be a security vulnerability, use the private process in `SECURITY.md`, not a public issue.

## Prioritisation and remediation

Prioritise issues based on user impact, the importance of the affected task, available workarounds, and the number of people affected.

- **Critical:** An essential task is blocked and no reasonable workaround exists.
- **High:** A significant feature or workflow is difficult or impossible for some users to use.
- **Medium:** A barrier causes notable friction or reduced functionality, but a workaround exists.
- **Low:** A minor issue with limited impact.

These categories are guidance, not a substitute for assessing actual user impact. Track accepted limitations and remediation work in the issue tracker.

## Contribution expectations

Contributors should:

- Consider accessibility when proposing, implementing, and reviewing changes.
- Use semantic markup and platform-native accessibility features.
- Avoid introducing inaccessible interaction patterns.
- Add accessibility checks to tests where practical.
- Include relevant accessibility considerations in pull requests.
- Report barriers respectfully and provide enough information to reproduce them.

Review accessibility alongside functionality, security, performance, maintainability, and visual quality.

## Project-specific accessibility profile

Complete this section for each project or product.

| Item | Project decision |
|---|---|
| Applicable standard | [e.g. WCAG 2.2] |
| Target conformance level | [e.g. Level AA, where applicable] |
| Supported platforms | [Web, mobile, desktop, or other] |
| Assistive technologies tested | [List tested combinations] |
| Automated testing tools | [List tools and usage] |
| Manual testing process | [Describe the process] |
| Issue reporting route | [Provide the reporting route] |
| Accessibility owner | [Role, team, or contact] |
| Last reviewed | [YYYY-MM-DD] |

## Review and maintenance

Review this document when platforms or requirements change, after significant accessibility findings or user feedback, and periodically as part of normal maintenance. Keep it aligned with actual project practices. Remove placeholders and document known exceptions before publishing a project-specific accessibility statement.

## Related documents

- `README.md` — project overview and getting started.
- `CONTRIBUTING.md` — contribution process and expectations.
- `SECURITY.md` — private reporting of security vulnerabilities.
- `SUPPORT.md` — support channels and help requests.
- `TESTING & QA.md` — testing strategy and quality assurance.
- `DESIGN.md` — design principles and interface guidelines.

## Disclaimer

This document is a practical template, not a legal certification, accessibility audit, or guarantee of compliance. Each project should assess its products against the standards and legal requirements that apply to them.

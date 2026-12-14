# Release notes

Starting from version 7.0.0, we note changes and new features per release in this file.

## 9.0.0

- Support for IP-ranges in regular policies [#303](https://github.com/OpenConext/OpenConext-pdp/issues/303)

## 8.2.1

- Use application-specific useragent string for outgoing http requests [#288](https://github.com/OpenConext/OpenConext-pdp/issues/289)

## 8.2.0

- Add database migration to remove obsolete columns and tables on databases upgraded from 8.0.2, where the 8.1.0 migration is skipped.
- Migrated to Spring Boot 4.1.0 (#292)
- Fix stickyness for outgoing http-requests (#288)

## 8.1.0

- Add database migration to remove obsolete columns and tables.

## 8.0.2

 - Fix for non-null columns to be nullable - backward compatible

## 8.0.1

- Revert database migration to retain backward compatibility.

## 8.0.0

- Removed all obsolete functionality previously used in the Dashboard API, Pdp GUI and usages of
  the Manage API.([#246](https://github.com/OpenConext/OpenConext-pdp/issues/246))
- Added test cases to the `test-harnass`.
- Altered the primary key of `pdp_policies` from `medium_int` to `big_int`
  ([#285](https://github.com/OpenConext/OpenConext-pdp/issues/285))
- Updated dependencies

## 7.6.0

- Only increment the database policy push version when the push endpoint is called, not when the current node cache is outdated.

## 7.5.0

- Bugfix for syncing policy cache in multi-node env. After the in-memory policy cache version is
  permanently out of sync, the policies where refreshed in each call to the /decision endpoint. This has been fixed.

## 7.4.0

- Do not use the feature toggle `cachePolicies`, Use the increment version of the policy_version database to decide
  if policies need to be refreshed (e.g., only after push in another node).
- Do not differentiate between the decision endpoints in EB and Manage Playground
- Pretty-print failures of the `HarnassTest`.

## 7.3.0

- Change API paths to match the former PDP‑gui proxy rewrites; PDP now serves `/pdp/api/**` directly and exposes
  `/internal/health` and `/internal/info` endpoints without the GUI proxy (#251).
- Fix IdP‑based policies with multiple exempted (negated) Service Providers that previously generated a broken XACML
  condition and resulted in an `Indeterminate` decision; evaluation now works correctly (#250).
- Remove obsolete mail configuration and templates from the distribution.
- Fix dependabot

## 7.2.1

- Expose port 8082 in the container image

## 7.2.0

- Support grouped attribute conditions to allow AND between multiple values of the same attribute; added endpoint for Manage to
  generate XACML from the Manage JSON policy
  definition [OpenConext-manage#544](https://github.com/OpenConext/OpenConext-manage/issues/544).
  Endpoint: POST /pdp/api/manage/parse (basic-auth protected).
- Support IdP policies that apply to all SPs except a named few (negated SPs); empty ServiceProviders list is now allowed for
  such policies [OpenConext-manage#545](https://github.com/OpenConext/OpenConext-manage/issues/545).
- Fix policy access check to use coin:institution_guid instead of coin:
  institution_id [OpenConext-manage#551](https://github.com/OpenConext/OpenConext-manage/issues/551).
- Validate incoming policies and reject invalid ones; disallow empty SP entity IDs in
  policies [#244](https://github.com/OpenConext/OpenConext-pdp/issues/244). Note: an empty list of ServiceProviders is allowed
  when using the "exclude SPs" feature above.
- Logging improvements: log policy name on exceptions; only display policy XML in TRACE mode.
- Development: default local port changed to 8082 for the dev profile.
  Configuration notes:
- The new Manage features (negated SPs, grouped attributes, XACML preview) require a compatible Manage release
  (OpenConext-manage 9.4.0 or newer). This version of PDP will run fine Manage >=9.0.1 releases, but the new features
  will not be available.

## 7.1.0

- Build arm64 container images
- Remove old PDD-gui related mailer code [#237](https://github.com/OpenConext/OpenConext-pdp/issues/237)

## 7.0.0

Note: this version requires Manage version 7.4 or higher. See [MIGRATION.md](MIGRATION.md)
for instructions for the migration from PDP-gui to Manage.

- migrate to Java 21
- migrate to Spring Boot 3
- upgrade OAuth client
- remove PDP-gui (replaced by new functionality of Manage)
- fix queries to SAB for users whose uid contains a "@" [#240](https://github.com/OpenConext/OpenConext-pdp/issues/240)

package org.migor.feedless.analytics

import org.migor.feedless.AppProfiles
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component

@Component
@Profile("!" + AppProfiles.analytics)
class NoopAnalytics : Analytics {
  override suspend fun track() = Unit
}

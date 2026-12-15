package com.relewise.client.model;

import com.fasterxml.jackson.annotation.*;
import javax.annotation.Nullable;
import java.io.IOException;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Arrays;
import java.util.UUID;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
    
/** a <code>Filter</code> that can filter on the products recently purchased by the <code>Company</code> associated to the <code>User</code> used in this query. */
@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.EXISTING_PROPERTY,
    property = "$type",
    defaultImpl = ProductRecentlyPurchasedByUserCompanyFilter.class)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductRecentlyPurchasedByUserCompanyFilter extends Filter implements IProductFilter
{
    public String $type = "Relewise.Client.Requests.Filters.ProductRecentlyPurchasedByUserCompanyFilter, Relewise.Client";
    /** The time from which a <code>Product</code> should have been bought by any of the companies to be included by the filter. */
    public @Nullable OffsetDateTime sinceUtc;
    /** The number of minutes to look back for matching purchases. */
    public @Nullable Integer sinceMinutesAgo;
    /** Match each variant by its own purchase history. Products without variants use the product purchase history. Requires company variant purchase tracking to be enabled for the dataset. */
    public Boolean matchByVariant;
    public static ProductRecentlyPurchasedByUserCompanyFilter create(OffsetDateTime sinceUtc)
    {
        return new ProductRecentlyPurchasedByUserCompanyFilter(sinceUtc);
    }
    public ProductRecentlyPurchasedByUserCompanyFilter(OffsetDateTime sinceUtc)
    {
        this.sinceUtc = sinceUtc;
        this.negated = false;
    }
    /**
     * Creates a <code>Filter</code> that can filter on the products recently purchased by the <code>Company</code> associated to the <code>User</code> used in this query.
     * @param sinceUtc The time from which a Product should have been bought by any of the companies to be included by the filter.
     * @param negated Defines whether the Filter should exclude the matching entities instead of including the matching entities.
     */
    public static ProductRecentlyPurchasedByUserCompanyFilter create(OffsetDateTime sinceUtc, Boolean negated)
    {
        return new ProductRecentlyPurchasedByUserCompanyFilter(sinceUtc, negated);
    }
    /**
     * Creates a <code>Filter</code> that can filter on the products recently purchased by the <code>Company</code> associated to the <code>User</code> used in this query.
     * @param sinceUtc The time from which a Product should have been bought by any of the companies to be included by the filter.
     * @param negated Defines whether the Filter should exclude the matching entities instead of including the matching entities.
     */
    public ProductRecentlyPurchasedByUserCompanyFilter(OffsetDateTime sinceUtc, Boolean negated)
    {
        this.sinceUtc = sinceUtc;
        this.negated = negated;
    }
    public ProductRecentlyPurchasedByUserCompanyFilter()
    {
        this.negated = false;
    }
    /** The time from which a <code>Product</code> should have been bought by any of the companies to be included by the filter. */
    public @Nullable OffsetDateTime getSinceUtc()
    {
        return this.sinceUtc;
    }
    /** The number of minutes to look back for matching purchases. */
    public @Nullable Integer getSinceMinutesAgo()
    {
        return this.sinceMinutesAgo;
    }
    /** Match each variant by its own purchase history. Products without variants use the product purchase history. Requires company variant purchase tracking to be enabled for the dataset. */
    public Boolean getMatchByVariant()
    {
        return this.matchByVariant;
    }
    /** The time from which a <code>Product</code> should have been bought by any of the companies to be included by the filter. */
    public ProductRecentlyPurchasedByUserCompanyFilter setSinceUtc(@Nullable OffsetDateTime sinceUtc)
    {
        this.sinceUtc = sinceUtc;
        return this;
    }
    /** The number of minutes to look back for matching purchases. */
    public ProductRecentlyPurchasedByUserCompanyFilter setSinceMinutesAgo(@Nullable Integer sinceMinutesAgo)
    {
        this.sinceMinutesAgo = sinceMinutesAgo;
        return this;
    }
    /** Match each variant by its own purchase history. Products without variants use the product purchase history. Requires company variant purchase tracking to be enabled for the dataset. */
    public ProductRecentlyPurchasedByUserCompanyFilter setMatchByVariant(Boolean matchByVariant)
    {
        this.matchByVariant = matchByVariant;
        return this;
    }
    @Override
    public ProductRecentlyPurchasedByUserCompanyFilter setNegated(Boolean negated)
    {
        this.negated = negated;
        return this;
    }
    @Override
    public ProductRecentlyPurchasedByUserCompanyFilter setSettings(@Nullable FilterSettings settings)
    {
        this.settings = settings;
        return this;
    }
}

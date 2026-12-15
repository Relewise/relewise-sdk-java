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
    
@JsonIgnoreProperties(ignoreUnknown = true)
public class VariantCompanyPurchaseInfo
{
    /** The current company's most recent purchase of this variant, or null if only its parent purchased it. */
    public @Nullable OffsetDateTime mostRecentPurchasedUtc;
    public @Nullable VariantPurchaseInfo purchasedByParentCompany;
    public static VariantCompanyPurchaseInfo create(@Nullable OffsetDateTime mostRecentPurchasedUtc, @Nullable VariantPurchaseInfo purchasedByParentCompany)
    {
        return new VariantCompanyPurchaseInfo(mostRecentPurchasedUtc, purchasedByParentCompany);
    }
    public VariantCompanyPurchaseInfo(@Nullable OffsetDateTime mostRecentPurchasedUtc, @Nullable VariantPurchaseInfo purchasedByParentCompany)
    {
        this.mostRecentPurchasedUtc = mostRecentPurchasedUtc;
        this.purchasedByParentCompany = purchasedByParentCompany;
    }
    public VariantCompanyPurchaseInfo()
    {
    }
    /** The current company's most recent purchase of this variant, or null if only its parent purchased it. */
    public @Nullable OffsetDateTime getMostRecentPurchasedUtc()
    {
        return this.mostRecentPurchasedUtc;
    }
    public @Nullable VariantPurchaseInfo getPurchasedByParentCompany()
    {
        return this.purchasedByParentCompany;
    }
    /** The current company's most recent purchase of this variant, or null if only its parent purchased it. */
    public VariantCompanyPurchaseInfo setMostRecentPurchasedUtc(@Nullable OffsetDateTime mostRecentPurchasedUtc)
    {
        this.mostRecentPurchasedUtc = mostRecentPurchasedUtc;
        return this;
    }
    public VariantCompanyPurchaseInfo setPurchasedByParentCompany(@Nullable VariantPurchaseInfo purchasedByParentCompany)
    {
        this.purchasedByParentCompany = purchasedByParentCompany;
        return this;
    }
}

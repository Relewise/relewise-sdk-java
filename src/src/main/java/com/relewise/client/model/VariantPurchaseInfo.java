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
public class VariantPurchaseInfo
{
    public OffsetDateTime mostRecentPurchasedUtc;
    public static VariantPurchaseInfo create(OffsetDateTime mostRecentPurchasedUtc)
    {
        return new VariantPurchaseInfo(mostRecentPurchasedUtc);
    }
    public VariantPurchaseInfo(OffsetDateTime mostRecentPurchasedUtc)
    {
        this.mostRecentPurchasedUtc = mostRecentPurchasedUtc;
    }
    public VariantPurchaseInfo()
    {
    }
    public OffsetDateTime getMostRecentPurchasedUtc()
    {
        return this.mostRecentPurchasedUtc;
    }
    public VariantPurchaseInfo setMostRecentPurchasedUtc(OffsetDateTime mostRecentPurchasedUtc)
    {
        this.mostRecentPurchasedUtc = mostRecentPurchasedUtc;
        return this;
    }
}

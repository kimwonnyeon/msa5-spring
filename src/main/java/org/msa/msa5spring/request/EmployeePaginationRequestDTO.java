package org.msa.msa5spring.request;

import jakarta.validation.constraints.Min;

public record EmployeePaginationRequestDTO(
       @Min(value = 1, message="1이상만 허용")
        Integer page,
        Integer limit
) {
        public EmployeePaginationRequestDTO{
                page = page !=null ? page:1;
                limit = limit !=null ?limit:10;
        }
}

package net.badr.virementservice.queries;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GetVirementByIdQuery {
    private String id;
}

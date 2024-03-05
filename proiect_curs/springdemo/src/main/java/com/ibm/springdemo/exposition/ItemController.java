package com.ibm.springdemo.exposition;


import com.ibm.springdemo.domain.Item;
import com.ibm.springdemo.dto.ItemDto;
import com.ibm.springdemo.service.ConsultItemService;
import com.ibm.springdemo.service.CreateItemService;
import com.ibm.springdemo.service.DeleteItemService;
import com.ibm.springdemo.service.UpdateItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/item")
public class ItemController {

    @Autowired
    private ItemMapperService itemMapperService;

    @Autowired
    private ConsultItemService consultItemService;

    @Autowired
    private CreateItemService createItemService;

    @Autowired
    private DeleteItemService deleteItemService;

    @Autowired
    private UpdateItemService updateItemService;

    @PostMapping("create")
    public ResponseEntity<String> createBook(@RequestBody ItemDto dto) {
        Item item = itemMapperService.mapToDomainForCreate(dto);
        createItemService.create(item);
        return ResponseEntity.ok("Item Id: "+item.getId());
        //return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/all")
    public ResponseEntity<List<ItemDto>> getAllItems(@RequestParam(defaultValue = "0") int page,
                                                     @RequestParam(defaultValue = "10") int size) {
        Page<Item> itemPage = consultItemService.consultAll(page, size);
        List<ItemDto> dtos = itemPage.getContent().stream()
                .map(itemMapperService::mapFromDomain)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemDto> getItemsById(@PathVariable("id") String itemId){
        ItemDto dto = itemMapperService.mapFromDomain(consultItemService.consult(itemId));
        return ResponseEntity.ok(dto);
    }

    @PutMapping
    public ResponseEntity<Void> updateBook(@RequestBody ItemDto dto, @RequestParam String itemId) {
        Item item = itemMapperService.mapToDomainForUpdate(dto, itemId);
        updateItemService.updateItem(item);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestParam String itemId) {
        Item item = consultItemService.consult(itemId);
        deleteItemService.delete(item);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

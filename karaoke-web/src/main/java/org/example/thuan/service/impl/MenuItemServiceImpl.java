package org.example.thuan.service.impl;

import org.example.thuan.dto.MenuItemDTO;
import org.example.thuan.dto.MenuItemForm;
import org.example.thuan.entity.MenuItem;
import org.example.thuan.exception.ValidationException;
import org.example.thuan.mapper.MenuItemMapper;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;
import org.example.thuan.repository.MenuItemRepository;
import org.example.thuan.service.MenuItemService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class MenuItemServiceImpl implements MenuItemService {
    private final MenuItemRepository menuItemRepository;

    public MenuItemServiceImpl(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    @Override
    public Page<MenuItemDTO> findPage(PageRequest pageRequest) {
        return menuItemRepository.findPage(pageRequest).map(MenuItemMapper::toDTO);
    }

    @Override
    public Optional<MenuItemForm> findForm(String code) {
        return menuItemRepository.findByCode(code).map(MenuItemMapper::toForm);
    }

    @Override
    public void create(MenuItemForm form) {
        normalize(form);
        List<String> errors = validate(form);
        if (errors.isEmpty() && menuItemRepository.findByCode(form.getCode()).isPresent()) {
            errors.add("Mã món " + form.getCode() + " đã tồn tại");
        }
        ValidationException.throwIfAny(errors);
        menuItemRepository.insert(new MenuItem(UUID.randomUUID(), form.getCode(), form.getName(),
                parsePrice(form.getPrice())));
    }

    @Override
    public void update(MenuItemForm form) {
        normalize(form);
        ValidationException.throwIfAny(validate(form));
        MenuItem item = getMenuItem(form.getCode());
        item.setName(form.getName());
        item.setPrice(parsePrice(form.getPrice()));
        menuItemRepository.update(item);
    }

    @Override
    public void delete(String code) {
        getMenuItem(code);
        menuItemRepository.delete(code);
    }

    private MenuItem getMenuItem(String code) {
        return menuItemRepository.findByCode(code)
                .orElseThrow(() -> new ValidationException("Không tìm thấy món " + code));
    }

    private void normalize(MenuItemForm form) {
        form.setCode(form.getCode().toUpperCase());
    }

    private List<String> validate(MenuItemForm form) {
        List<String> errors = new ArrayList<>();
        if (!form.getCode().matches("MN\\d{3}")) {
            errors.add("Mã món phải có dạng MN + 3 chữ số (VD: MN001)");
        }
        if (form.getName().isEmpty()) {
            errors.add("Tên món không được để trống");
        }
        Long price = parsePrice(form.getPrice());
        if (price == null) {
            errors.add("Giá món phải là số");
        } else if (price <= 0) {
            errors.add("Giá món phải lớn hơn 0");
        }
        return errors;
    }

    private Long parsePrice(String text) {
        try {
            return Long.parseLong(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}

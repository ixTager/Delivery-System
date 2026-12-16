package com.ixtager.deliverysystem.service.box;

import com.ixtager.deliverysystem.entity.Box;
import com.ixtager.deliverysystem.request.box.BoxCreateRequest;
import com.ixtager.deliverysystem.request.box.BoxUpdateRequest;

import java.util.List;

public interface IBoxService {
    List<Box> getBoxesByOrderId(Long orderId);
    List<Box> getAllBoxes();
    Box getBoxById(Long id);
    Box getBoxByNumber(Integer number);
    Box createBox(BoxCreateRequest boxCreateRequest);
    Box updateBox(Long id, BoxUpdateRequest boxUpdateRequest);
    boolean deleteBox(Long id);
}

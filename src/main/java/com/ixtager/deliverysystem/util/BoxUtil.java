package com.ixtager.deliverysystem.util;

import com.ixtager.deliverysystem.entity.Box;
import com.ixtager.deliverysystem.request.box.BoxUpdateRequest;
import org.springframework.stereotype.Service;

@Service
public class BoxUtil {
    public Box setNewDataToBox(Box target, BoxUpdateRequest boxUpdateRequest ) {
        if (target == null)
            throw new IllegalArgumentException("Box is null");
        if (boxUpdateRequest == null)
            throw new IllegalArgumentException("BoxUpdateRequest is null");

        target.setBoxNumber(boxUpdateRequest.getBoxNumber());
        target.setProducts(boxUpdateRequest.getProductList());
        return target;
    }
}

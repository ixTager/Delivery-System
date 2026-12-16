package com.ixtager.deliverysystem.service.box;

import com.ixtager.deliverysystem.entity.Box;
import com.ixtager.deliverysystem.jpa.BoxRepository;
import com.ixtager.deliverysystem.request.box.BoxCreateRequest;
import com.ixtager.deliverysystem.request.box.BoxUpdateRequest;
import com.ixtager.deliverysystem.util.BoxUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoxService implements IBoxService {
    private final BoxRepository boxRepository;
    private final BoxUtil boxUtil;

    @Override
    @Transactional(readOnly = true)
    public List<Box> getBoxesByOrderId(Long orderId) {
        return boxRepository.findBoxesByOrderId(orderId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Box> getAllBoxes() {
        return boxRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Box getBoxById(Long id) {
        return boxRepository.findById(id)
                .orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Box getBoxByNumber(Integer number) {
        return boxRepository.findBoxByBoxNumber(number)
                .orElse(null);
    }

    @Override
    @Transactional
    public Box createBox(BoxCreateRequest boxCreateRequest) {
        Box newBox = Box.builder()
                .boxNumber(boxCreateRequest.getBoxNumber())
                .build();
        return boxRepository.save(newBox);
    }

    @Override
    @Transactional
    public Box updateBox(Long id, BoxUpdateRequest boxUpdateRequest) {
        Box foundedBox = boxRepository.findBoxById(id)
                .orElse(null);
        if (foundedBox == null) return null;
        Box updatedBox = boxUtil.setNewDataToBox(foundedBox, boxUpdateRequest);
        return boxRepository.save(updatedBox);
    }

    @Override
    @Transactional
    public boolean deleteBox(Long id) {
        boolean exists = boxRepository.existsById(id);
        if (!exists) return false;
        boxRepository.deleteById(id);
        return true;
    }
}

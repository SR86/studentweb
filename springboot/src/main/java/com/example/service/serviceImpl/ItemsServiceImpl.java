package com.example.service.serviceImpl;

import com.example.domain.Items;
import com.example.mapper.ItemsMapper;
import com.example.service.ItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * springboot
 * com.example.service.serviceImpl
 * 86138
 * 2023 12 28
 * 22 05
 *
 * @author zmx
 * description :不可描述
 * @date 2023/12/28 22:05
 **/

@Service
public class ItemsServiceImpl implements ItemsService {
    @Autowired(required = false)
    private ItemsMapper itemsMapper;

    @Override
    public List<Items> findAlli(){
        return itemsMapper.findAlli();
    }

    @Override
    public void savei(Items items){
        itemsMapper.savei(items);
    }

    @Override
    public void deletei(String itemno) {
        itemsMapper.deletei(itemno);
    }

    @Override
        public List<Items> selecti(String itemname) {
        return itemsMapper.selecti(itemname);
    }

    @Override
    public void updatei(Items items) {
        itemsMapper.updatei(items);
    }


}

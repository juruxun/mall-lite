package com.blake.malllite.controller;

import com.blake.malllite.common.Result;
import com.blake.malllite.dto.CartAddDto;
import com.blake.malllite.dto.CartUpdateDto;
import com.blake.malllite.entity.Cart;
import com.blake.malllite.service.CartService;
import com.blake.malllite.vo.CartDetailVo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Tag("购物车接口")
@RestController
@RequestMapping("/cart")
public class CartController{
    @Resource
    private CartService cartService;
    @Operation(summary = "添加商品到购物车")
    @PostMapping
    public Result<Void> addCart(@RequestBody CartAddDto addDto){
        cartService.addCart(addDto);
        return Result.success(null);
    }
    @Operation(summary = "查询购物车列表")
    @GetMapping("/list")
    public Result<List<CartDetailVo>> getCartList(){
        List<CartDetailVo> list = cartService.getCartList();
        return Result.success(list);
    }
    @Operation(summary = "修改购物车商品数量")
    @PutMapping("/update")
    public Result<Void> updateCart(@RequestBody CartUpdateDto dto){
        cartService.updateCart(dto);
        return Result.success(null);
    }
    @Operation(summary = "删除购物车商品")
    @DeleteMapping("/{id}")
    public Result<Void> deleteCart(@PathVariable Long id){
        cartService.deleteCart(id);
        return Result.success(null);

    }

}

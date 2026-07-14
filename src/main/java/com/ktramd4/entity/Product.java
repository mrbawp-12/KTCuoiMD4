package com.ktramd4.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "product")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(min = 5, max = 50, message = "Tên sản phẩm phải từ 5 đến 50 ký tự")
    @Column(nullable = false, length = 50)
    private String name;
    @NotNull(message = "Giá bắt đầu không được để trống")
    @Min(value = 100000, message = "Giá bắt đầu phải từ 100.000 VND trở lên")
    @Column(nullable = false)
    private Double price;
    @NotBlank(message = "Tình trạng sản phẩm không được để trống")
    @Column(nullable = false)
    private String status;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id")
    @NotNull(message = "Loại sản phẩm không được để trống")
    private Category category;
}
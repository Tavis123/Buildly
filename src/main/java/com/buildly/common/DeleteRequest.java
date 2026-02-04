package com.buildly.common;

import lombok.Data;

import java.io.Serializable;

/**
 * @author Tavis
 * @date 2026-02-04
 * @desc 删除请求封装
 */
@Data
public class DeleteRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    private static final long serialVersionUID = 1L;
}

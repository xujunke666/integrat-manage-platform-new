package cn.iocoder.yudao.module.person.controller.admin.bpm;


import lombok.Data;

@Data
public class FormJson {

    // 如："是否中标"
    private Object title;
    // 如："ABCD"
    private Object field;
    // 如："是"
    private Object value;
}

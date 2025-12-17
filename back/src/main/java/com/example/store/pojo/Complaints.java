package com.example.store.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author 76EE15EC3260DE2E91C1B18FA40E81A6
 * @since 2025-11-01
 */
@TableName("complaints")
public class Complaints implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private String complaintid;

    private String orderno;

    private String productname;

    private String issuetype;

    private LocalDateTime submitdate;

    private String content;

    private Integer status;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    public String getComplaintid() {
        return complaintid;
    }

    public void setComplaintid(String complaintid) {
        this.complaintid = complaintid;
    }
    public String getOrderno() {
        return orderno;
    }

    public void setOrderno(String orderno) {
        this.orderno = orderno;
    }
    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }
    public String getIssuetype() {
        return issuetype;
    }

    public void setIssuetype(String issuetype) {
        this.issuetype = issuetype;
    }
    public LocalDateTime getSubmitdate() {
        return submitdate;
    }

    public void setSubmitdate(LocalDateTime submitdate) {
        this.submitdate = submitdate;
    }
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Complaints{" +
            "id=" + id +
            ", complaintid=" + complaintid +
            ", orderno=" + orderno +
            ", productname=" + productname +
            ", issuetype=" + issuetype +
            ", submitdate=" + submitdate +
            ", content=" + content +
            ", status=" + status +
        "}";
    }
}

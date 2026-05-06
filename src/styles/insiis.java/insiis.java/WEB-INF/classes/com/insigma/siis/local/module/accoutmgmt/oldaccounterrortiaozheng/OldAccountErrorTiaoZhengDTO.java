/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldaccounterrortiaozheng;
/*    */ 
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.module.accoutmgmt.oldaccounterrortiaozheng.OldAccountErrorTiaoZhengDTO;
/*    */ import java.util.Date;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OldAccountErrorTiaoZhengDTO
/*    */   implements Comparable<OldAccountErrorTiaoZhengDTO>
/*    */ {
/*    */   private Long aaz223;
/*    */   private Long aac001;
/*    */   private Long aae003;
/*    */   private Double aae020;
/*    */   private Double aae021;
/*    */   
/*    */   public Long getAaz223() {
/* 19 */     return this.aaz223;
/*    */   } private Double aae022; private Double aae023; private Date aae079; private String bjhsnm; private String aae140;
/*    */   public void setAaz223(Long aaz223) {
/* 22 */     this.aaz223 = aaz223;
/*    */   }
/*    */   public Long getAac001() {
/* 25 */     return this.aac001;
/*    */   }
/*    */   public void setAac001(Long aac001) {
/* 28 */     this.aac001 = aac001;
/*    */   }
/*    */   public Long getAae003() {
/* 31 */     return this.aae003;
/*    */   }
/*    */   public void setAae003(Long aae003) {
/* 34 */     this.aae003 = aae003;
/*    */   }
/*    */   public Double getAae020() {
/* 37 */     return this.aae020;
/*    */   }
/*    */   public void setAae020(Double aae020) {
/* 40 */     this.aae020 = aae020;
/*    */   }
/*    */   public Double getAae021() {
/* 43 */     return this.aae021;
/*    */   }
/*    */   public void setAae021(Double aae021) {
/* 46 */     this.aae021 = aae021;
/*    */   }
/*    */   public Double getAae022() {
/* 49 */     return this.aae022;
/*    */   }
/*    */   public void setAae022(Double aae022) {
/* 52 */     this.aae022 = aae022;
/*    */   }
/*    */   public Double getAae023() {
/* 55 */     return this.aae023;
/*    */   }
/*    */   public void setAae023(Double aae023) {
/* 58 */     this.aae023 = aae023;
/*    */   }
/*    */   public Date getAae079() {
/* 61 */     return this.aae079;
/*    */   }
/*    */   public void setAae079(Date aae079) {
/* 64 */     this.aae079 = aae079;
/*    */   }
/*    */   public String getBjhsnm() {
/* 67 */     return this.bjhsnm;
/*    */   }
/*    */   public void setBjhsnm(String bjhsnm) {
/* 70 */     this.bjhsnm = bjhsnm;
/*    */   }
/*    */   public String getAae140() {
/* 73 */     return this.aae140;
/*    */   }
/*    */   public void setAae140(String aae140) {
/* 76 */     this.aae140 = aae140;
/*    */   }
/*    */   public int compareTo(OldAccountErrorTiaoZhengDTO dto) {
/* 79 */     int aa = (int)(DateFactory.DateTranLong8(this.aae079).longValue() - DateFactory.DateTranLong8(dto.getAae079()).longValue());
/* 80 */     return aa;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldaccounterrortiaozheng\OldAccountErrorTiaoZhengDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

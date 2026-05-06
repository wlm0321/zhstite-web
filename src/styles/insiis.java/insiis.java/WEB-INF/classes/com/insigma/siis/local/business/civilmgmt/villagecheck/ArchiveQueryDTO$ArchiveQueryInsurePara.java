/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.villagecheck;
/*     */ 
/*     */ import com.insigma.siis.local.business.civilmgmt.villagecheck.ArchiveQueryDTO;
/*     */ import java.util.Date;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArchiveQueryInsurePara
/*     */ {
/*     */   private Long hkc001;
/*     */   private String aac003;
/*     */   private Long aac001;
/*     */   private String aae135;
/*     */   private String aae041;
/*     */   private String aae035;
/*     */   private String aac050;
/*     */   private String aae160;
/*     */   private String aac008;
/*     */   private String aac031;
/*     */   private Long aae002;
/*     */   private Long aae284;
/*     */   private String aae011;
/*     */   private String aae014;
/*     */   private Date aae217;
/*     */   private Date aae218;
/*     */   private Date aae036;
/*     */   private Long opseno;
/*     */   private Long aaz002;
/*     */   private boolean changeFlag;
/*     */   private boolean archiveFlag;
/*     */   private boolean propertyFlag;
/*     */   private String aaa121;
/*     */   private String title;
/*     */   private String functionid;
/*     */   
/*     */   public Long getAaz002() {
/* 625 */     return this.aaz002;
/*     */   }
/*     */   public void setAaz002(Long aaz002) {
/* 628 */     this.aaz002 = aaz002;
/*     */   }
/*     */   public Long getOpseno() {
/* 631 */     return this.opseno;
/*     */   }
/*     */   public void setOpseno(Long opseno) {
/* 634 */     this.opseno = opseno;
/*     */   }
/*     */   public String getAae041() {
/* 637 */     return this.aae041;
/*     */   }
/*     */   public void setAae041(String aae041) {
/* 640 */     this.aae041 = aae041;
/*     */   }
/*     */   public String getAae035() {
/* 643 */     return this.aae035;
/*     */   }
/*     */   public void setAae035(String aae035) {
/* 646 */     this.aae035 = aae035;
/*     */   }
/*     */   public String getAac050() {
/* 649 */     return this.aac050;
/*     */   }
/*     */   public void setAac050(String aac050) {
/* 652 */     this.aac050 = aac050;
/*     */   }
/*     */   public String getAae160() {
/* 655 */     return this.aae160;
/*     */   }
/*     */   public void setAae160(String aae160) {
/* 658 */     this.aae160 = aae160;
/*     */   }
/*     */   public String getAac008() {
/* 661 */     return this.aac008;
/*     */   }
/*     */   public void setAac008(String aac008) {
/* 664 */     this.aac008 = aac008;
/*     */   }
/*     */   public String getAac031() {
/* 667 */     return this.aac031;
/*     */   }
/*     */   public void setAac031(String aac031) {
/* 670 */     this.aac031 = aac031;
/*     */   }
/*     */   public Long getAae002() {
/* 673 */     return this.aae002;
/*     */   }
/*     */   public void setAae002(Long aae002) {
/* 676 */     this.aae002 = aae002;
/*     */   }
/*     */   public Long getAae284() {
/* 679 */     return this.aae284;
/*     */   }
/*     */   public void setAae284(Long aae284) {
/* 682 */     this.aae284 = aae284;
/*     */   }
/*     */   public String getAae011() {
/* 685 */     return this.aae011;
/*     */   }
/*     */   public void setAae011(String aae011) {
/* 688 */     this.aae011 = aae011;
/*     */   }
/*     */   public String getAae014() {
/* 691 */     return this.aae014;
/*     */   }
/*     */   public void setAae014(String aae014) {
/* 694 */     this.aae014 = aae014;
/*     */   }
/*     */   public boolean isChangeFlag() {
/* 697 */     return this.changeFlag;
/*     */   }
/*     */   public void setChangeFlag(boolean changeFlag) {
/* 700 */     this.changeFlag = changeFlag;
/*     */   }
/*     */   public String getAaa121() {
/* 703 */     return this.aaa121;
/*     */   }
/*     */   public void setAaa121(String aaa121) {
/* 706 */     this.aaa121 = aaa121;
/*     */   }
/*     */   public boolean isArchiveFlag() {
/* 709 */     return this.archiveFlag;
/*     */   }
/*     */   public void setArchiveFlag(boolean archiveFlag) {
/* 712 */     this.archiveFlag = archiveFlag;
/*     */   }
/*     */   public boolean isPropertyFlag() {
/* 715 */     return this.propertyFlag;
/*     */   }
/*     */   public void setPropertyFlag(boolean propertyFlag) {
/* 718 */     this.propertyFlag = propertyFlag;
/*     */   }
/*     */   public String getTitle() {
/* 721 */     return this.title;
/*     */   }
/*     */   public void setTitle(String title) {
/* 724 */     this.title = title;
/*     */   }
/*     */   public Date getAae217() {
/* 727 */     return this.aae217;
/*     */   }
/*     */   public void setAae217(Date aae217) {
/* 730 */     this.aae217 = aae217;
/*     */   }
/*     */   public Date getAae218() {
/* 733 */     return this.aae218;
/*     */   }
/*     */   public void setAae218(Date aae218) {
/* 736 */     this.aae218 = aae218;
/*     */   }
/*     */   public Date getAae036() {
/* 739 */     return this.aae036;
/*     */   }
/*     */   public void setAae036(Date aae036) {
/* 742 */     this.aae036 = aae036;
/*     */   }
/*     */   public String getFunctionid() {
/* 745 */     return this.functionid;
/*     */   }
/*     */   public void setFunctionid(String functionid) {
/* 748 */     this.functionid = functionid;
/*     */   }
/*     */   public Long getHkc001() {
/* 751 */     return this.hkc001;
/*     */   }
/*     */   public void setHkc001(Long hkc001) {
/* 754 */     this.hkc001 = hkc001;
/*     */   }
/*     */   public String getAac003() {
/* 757 */     return this.aac003;
/*     */   }
/*     */   public void setAac003(String aac003) {
/* 760 */     this.aac003 = aac003;
/*     */   }
/*     */   public String getAae135() {
/* 763 */     return this.aae135;
/*     */   }
/*     */   public void setAae135(String aae135) {
/* 766 */     this.aae135 = aae135;
/*     */   }
/*     */   public Long getAac001() {
/* 769 */     return this.aac001;
/*     */   }
/*     */   public void setAac001(Long aac001) {
/* 772 */     this.aac001 = aac001;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\villagecheck\ArchiveQueryDTO$ArchiveQueryInsurePara.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

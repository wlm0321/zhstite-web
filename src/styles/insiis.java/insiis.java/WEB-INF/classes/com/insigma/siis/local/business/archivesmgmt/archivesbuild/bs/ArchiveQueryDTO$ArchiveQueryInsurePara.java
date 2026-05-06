/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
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
/* 621 */     return this.aaz002;
/*     */   }
/*     */   public void setAaz002(Long aaz002) {
/* 624 */     this.aaz002 = aaz002;
/*     */   }
/*     */   public Long getOpseno() {
/* 627 */     return this.opseno;
/*     */   }
/*     */   public void setOpseno(Long opseno) {
/* 630 */     this.opseno = opseno;
/*     */   }
/*     */   public String getAae041() {
/* 633 */     return this.aae041;
/*     */   }
/*     */   public void setAae041(String aae041) {
/* 636 */     this.aae041 = aae041;
/*     */   }
/*     */   public String getAae035() {
/* 639 */     return this.aae035;
/*     */   }
/*     */   public void setAae035(String aae035) {
/* 642 */     this.aae035 = aae035;
/*     */   }
/*     */   public String getAac050() {
/* 645 */     return this.aac050;
/*     */   }
/*     */   public void setAac050(String aac050) {
/* 648 */     this.aac050 = aac050;
/*     */   }
/*     */   public String getAae160() {
/* 651 */     return this.aae160;
/*     */   }
/*     */   public void setAae160(String aae160) {
/* 654 */     this.aae160 = aae160;
/*     */   }
/*     */   public String getAac008() {
/* 657 */     return this.aac008;
/*     */   }
/*     */   public void setAac008(String aac008) {
/* 660 */     this.aac008 = aac008;
/*     */   }
/*     */   public String getAac031() {
/* 663 */     return this.aac031;
/*     */   }
/*     */   public void setAac031(String aac031) {
/* 666 */     this.aac031 = aac031;
/*     */   }
/*     */   public Long getAae002() {
/* 669 */     return this.aae002;
/*     */   }
/*     */   public void setAae002(Long aae002) {
/* 672 */     this.aae002 = aae002;
/*     */   }
/*     */   public Long getAae284() {
/* 675 */     return this.aae284;
/*     */   }
/*     */   public void setAae284(Long aae284) {
/* 678 */     this.aae284 = aae284;
/*     */   }
/*     */   public String getAae011() {
/* 681 */     return this.aae011;
/*     */   }
/*     */   public void setAae011(String aae011) {
/* 684 */     this.aae011 = aae011;
/*     */   }
/*     */   public String getAae014() {
/* 687 */     return this.aae014;
/*     */   }
/*     */   public void setAae014(String aae014) {
/* 690 */     this.aae014 = aae014;
/*     */   }
/*     */   public boolean isChangeFlag() {
/* 693 */     return this.changeFlag;
/*     */   }
/*     */   public void setChangeFlag(boolean changeFlag) {
/* 696 */     this.changeFlag = changeFlag;
/*     */   }
/*     */   public String getAaa121() {
/* 699 */     return this.aaa121;
/*     */   }
/*     */   public void setAaa121(String aaa121) {
/* 702 */     this.aaa121 = aaa121;
/*     */   }
/*     */   public boolean isArchiveFlag() {
/* 705 */     return this.archiveFlag;
/*     */   }
/*     */   public void setArchiveFlag(boolean archiveFlag) {
/* 708 */     this.archiveFlag = archiveFlag;
/*     */   }
/*     */   public boolean isPropertyFlag() {
/* 711 */     return this.propertyFlag;
/*     */   }
/*     */   public void setPropertyFlag(boolean propertyFlag) {
/* 714 */     this.propertyFlag = propertyFlag;
/*     */   }
/*     */   public String getTitle() {
/* 717 */     return this.title;
/*     */   }
/*     */   public void setTitle(String title) {
/* 720 */     this.title = title;
/*     */   }
/*     */   public Date getAae217() {
/* 723 */     return this.aae217;
/*     */   }
/*     */   public void setAae217(Date aae217) {
/* 726 */     this.aae217 = aae217;
/*     */   }
/*     */   public Date getAae218() {
/* 729 */     return this.aae218;
/*     */   }
/*     */   public void setAae218(Date aae218) {
/* 732 */     this.aae218 = aae218;
/*     */   }
/*     */   public Date getAae036() {
/* 735 */     return this.aae036;
/*     */   }
/*     */   public void setAae036(Date aae036) {
/* 738 */     this.aae036 = aae036;
/*     */   }
/*     */   public String getFunctionid() {
/* 741 */     return this.functionid;
/*     */   }
/*     */   public void setFunctionid(String functionid) {
/* 744 */     this.functionid = functionid;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\ArchiveQueryDTO$ArchiveQueryInsurePara.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

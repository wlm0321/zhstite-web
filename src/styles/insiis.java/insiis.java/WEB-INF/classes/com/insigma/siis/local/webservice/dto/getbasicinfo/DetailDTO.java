/*    */ package WEB.com.insigma.siis.local.webservice.dto.getbasicinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.getbasicinfo.ProjectDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ 
/*    */ 
/*    */ @XmlRootElement(name = "DETAIL")
/*    */ public class DetailDTO
/*    */ {
/*    */   private String CHANNELNO;
/*    */   private String CHANNELNAME;
/*    */   private String REGICODE;
/*    */   private String REGINAME;
/*    */   private String ENTECODE;
/*    */   private String ENTENAME;
/*    */   private List<ProjectDTO> PROJECT;
/*    */   
/*    */   public DetailDTO() {
/* 22 */     List<ProjectDTO> PROJECT = new ArrayList<ProjectDTO>();
/* 23 */     this.PROJECT = PROJECT;
/*    */   }
/*    */   
/*    */   public List<ProjectDTO> getPROJECT() {
/* 27 */     return this.PROJECT;
/*    */   }
/*    */   
/*    */   public void setPROJECT(List<ProjectDTO> pROJECT) {
/* 31 */     this.PROJECT = pROJECT;
/*    */   }
/*    */   
/*    */   public String getCHANNELNO() {
/* 35 */     return this.CHANNELNO;
/*    */   }
/*    */   
/*    */   public void setCHANNELNO(String channelno) {
/* 39 */     this.CHANNELNO = channelno;
/*    */   }
/*    */   
/*    */   public String getCHANNELNAME() {
/* 43 */     return this.CHANNELNAME;
/*    */   }
/*    */   
/*    */   public void setCHANNELNAME(String channelname) {
/* 47 */     this.CHANNELNAME = channelname;
/*    */   }
/*    */   
/*    */   public String getREGICODE() {
/* 51 */     return this.REGICODE;
/*    */   }
/*    */   
/*    */   public void setREGICODE(String regicode) {
/* 55 */     this.REGICODE = regicode;
/*    */   }
/*    */   
/*    */   public String getREGINAME() {
/* 59 */     return this.REGINAME;
/*    */   }
/*    */   
/*    */   public void setREGINAME(String reginame) {
/* 63 */     this.REGINAME = reginame;
/*    */   }
/*    */   
/*    */   public String getENTECODE() {
/* 67 */     return this.ENTECODE;
/*    */   }
/*    */   
/*    */   public void setENTECODE(String entecode) {
/* 71 */     this.ENTECODE = entecode;
/*    */   }
/*    */   
/*    */   public String getENTENAME() {
/* 75 */     return this.ENTENAME;
/*    */   }
/*    */   
/*    */   public void setENTENAME(String entename) {
/* 79 */     this.ENTENAME = entename;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getbasicinfo\DetailDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

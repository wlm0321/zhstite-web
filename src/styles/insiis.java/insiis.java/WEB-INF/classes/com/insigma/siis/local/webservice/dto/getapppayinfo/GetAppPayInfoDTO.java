/*    */ package WEB.com.insigma.siis.local.webservice.dto.getapppayinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.alluse.ParamDTO;
/*    */ import com.insigma.siis.local.webservice.dto.getapppayinfo.RootRequestDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GetAppPayInfoDTO
/*    */ {
/*    */   private String NOTICENO;
/*    */   private String CHANNELNO;
/*    */   private String ORIGINALNOTICENO;
/*    */   private String YWCODE;
/*    */   
/*    */   public GetAppPayInfoDTO() {}
/*    */   
/*    */   public GetAppPayInfoDTO(RootRequestDTO send) {
/* 20 */     List<ParamDTO> params = send.getREQUEST().getPARAM();
/* 21 */     for (int i = 0; i < params.size(); i++) {
/* 22 */       if ("NOTICENO".equals(((ParamDTO)params.get(i)).getNAME())) {
/* 23 */         this.NOTICENO = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/* 24 */           (ParamDTO)params.get(i)).getVALUE();
/* 25 */       } else if ("CHANNELNO".equals(((ParamDTO)params.get(i)).getNAME())) {
/* 26 */         this.CHANNELNO = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/* 27 */           (ParamDTO)params.get(i)).getVALUE();
/* 28 */       } else if ("ORIGINALNOTICENO".equals(((ParamDTO)params.get(i)).getNAME())) {
/* 29 */         this.ORIGINALNOTICENO = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/* 30 */           (ParamDTO)params.get(i)).getVALUE();
/* 31 */       } else if ("YWCODE".equals(((ParamDTO)params.get(i)).getNAME())) {
/* 32 */         this.YWCODE = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/* 33 */           (ParamDTO)params.get(i)).getVALUE();
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public String getNOTICENO() {
/* 39 */     return this.NOTICENO;
/*    */   }
/*    */   
/*    */   public void setNOTICENO(String nOTICENO) {
/* 43 */     this.NOTICENO = nOTICENO;
/*    */   }
/*    */   
/*    */   public String getCHANNELNO() {
/* 47 */     return this.CHANNELNO;
/*    */   }
/*    */   
/*    */   public void setCHANNELNO(String cHANNELNO) {
/* 51 */     this.CHANNELNO = cHANNELNO;
/*    */   }
/*    */   
/*    */   public String getORIGINALNOTICENO() {
/* 55 */     return this.ORIGINALNOTICENO;
/*    */   }
/*    */   
/*    */   public void setORIGINALNOTICENO(String oRIGINALNOTICENO) {
/* 59 */     this.ORIGINALNOTICENO = oRIGINALNOTICENO;
/*    */   }
/*    */   
/*    */   public String getYWCODE() {
/* 63 */     return this.YWCODE;
/*    */   }
/*    */   
/*    */   public void setYWCODE(String yWCODE) {
/* 67 */     this.YWCODE = yWCODE;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getapppayinfo\GetAppPayInfoDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

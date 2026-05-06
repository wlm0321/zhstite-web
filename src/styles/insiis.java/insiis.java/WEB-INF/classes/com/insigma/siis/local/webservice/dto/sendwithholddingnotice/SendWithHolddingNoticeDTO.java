/*    */ package WEB.com.insigma.siis.local.webservice.dto.sendwithholddingnotice;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.alluse.ParamDTO;
/*    */ import com.insigma.siis.local.webservice.dto.sendwithholddingnotice.RootRequestDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SendWithHolddingNoticeDTO
/*    */ {
/*    */   private String REGICODE;
/*    */   private String CHANNELNO;
/*    */   private String EXTBATCHNO;
/*    */   private String TRADECODE;
/*    */   private String RESULTCODE;
/*    */   private String RESULTCONTENT;
/*    */   
/*    */   public SendWithHolddingNoticeDTO() {}
/*    */   
/*    */   public SendWithHolddingNoticeDTO(RootRequestDTO send) {
/* 22 */     List<ParamDTO> params = send.getREQUEST().getPARAM();
/* 23 */     for (int i = 0; i < params.size(); i++) {
/* 24 */       if ("REGICODE".equals(((ParamDTO)params.get(i)).getNAME())) {
/* 25 */         this.REGICODE = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/* 26 */           (ParamDTO)params.get(i)).getVALUE();
/* 27 */       } else if ("CHANNELNO".equals(((ParamDTO)params.get(i)).getNAME())) {
/* 28 */         this.CHANNELNO = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/* 29 */           (ParamDTO)params.get(i)).getVALUE();
/* 30 */       } else if ("EXTBATCHNO".equals(((ParamDTO)params.get(i)).getNAME())) {
/* 31 */         this.EXTBATCHNO = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/* 32 */           (ParamDTO)params.get(i)).getVALUE();
/* 33 */       } else if ("TRADECODE".equals(((ParamDTO)params.get(i)).getNAME())) {
/* 34 */         this.TRADECODE = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/* 35 */           (ParamDTO)params.get(i)).getVALUE();
/* 36 */       } else if ("RESULTCODE".equals(((ParamDTO)params.get(i)).getNAME())) {
/* 37 */         this.RESULTCODE = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/* 38 */           (ParamDTO)params.get(i)).getVALUE();
/* 39 */       } else if ("RESULTCONTENT".equals(((ParamDTO)params.get(i)).getNAME())) {
/* 40 */         this.RESULTCONTENT = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/* 41 */           (ParamDTO)params.get(i)).getVALUE();
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public String getREGICODE() {
/* 47 */     return this.REGICODE;
/*    */   }
/*    */   
/*    */   public void setREGICODE(String rEGICODE) {
/* 51 */     this.REGICODE = rEGICODE;
/*    */   }
/*    */   
/*    */   public String getCHANNELNO() {
/* 55 */     return this.CHANNELNO;
/*    */   }
/*    */   
/*    */   public void setCHANNELNO(String cHANNELNO) {
/* 59 */     this.CHANNELNO = cHANNELNO;
/*    */   }
/*    */   
/*    */   public String getEXTBATCHNO() {
/* 63 */     return this.EXTBATCHNO;
/*    */   }
/*    */   
/*    */   public void setEXTBATCHNO(String eXTBATCHNO) {
/* 67 */     this.EXTBATCHNO = eXTBATCHNO;
/*    */   }
/*    */   
/*    */   public String getTRADECODE() {
/* 71 */     return this.TRADECODE;
/*    */   }
/*    */   
/*    */   public void setTRADECODE(String tRADECODE) {
/* 75 */     this.TRADECODE = tRADECODE;
/*    */   }
/*    */   
/*    */   public String getRESULTCODE() {
/* 79 */     return this.RESULTCODE;
/*    */   }
/*    */   
/*    */   public void setRESULTCODE(String rESULTCODE) {
/* 83 */     this.RESULTCODE = rESULTCODE;
/*    */   }
/*    */   
/*    */   public String getRESULTCONTENT() {
/* 87 */     return this.RESULTCONTENT;
/*    */   }
/*    */   
/*    */   public void setRESULTCONTENT(String rESULTCONTENT) {
/* 91 */     this.RESULTCONTENT = rESULTCONTENT;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\sendwithholddingnotice\SendWithHolddingNoticeDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

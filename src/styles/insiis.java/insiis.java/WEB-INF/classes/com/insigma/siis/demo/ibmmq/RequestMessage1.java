/*    */ package WEB.com.insigma.siis.demo.ibmmq;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.demo.ibmmq.ApplyInfo;
/*    */ import com.insigma.siis.demo.ibmmq.DetailInfo;
/*    */ import com.insigma.siis.demo.ibmmq.InfoHead;
/*    */ import com.insigma.siis.demo.ibmmq.InsuranceInfo;
/*    */ 
/*    */ public class RequestMessage1 {
/*    */   private InfoHead infohead;
/*    */   private InsuranceInfo insuranceinfo;
/*    */   
/*    */   public InfoHead getInfohead() {
/* 14 */     return this.infohead;
/*    */   } private ApplyInfo applyinfo; private DetailInfo detailinfo;
/*    */   public void setInfohead(InfoHead infohead) {
/* 17 */     this.infohead = infohead;
/*    */   }
/*    */   
/*    */   public DetailInfo getDetailinfo() {
/* 21 */     return this.detailinfo;
/*    */   }
/*    */   public void setDetailinfo(DetailInfo detailinfo) {
/* 24 */     this.detailinfo = detailinfo;
/*    */   }
/*    */   public ApplyInfo getApplyinfo() {
/* 27 */     return this.applyinfo;
/*    */   }
/*    */   public void setApplyinfo(ApplyInfo applyinfo) {
/* 30 */     this.applyinfo = applyinfo;
/*    */   }
/*    */   public InsuranceInfo getInsuranceinfo() {
/* 33 */     return this.insuranceinfo;
/*    */   }
/*    */   public void setInsuranceinfo(InsuranceInfo insuranceinfo) {
/* 36 */     this.insuranceinfo = insuranceinfo;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String toXml1001() throws AppException {
/* 44 */     StringBuffer sbXml = new StringBuffer();
/* 45 */     sbXml.append("<?xml version=\"1.0\" encoding=\"GBK\"?>");
/* 46 */     sbXml.append("<package version=\"1.0\">");
/* 47 */     sbXml.append("<pub>");
/* 48 */     sbXml.append("<code>" + this.infohead.getCode() + "</code>");
/* 49 */     sbXml.append("<msgnumber>" + this.infohead.getMsgnumber() + "</msgnumber>");
/* 50 */     sbXml.append("<czjname>" + this.infohead.getCzjname() + "<czjname>");
/* 51 */     sbXml.append("<sender>" + this.infohead.getSender() + "</sender>");
/* 52 */     sbXml.append("<recevier>" + this.infohead.getRecevier() + "</recevier>");
/* 53 */     sbXml.append("<msgstatus>" + this.infohead.getMsgstatus() + "</msgstatus>");
/* 54 */     sbXml.append("</pub>");
/* 55 */     sbXml.append("<req ansback=\"no\">");
/* 56 */     sbXml.append("<main fieldsname=\"INSURANCECODE|INSURANCENAME|STATUS|RECDATE\">");
/* 57 */     sbXml.append("<value>" + this.insuranceinfo.getInsuranceCode() + "|" + this.insuranceinfo.getInsuranceName() + "|" + this.insuranceinfo.getStatus() + "|" + this.insuranceinfo.getRecDate() + "</value>");
/* 58 */     sbXml.append("</main>");
/* 59 */     sbXml.append("</package>");
/*    */     
/* 61 */     System.out.println(sbXml);
/* 62 */     return sbXml.toString();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\demo\ibmmq\RequestMessage1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

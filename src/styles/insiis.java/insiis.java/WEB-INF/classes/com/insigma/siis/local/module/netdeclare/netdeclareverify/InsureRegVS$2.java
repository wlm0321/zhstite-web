/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netdeclareverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonCollectionRelationEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuRegEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.module.netdeclare.netdeclareverify.InsureRegVS;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class null
/*     */   implements IEventAudit
/*     */ {
/*     */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 157 */     if (aaz309.equalsIgnoreCase("AC21")) {
/* 158 */       PersonInsuRegEventBS bs = new PersonInsuRegEventBS();
/*     */       try {
/* 160 */         bs.load(aaz308);
/* 161 */       } catch (Exception e) {
/* 162 */         throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊", e);
/*     */       } 
/*     */       try {
/* 165 */         bs.audit();
/* 166 */       } catch (Exception e) {
/* 167 */         throw new AppException("淇濆瓨浜嬩欢鍑洪敊", e);
/*     */       } 
/*     */     } 
/* 170 */     if (aaz309.equalsIgnoreCase("AC22")) {
/*     */       
/* 172 */       PersonCollectionRelationEventBS bs = new PersonCollectionRelationEventBS();
/*     */       try {
/* 174 */         bs.load(aaz308);
/* 175 */       } catch (Exception e) {
/* 176 */         throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊", e);
/*     */       } 
/*     */       try {
/* 179 */         bs.audit();
/* 180 */       } catch (Exception e) {
/* 181 */         throw new AppException("淇濆瓨浜嬩欢鍑洪敊", e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdeclareverify\InsureRegVS$2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

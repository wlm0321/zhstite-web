/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PropertyAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   implements CopyEventBeanInterfaceTwo<Ac31>
/*     */ {
/*     */   public Ac31 copy(String tableName, String tableComments, String propertieName, String colComments, Object value, Object newValue, Ac31 obj) throws AppException {
/* 263 */     if (!propertieName.equalsIgnoreCase("aac001") && 
/*     */       
/* 265 */       !propertieName.equalsIgnoreCase("aaz002")) {
/*     */       
/* 267 */       if (propertieName.equalsIgnoreCase("aac019")) {
/* 268 */         obj.setAae121("鐗规畩宸ョ");
/*     */       }
/* 270 */       if (propertieName.equalsIgnoreCase("eac076")) {
/* 271 */         obj.setAae121("鐗规畩浜哄憳绫诲埆");
/*     */       }
/* 273 */       if (propertieName.equalsIgnoreCase("eac065")) {
/* 274 */         obj.setAae121("鐗规畩宸ョ鏈堟暟");
/*     */       }
/* 276 */       if (propertieName.equalsIgnoreCase("aac013")) {
/* 277 */         obj.setAae121("鐢ㄥ伐鎬ц川");
/*     */       }
/* 279 */       if (propertieName.equalsIgnoreCase("aaa152")) {
/* 280 */         obj.setAae121("鍐涜浆绾у埆");
/*     */       }
/* 282 */       if (propertieName.equalsIgnoreCase("aac022")) {
/* 283 */         obj.setAae121("鍐涢緞");
/*     */       }
/* 285 */       if (propertieName.equalsIgnoreCase("aaa154")) {
/* 286 */         obj.setAae121("鑽ｈ獕绾у埆");
/*     */       }
/* 288 */       if (propertieName.equalsIgnoreCase("aaa054")) {
/* 289 */         obj.setAae121("鑽ｈ獕鏃堕棿");
/*     */       }
/* 291 */       if (propertieName.equalsIgnoreCase("eac075")) {
/* 292 */         obj.setAae121("鍏姟鍛樻爣璁?);
/*     */       }
/*     */       
/* 295 */       if (propertieName.equalsIgnoreCase("eac078")) {
/* 296 */         obj.setAae121("寤哄浗鍓嶈€佸伐浜?);
/*     */       }
/* 298 */       if (propertieName.equalsIgnoreCase("eac077")) {
/* 299 */         obj.setAae121("浜屼箼");
/*     */       }
/* 301 */       if (propertieName.equalsIgnoreCase("akc021")) {
/* 302 */         obj.setAae121("鍖讳繚浜哄憳绫诲埆");
/*     */       }
/* 304 */       if (propertieName.equalsIgnoreCase("aaa179")) {
/* 305 */         obj.setAae121("浠庝笟鐘舵€?);
/*     */       }
/* 307 */       if (propertieName.equalsIgnoreCase("eac113")) {
/* 308 */         obj.setAae121("浜彈璐㈡斂琛ヨ创鏍囧織");
/*     */       }
/* 310 */       if (propertieName.equalsIgnoreCase("eac115")) {
/* 311 */         obj.setAae121("浜彈閬楀槺鏍囧織");
/*     */       }
/* 313 */       obj.setAaz308(aaz308_final);
/* 314 */       String aaz205 = HBUtil.getSequence("SQ_AAZ205");
/* 315 */       obj.setAaz205(Long.valueOf(aaz205));
/* 316 */       obj.setAae122(propertieName.toUpperCase());
/* 317 */       obj.setAae123(value.toString());
/* 318 */       obj.setAae124(newValue.toString());
/*     */     } 
/* 320 */     return obj;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\PropertyAlterEventBS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.yewuyingxiang;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.module.medicalmgmt.businesshandling.BusinessHandlingDTO;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CooperMedBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Long save(BusinessHandlingDTO dto) throws AppException {
/*  72 */     throw new Error("Unresolved compilation problems: \n\tThe method getGrid1Data() is undefined for the type BusinessHandlingDTO\n\tThe method getGetsetflag() is undefined for the type BusinessHandlingDTO\n\tThe method getSaveflag() is undefined for the type BusinessHandlingDTO\n\tThe method setEke500(String) is undefined for the type Kc01\n\tThe method setEke502(Date) is undefined for the type Kc01\n\tThe method setEke500(String) is undefined for the type Kci2\n\tThe method getGetsetflag() is undefined for the type BusinessHandlingDTO\n\tThe method getSaveflag() is undefined for the type BusinessHandlingDTO\n\tThe method setEke500(String) is undefined for the type Kc01\n\tThe method setEke503(Date) is undefined for the type Kc01\n\tThe method setEke506(String) is undefined for the type Kc01\n\tThe method setEke500(String) is undefined for the type Kci2\n\tThe method getGetsetflag() is undefined for the type BusinessHandlingDTO\n\tThe method getSaveflag() is undefined for the type BusinessHandlingDTO\n\tThe method setEke500(String) is undefined for the type Kc01\n\tThe method setEke505(Date) is undefined for the type Kc01\n\tThe method setEke507(String) is undefined for the type Kc01\n\tThe method setEke500(String) is undefined for the type Kci2\n\tThe method getGetsetflag() is undefined for the type BusinessHandlingDTO\n\tThe method setEke500(String) is undefined for the type Kc01\n\tThe method setEke504(null) is undefined for the type Kc01\n\tThe method setEke500(String) is undefined for the type Kci2\n\tThe method getGetsetflag() is undefined for the type BusinessHandlingDTO\n\tThe method getSaveflag() is undefined for the type BusinessHandlingDTO\n\tThe method setEke500(String) is undefined for the type Kc01\n\tThe method setEke509(Date) is undefined for the type Kc01\n\tThe method setEke500(String) is undefined for the type Kci2\n\tThe method getGetsetflag() is undefined for the type BusinessHandlingDTO\n\tThe method setEke500(String) is undefined for the type Kc01\n\tThe method setEke509(Date) is undefined for the type Kc01\n\tThe method setEke500(String) is undefined for the type Kci2\n");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz217(Long ekc001) throws AppException {
/* 142 */     Long aaz217 = null;
/* 143 */     HBSession sess = HBUtil.getHBSession();
/* 144 */     CommonQueryBS query = new CommonQueryBS();
/* 145 */     query.setConnection(sess.connection());
/* 146 */     String sql = "select distinct a.aaz217 from kc25 a,kc29 b where a.aaz217 = b.aaz217 and a.aka077 = '0' and b.ekc001 =  " + 
/* 147 */       ekc001;
/* 148 */     query.setQuerySQL(sql);
/* 149 */     Vector<?> vector = query.query();
/* 150 */     if (vector.size() == 0)
/* 151 */       throw new AppException("鏈煡璇㈠埌鏄庣粏璁板綍锛?); 
/* 152 */     if (vector.size() == 1) {
/* 153 */       Iterator<?> it = vector.iterator();
/* 154 */       while (it.hasNext()) {
/* 155 */         HashMap tmp = (HashMap)it.next();
/* 156 */         aaz217 = Long.valueOf(Long.parseLong(tmp.get("aaz217").toString()));
/*     */       } 
/*     */     } 
/* 159 */     return aaz217;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\yewuyingxiang\CooperMedBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceItemParaDTO;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad23;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.LinkedList;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FinanceItemParaMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<FinanceItemParaDTO> getFinanceItemPara(String ead005) throws AppException {
/* 31 */     HBSession session = HBUtil.getHBSession();
/* 32 */     CommonQueryBS query = new CommonQueryBS();
/* 33 */     query.setConnection(session.connection());
/* 34 */     String sql = null;
/* 35 */     sql = "Select a.ead174, a.ead005, a.ead145, a.ead175,a.aaa121,SBP_PUBLIC.f_Get_Codeview('AAA121',a.aaa121) aaa121_s,a.aab019,SBP_PUBLIC.f_Get_Codeview('AAB019',a.aab019) aab019_s,a.aab020,SBP_PUBLIC.f_Get_Codeview('AAB020',a.aab020) aab020_s,a.aaa157,SBP_PUBLIC.f_Get_Codeview('AAA157',a.aaa157) aaa157_s From Ad23 a where a.ead005='" + 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 40 */       ead005 + "'";
/* 41 */     query.setQuerySQL(sql);
/* 42 */     Vector<?> vector = query.query();
/* 43 */     Iterator<?> iterator = vector.iterator();
/* 44 */     List<FinanceItemParaDTO> list = new LinkedList<FinanceItemParaDTO>();
/* 45 */     if (iterator.hasNext()) {
/* 46 */       while (iterator.hasNext()) {
/* 47 */         FinanceItemParaDTO dto = new FinanceItemParaDTO();
/* 48 */         HashMap tmp = (HashMap)iterator.next();
/* 49 */         if (tmp.get("ead174") != null)
/* 50 */           dto.setEad174(Long.valueOf(tmp.get("ead174").toString())); 
/* 51 */         if (tmp.get("ead005") != null)
/* 52 */           dto.setEad005(tmp.get("ead005").toString()); 
/* 53 */         if (tmp.get("ead145") != null)
/* 54 */           dto.setEad145(tmp.get("ead145").toString()); 
/* 55 */         if (tmp.get("ead175") != null)
/* 56 */           dto.setEad175(tmp.get("ead175").toString()); 
/* 57 */         if (tmp.get("aaa121") != null)
/* 58 */           dto.setAaa121(tmp.get("aaa121").toString()); 
/* 59 */         if (tmp.get("aaa121_s") != null)
/* 60 */           dto.setAaa121_s(tmp.get("aaa121_s").toString()); 
/* 61 */         if (tmp.get("aab019") != null)
/* 62 */           dto.setAab019(tmp.get("aab019").toString()); 
/* 63 */         if (tmp.get("aab019_s") != null)
/* 64 */           dto.setAab019_s(tmp.get("aab019_s").toString()); 
/* 65 */         if (tmp.get("aab020") != null)
/* 66 */           dto.setAab020(tmp.get("aab020").toString()); 
/* 67 */         if (tmp.get("aab020_s") != null)
/* 68 */           dto.setAab020_s(tmp.get("aab020_s").toString()); 
/* 69 */         if (tmp.get("aaa157") != null)
/* 70 */           dto.setAaa157(tmp.get("aaa157").toString()); 
/* 71 */         if (tmp.get("aaa157_s") != null)
/* 72 */           dto.setAaa157_s(tmp.get("aaa157_s").toString()); 
/* 73 */         list.add(dto);
/*    */       } 
/*    */     } else {
/*    */       
/* 77 */       throw new AppException("鏈壘鍒扮浉鍏宠储鍔￠儴闂ㄦ牳绠楄鍒欏弬鏁?);
/*    */     } 
/* 79 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FinanceItemParaDTO financeitemparaDTO) throws AppException {
/* 87 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 89 */     if (financeitemparaDTO.getEad174().longValue() == 0L) {
/* 90 */       Ad23 ad23in = new Ad23();
/* 91 */       BeanUtil.propertyCopy(financeitemparaDTO, ad23in);
/* 92 */       ad23in.setEad174(Long.valueOf(HBUtil.getSequence("SQ_EAD174")));
/* 93 */       sess.save(ad23in);
/*    */     }
/*    */     else {
/*    */       
/* 97 */       Ad23 ad23update = (Ad23)sess.load(Ad23.class, financeitemparaDTO.getEad174());
/* 98 */       BeanUtil.propertyCopy(financeitemparaDTO, ad23update);
/* 99 */       sess.update(ad23update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinanceItemParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceDeptParaDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad24;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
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
/*     */ public class FinanceDeptParaMaintainBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<FinanceDeptParaDTO> getFinanceDeptPara(String ead005) throws AppException {
/*  31 */     HBSession session = HBUtil.getHBSession();
/*  32 */     CommonQueryBS query = new CommonQueryBS();
/*  33 */     query.setConnection(session.connection());
/*  34 */     String sql = null;
/*  35 */     sql = "Select a.ead174, a.ead005, a.ead146, a.ead175,a.aaa121,SBP_PUBLIC.f_Get_Codeview('AAA121',a.aaa121) aaa121_s,a.aab019,SBP_PUBLIC.f_Get_Codeview('AAB019',a.aab019) aab019_s,a.aab020,SBP_PUBLIC.f_Get_Codeview('AAB020',a.aab020) aab020_s,a.eab009,SBP_PUBLIC.f_Get_Codeview('EAB009',a.eab009) eab009_s,a.aaa157,SBP_PUBLIC.f_Get_Codeview('AAA157',a.aaa157) aaa157_s From Ad24 a where a.ead005='" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  41 */       ead005 + "'";
/*  42 */     query.setQuerySQL(sql);
/*  43 */     Vector<?> vector = query.query();
/*  44 */     Iterator<?> iterator = vector.iterator();
/*  45 */     List<FinanceDeptParaDTO> list = new LinkedList<FinanceDeptParaDTO>();
/*  46 */     if (iterator.hasNext()) {
/*  47 */       while (iterator.hasNext()) {
/*  48 */         FinanceDeptParaDTO dto = new FinanceDeptParaDTO();
/*  49 */         HashMap tmp = (HashMap)iterator.next();
/*  50 */         if (tmp.get("ead174") != null)
/*  51 */           dto.setEad174(Long.valueOf(tmp.get("ead174").toString())); 
/*  52 */         if (tmp.get("ead005") != null)
/*  53 */           dto.setEad005(tmp.get("ead005").toString()); 
/*  54 */         if (tmp.get("ead146") != null)
/*  55 */           dto.setEad146(tmp.get("ead146").toString()); 
/*  56 */         if (tmp.get("ead175") != null)
/*  57 */           dto.setEad175(tmp.get("ead175").toString()); 
/*  58 */         if (tmp.get("aaa121") != null)
/*  59 */           dto.setAaa121(tmp.get("aaa121").toString()); 
/*  60 */         if (tmp.get("aaa121_s") != null)
/*  61 */           dto.setAaa121_s(tmp.get("aaa121_s").toString()); 
/*  62 */         if (tmp.get("aab019") != null)
/*  63 */           dto.setAab019(tmp.get("aab019").toString()); 
/*  64 */         if (tmp.get("aab019_s") != null)
/*  65 */           dto.setAab019_s(tmp.get("aab019_s").toString()); 
/*  66 */         if (tmp.get("aab020") != null)
/*  67 */           dto.setAab020(tmp.get("aab020").toString()); 
/*  68 */         if (tmp.get("aab020_s") != null)
/*  69 */           dto.setAab020_s(tmp.get("aab020_s").toString()); 
/*  70 */         if (tmp.get("eab009") != null)
/*  71 */           dto.setEab009(tmp.get("eab009").toString()); 
/*  72 */         if (tmp.get("eab009_s") != null)
/*  73 */           dto.setEab009_s(tmp.get("eab009_s").toString()); 
/*  74 */         if (tmp.get("aaa157") != null)
/*  75 */           dto.setAaa157(tmp.get("aaa157").toString()); 
/*  76 */         if (tmp.get("aaa157_s") != null)
/*  77 */           dto.setAaa157_s(tmp.get("aaa157_s").toString()); 
/*  78 */         list.add(dto);
/*     */       } 
/*     */     } else {
/*     */       
/*  82 */       throw new AppException("鏈壘鍒扮浉鍏宠储鍔￠儴闂ㄦ牳绠楄鍒欏弬鏁?);
/*     */     } 
/*  84 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(FinanceDeptParaDTO financedeptparaDTO) throws AppException {
/*  92 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  94 */     if (financedeptparaDTO.getEad174().longValue() == 0L) {
/*  95 */       Ad24 ad24in = new Ad24();
/*  96 */       BeanUtil.propertyCopy(financedeptparaDTO, ad24in);
/*  97 */       ad24in.setEad174(Long.valueOf(HBUtil.getSequence("SQ_EAD174")));
/*  98 */       sess.save(ad24in);
/*     */     }
/*     */     else {
/*     */       
/* 102 */       Ad24 ad24update = (Ad24)sess.load(Ad24.class, financedeptparaDTO.getEad174());
/* 103 */       BeanUtil.propertyCopy(financedeptparaDTO, ad24update);
/* 104 */       sess.update(ad24update);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinanceDeptParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

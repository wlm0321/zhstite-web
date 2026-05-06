/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.FundCollectionParaMaintainDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Ad30;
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
/*    */ public class FundCollectionParaMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<FundCollectionParaMaintainDTO> query() throws AppException {
/* 30 */     HBSession session = HBUtil.getHBSession();
/* 31 */     CommonQueryBS query = new CommonQueryBS();
/* 32 */     query.setConnection(session.connection());
/* 33 */     String sql = null;
/* 34 */     sql = "Select a.eaa020,a.aaa121,SBP_PUBLIC.f_Get_Codeview('AAA121',a.aaa121) aaa121_s  From Ad30 a";
/*    */     
/* 36 */     query.setQuerySQL(sql);
/* 37 */     Vector<?> vector = query.query();
/* 38 */     Iterator<?> iterator = vector.iterator();
/* 39 */     List<FundCollectionParaMaintainDTO> list = new LinkedList<FundCollectionParaMaintainDTO>();
/* 40 */     if (iterator.hasNext()) {
/* 41 */       while (iterator.hasNext()) {
/* 42 */         FundCollectionParaMaintainDTO dto = new FundCollectionParaMaintainDTO();
/* 43 */         HashMap tmp = (HashMap)iterator.next();
/* 44 */         if (tmp.get("aaa121") != null)
/* 45 */           dto.setAaa121(tmp.get("aaa121").toString()); 
/* 46 */         if (tmp.get("aaa121_s") != null)
/* 47 */           dto.setAaa121_s(tmp.get("aaa121_s").toString()); 
/* 48 */         if (tmp.get("eaa020") != null)
/* 49 */           dto.setEaa020(tmp.get("eaa020").toString()); 
/* 50 */         list.add(dto);
/*    */       } 
/*    */     }
/* 53 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FundCollectionParaMaintainDTO dto) throws AppException {
/* 62 */     HBSession session = HBUtil.getHBSession();
/* 63 */     Ad30 ad30 = (Ad30)session.get(Ad30.class, dto.getAaa121());
/* 64 */     if (ad30 == null) {
/* 65 */       ad30 = new Ad30();
/* 66 */       ad30.setAaa121(dto.getAaa121());
/* 67 */       ad30.setEaa020(dto.getEaa020());
/* 68 */       session.save(ad30);
/*    */     } else {
/* 70 */       ad30.setEaa020(dto.getEaa020());
/* 71 */       session.update(ad30);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\FundCollectionParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

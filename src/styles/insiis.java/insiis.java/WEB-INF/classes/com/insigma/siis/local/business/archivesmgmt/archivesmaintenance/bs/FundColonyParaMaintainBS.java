/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FundColonyParaMaintainDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ea06;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*    */ public class FundColonyParaMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<FundColonyParaMaintainDTO> query() throws AppException {
/* 29 */     HBSession session = HBUtil.getHBSession();
/* 30 */     CommonQueryBS query = new CommonQueryBS();
/* 31 */     query.setConnection(session.connection());
/* 32 */     String sql = null;
/* 33 */     sql = "Select a.eaz093,a.eaz094,a.aac050,a.aae140,SBP_PUBLIC.f_Get_Codeview('AAE140',a.aae140) aae140_s ,a.aab019,SBP_PUBLIC.f_Get_Codeview('AAB019',a.aab019) aab019_s ,a.aaa179,SBP_PUBLIC.f_Get_Codeview('AAA179',a.aaa179) aaa179_s , a.aaa151,a.eac103,a.aaz289,a.eac104,a.aac031,a.eac105,a.eac070,a.eac106,a.aac008 From Ea06 a";
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 38 */     query.setQuerySQL(sql);
/* 39 */     Vector<?> vector = query.query();
/* 40 */     Iterator<?> iterator = vector.iterator();
/* 41 */     List<FundColonyParaMaintainDTO> list = new LinkedList<FundColonyParaMaintainDTO>();
/* 42 */     if (iterator.hasNext()) {
/* 43 */       while (iterator.hasNext()) {
/* 44 */         FundColonyParaMaintainDTO dto = new FundColonyParaMaintainDTO();
/* 45 */         HashMap tmp = (HashMap)iterator.next();
/* 46 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 47 */         list.add(dto);
/*    */       } 
/*    */     }
/* 50 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FundColonyParaMaintainDTO dto) throws AppException {
/* 59 */     if (dto.getEaz093().longValue() == 0L) {
/*    */       
/* 61 */       Ea06 ea06 = new Ea06();
/* 62 */       CopyIgnoreProperty.copy(dto, ea06);
/* 63 */       ea06.setEaz093(Long.valueOf(HBUtil.getSequence("SQ_EAZ093")));
/* 64 */       HBUtil.getHBSession().save(ea06);
/*    */     } else {
/*    */       
/* 67 */       Ea06 ea06update = (Ea06)HBUtil.getHBSession().load(Ea06.class, dto.getEaz093());
/* 68 */       CopyIgnoreProperty.copy(dto, ea06update);
/* 69 */       HBUtil.getHBSession().update(ea06update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\FundColonyParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

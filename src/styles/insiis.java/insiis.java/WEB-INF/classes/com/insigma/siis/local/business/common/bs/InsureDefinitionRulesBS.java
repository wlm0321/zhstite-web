/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*    */ import com.insigma.siis.local.business.common.bs.InsureRulesDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Ea33;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InsureDefinitionRulesBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<InsureRulesDTO> getRules(String eab014, String aab019, String aae140) throws AppException {
/* 23 */     String sql = "Select eaz130,eaz131,aaa027,eab014,aab019,aae140,aab033,aaz289,ezd001,eaa018,eac086,eaz138,SBP_PUBLIC.f_Get_Codeview('AAZ289',eaz138) eaz138_s,aae100  From Ea33 where eab014='" + 
/*    */       
/* 25 */       eab014 + "' and aab019='" + aab019 + "'";
/* 26 */     if (aae140 != null && !"".equalsIgnoreCase(aae140))
/* 27 */       sql = String.valueOf(sql) + " and aae140='" + aae140 + "'"; 
/* 28 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 29 */     List<InsureRulesDTO> list = null;
/* 30 */     if (hpLst.size() > 0) {
/*    */       
/* 32 */       list = new ArrayList<InsureRulesDTO>();
/* 33 */       for (int i = 0; i < hpLst.size(); i++) {
/*    */         
/* 35 */         InsureRulesDTO dto = new InsureRulesDTO();
/* 36 */         CopyEventBeanExtends.copyHashMap(hpLst.get(i), dto);
/* 37 */         list.add(dto);
/*    */       } 
/*    */     } 
/* 40 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveorupdate(InsureRulesDTO dto) throws AppException {
/* 50 */     HBSession sess = HBUtil.getHBSession();
/* 51 */     Ea33 ea33 = new Ea33();
/* 52 */     if (dto.getEaz130().longValue() <= 0L)
/* 53 */       dto.setEaz130(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ130")))); 
/* 54 */     CopyEventBeanExtends.copy(dto, ea33);
/* 55 */     sess.saveOrUpdate(ea33);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\InsureDefinitionRulesBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

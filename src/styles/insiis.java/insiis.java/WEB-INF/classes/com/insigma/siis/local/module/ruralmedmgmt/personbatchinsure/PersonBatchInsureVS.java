/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.personbatchinsure;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.PersonBatchInsureEventBS;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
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
/*    */ 
/*    */ 
/*    */ public class PersonBatchInsureVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData query(Long aae001, String eab009, String eaz076, int start, int limit) throws AppException {
/* 27 */     String sql = "select a.eaz089, a.aac003, a.aae135, a.aac004, a.eaz088, a.aaa156, a.eaz077, a.eac048, a.eac094, a.eac095, a.eac096  from ac06 a where a.aae001=" + 
/* 28 */       aae001 + " and a.eac097='0' and a.eac098='0' and a.eac093='0' " + 
/* 29 */       "and (a.eac048<>'0' or a.eac094<>'0' or a.eac095<>'0' or a.eac096<>'0') " + "and a.eac100='0'";
/* 30 */     if (eaz076 == null || eaz076.equals("")) {
/* 31 */       sql = String.valueOf(sql) + " and a.eaz076 in (select b.aaa102 from aa10 b where b.aaa100='EAZ076' and b.aaa105 = '" + eab009 + "')";
/*    */     } else {
/*    */       
/* 34 */       sql = String.valueOf(sql) + " and a.eaz076 = '" + eaz076 + "'";
/*    */     } 
/* 36 */     sql = String.valueOf(sql) + " order by a.eaz077, a.eaz088";
/* 37 */     SearchDTO searchDTO = new SearchDTO();
/* 38 */     searchDTO.setSearchText(sql);
/* 39 */     searchDTO.setStart(start);
/* 40 */     searchDTO.setLimit(limit);
/* 41 */     PageQueryData data = (new PersonBatchInsureEventBS()).query(searchDTO);
/* 42 */     return data;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(RuralMedInsureDTO ruralDTO) throws AppException {
/* 51 */     Long businessID = BusinessLogBS.initializeBusLog("A20072", "1");
/* 52 */     ruralDTO.setBusinessID(businessID);
/* 53 */     PersonBatchInsureEventBS bs = new PersonBatchInsureEventBS();
/* 54 */     bs.setRuralDTO(ruralDTO);
/* 55 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\personbatchinsure\PersonBatchInsureVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

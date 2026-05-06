/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.medpersoninsurequery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.PersonBatchInsureEventBS;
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
/*    */ public class MedPersonInsureQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData query(Long aae001, String eaz076, int start, int limit) throws AppException {
/* 25 */     String sql = "select a.eaz089, a.aac003, a.aae135, a.aac004, a.eaz088, a.aaa156, a.eaz077, a.eac093, a.eac094, a.eac048, a.eac095, a.eac096, a.eac097, a.eac098, a.eaz090, a.aaz289 from ac07 a where a.aae001=" + 
/* 26 */       aae001 + " and a.eaz076='" + eaz076 + "'" + 
/* 27 */       " and a.eac093<>'0' and a.eaz090<>'0' order by a.eaz077, a.eaz088";
/* 28 */     SearchDTO searchDTO = new SearchDTO();
/* 29 */     searchDTO.setSearchText(sql);
/* 30 */     searchDTO.setStart(start);
/* 31 */     searchDTO.setLimit(limit);
/* 32 */     PageQueryData data = (new PersonBatchInsureEventBS()).query(searchDTO);
/* 33 */     return data;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\medpersoninsurequery\MedPersonInsureQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

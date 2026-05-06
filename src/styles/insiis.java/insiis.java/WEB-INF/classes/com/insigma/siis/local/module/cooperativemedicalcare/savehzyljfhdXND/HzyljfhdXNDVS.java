/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.savehzyljfhdXND;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLSingleFundCalcBS;
/*    */ import com.insigma.siis.local.business.savehzyljfhd.bs.HzyljfhdXNDBS;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.savehzyljfhdXND.HzyljfhdXNDDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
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
/*    */ 
/*    */ public class HzyljfhdXNDVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData searchPersonInfo(Long aac001, int start, int limit) throws AppException {
/* 31 */     Long aae002 = Long.valueOf(202101L);
/*    */     
/* 33 */     Long aae002_1 = (new SysCal()).getOpym();
/* 34 */     if (aae002_1.longValue() >= 202101L) {
/* 35 */       throw new AppException("璇ヤ笟鍔′笉鍦ㄥ綋鍓嶄笟鍔℃湡鍔炵悊");
/*    */     }
/*    */     
/* 38 */     Boolean flag = Boolean.valueOf(true);
/* 39 */     StringBuffer sb = new StringBuffer();
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 44 */     sb.append(" SELECT a.aac001,a.eac001,a.aae135,a.aac003,a.aac004,a.aac006,b.aac033,c.aaz289, ");
/* 45 */     sb.append(" (select eaa007 from aa05 where aae140=25 and aae100=1 and " + aae002 + " between aae041 and aae042 and aaz289=c.aaz289) bzje ");
/* 46 */     sb.append("  FROM ac01 a,ac02 b,ac20 c  WHERE  a.aac001=b.aac001 and b.aaz159=c.aaz159 and c.aae140='25' and c.aac031='1' ");
/* 47 */     sb.append(" and not exists (select 1 from Ac43 e where e.aac001 = c.aac001 and e.aae140 = '25' and e.aae017 = '0' and e.eac002 = '0' and substr(e.aae003, 0, 4) = substr(" + aae002 + ", 0, 4) and e.aae058 >= 0) ");
/* 48 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 49 */       sb.append(" and c.aac001=" + aac001);
/* 50 */       flag = Boolean.valueOf(false);
/*    */     } 
/* 52 */     if (flag.booleanValue()) {
/* 53 */       throw new AppException("鏈€夋嫨鏌ヨ鏉′欢锛屼笉鍏佽杩涜鏃犳潯浠舵煡璇紒");
/*    */     }
/* 55 */     SearchDTO searchDTO = new SearchDTO();
/* 56 */     searchDTO.setSearchText(sb.toString());
/* 57 */     searchDTO.setStart(start);
/* 58 */     searchDTO.setLimit(limit);
/* 59 */     PageQueryData data = (new HZYLSingleFundCalcBS()).searchPersonInfo(searchDTO);
/* 60 */     return data;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(HzyljfhdXNDDTO dto) throws AppException {
/* 68 */     Long aaz002 = BusinessLogBS.initializeBusLog("N20064", "1");
/* 69 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC45");
/*    */     
/* 71 */     HzyljfhdXNDBS bs = new HzyljfhdXNDBS();
/* 72 */     bs.save(aaz308, dto.getAac001(), dto.getBzje(), dto.getAaz289());
/* 73 */     AuditManager.addAudit(aaz002);
/* 74 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 81 */     (new HzyljfhdXNDBS()).audit(aaz002);
/* 82 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\savehzyljfhdXND\HzyljfhdXNDVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

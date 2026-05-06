/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.specialaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.SpecialAccountBS;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.specialaccount.SpecialAccountDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SpecialAccountVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData searchPersonInfo(Long aac001, int start, int limit) throws AppException {
/* 22 */     Boolean flag = Boolean.valueOf(true);
/* 23 */     StringBuffer sb = new StringBuffer();
/* 24 */     sb.append("select ac01.aac001,ac01.eac001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac006,ac02.aac033,ac20.aaz001,ab01.aab001,ae10.aab004,ac01.eac068,ac20.aac013,ac20.aaz157,ac20.aic020,ac20.aaz289,ac02.aaz159 from Ac01 ac01,Ac02 ac02,Ac20 ac20,Ab01 ab01,Ae10 ae10 where ac02.aaz159=ac20.aaz159 and ac20.aae140='25'");
/*    */     
/* 26 */     sb.append(" and ac02.aac001=ac01.aac001  and ac20.aac031='1' and ac20.aaz289=2504 and ac20.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001");
/* 27 */     sb.append(" and exists (select 1 from Ac43 ac43 where ac43.aac001=ac20.aac001 and ac43.aae140='25' and ac43.aae017='0' and ac43.eac002='0' and substr(ac43.aae003,0,4)>=to_char(sysdate,'yyyy') and aae078='0' )   and Exists (select 1 from ac45 h  where h.aac001=ac01.aac001 and h.aae140='25' And Substr(h.eaz036,0,4)=to_char(to_number(to_char(sysdate,'yyyy'))+0) ) ");
/*    */     
/* 29 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 30 */       sb.append(" and ac20.aac001=" + aac001);
/* 31 */       flag = Boolean.valueOf(false);
/*    */     } 
/* 33 */     if (flag.booleanValue()) {
/* 34 */       throw new AppException("鏈€夋嫨鏌ヨ鏉′欢锛屼笉鍏佽杩涜鏃犳潯浠舵煡璇紒");
/*    */     }
/*    */     
/* 37 */     SearchDTO searchDTO = new SearchDTO();
/* 38 */     searchDTO.setSearchText(sb.toString());
/* 39 */     searchDTO.setStart(start);
/* 40 */     searchDTO.setLimit(limit);
/* 41 */     PageQueryData data = (new SpecialAccountBS()).searchPersonInfo(searchDTO);
/* 42 */     return data;
/*    */   }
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
/*    */ 
/*    */ 
/*    */   
/*    */   public String checkPersonNowTreatment(Long aac001) throws AppException {
/* 62 */     SpecialAccountBS bs = new SpecialAccountBS();
/* 63 */     return bs.checkPersonNowTreatment(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(SpecialAccountDTO dto) throws AppException {
/* 70 */     SpecialAccountBS bs = new SpecialAccountBS();
/* 71 */     Long aaz002 = BusinessLogBS.initializeBusLog("N20017", "1");
/* 72 */     bs.setAaz002(aaz002);
/* 73 */     bs.save(dto.getAac001());
/* 74 */     AuditManager.addAudit(aaz002);
/* 75 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 84 */     (new SpecialAccountBS()).audit(aaz002);
/*    */     
/* 86 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\specialaccount\SpecialAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

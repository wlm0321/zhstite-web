/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.hzylsinglefundcalcspecial;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLSingleFundCalcSpecialBS;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.hzylsinglefundcalcspecial.HZYLSingleFundCalcSpecialDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class HZYLSingleFundCalcSpecialVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData searchPersonInfo(Long aac001, String nd, int start, int limit) throws AppException {
/* 22 */     Boolean flag = Boolean.valueOf(true);
/* 23 */     StringBuffer sb = new StringBuffer();
/* 24 */     sb.append("select ac01.aac001,ac01.eac001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac006,ac02.aac033,ac20.aaz001,ab01.aab001,ae10.aab004,ac01.eac068,ac20.aac013,ac20.aaz157,ac20.aic020,ac20.aaz289,ac02.aaz159 from Ac01 ac01,Ac02 ac02,Ac20 ac20,Ab01 ab01,Ae10 ae10 where ac02.aaz159=ac20.aaz159 and ac20.aae140='25'");
/*    */     
/* 26 */     sb.append(" and ac02.aac001=ac01.aac001  and ac20.aac031='1' and ac20.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001");
/* 27 */     sb.append(" and not exists (select 1 from Ac43 ac43 where ac43.aac001=ac20.aac001 and ac43.aae140='25' and ac43.aae017='0' and ac43.eac002='0' and substr(ac43.aae003,0,4)='" + nd.trim() + "' and ac43.aae078='1')  ");
/* 28 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 29 */       sb.append(" and ac20.aac001=" + aac001);
/* 30 */       flag = Boolean.valueOf(false);
/*    */     } 
/* 32 */     if (flag.booleanValue()) {
/* 33 */       throw new AppException("鏈€夋嫨鏌ヨ鏉′欢锛屼笉鍏佽杩涜鏃犳潯浠舵煡璇紒");
/*    */     }
/* 35 */     SearchDTO searchDTO = new SearchDTO();
/* 36 */     searchDTO.setSearchText(sb.toString());
/* 37 */     searchDTO.setStart(start);
/* 38 */     searchDTO.setLimit(limit);
/* 39 */     PageQueryData data = (new HZYLSingleFundCalcSpecialBS()).searchPersonInfo(searchDTO);
/* 40 */     return data;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String checkPersonCollect(Long aac001, String nd) throws AppException {
/* 49 */     HZYLSingleFundCalcSpecialBS bs = new HZYLSingleFundCalcSpecialBS();
/* 50 */     return bs.checkPersonNowCollect(aac001, nd);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String checkBank(Long aac001) throws AppException {
/* 60 */     HZYLSingleFundCalcSpecialBS bs = new HZYLSingleFundCalcSpecialBS();
/* 61 */     return bs.checkBank(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(HZYLSingleFundCalcSpecialDTO dto) throws AppException {
/* 68 */     HZYLSingleFundCalcSpecialBS bs = new HZYLSingleFundCalcSpecialBS();
/* 69 */     Long aaz002 = BusinessLogBS.initializeBusLog("N20004", "1");
/* 70 */     bs.setAaz002(aaz002);
/* 71 */     bs.save(dto.getAac001(), dto.getNd(), dto.getJflx());
/* 72 */     AuditManager.addAudit(aaz002);
/*    */ 
/*    */     
/* 75 */     if (dto.getNd().equals("2014")) {
/* 76 */       PrintManager.addBillPrint("JX11071908", "", "sno " + aaz002 + " aac001 " + dto.getAac001() + " jfnd 2014", true, 1);
/* 77 */     } else if (dto.getNd().equals("2015")) {
/* 78 */       PrintManager.addBillPrint("JX11071908", "", "sno " + aaz002 + " aac001 " + dto.getAac001() + " jfnd 2015", true, 1);
/* 79 */     } else if (dto.getNd().equals("2016")) {
/* 80 */       PrintManager.addBillPrint("JX11071908", "", "sno " + aaz002 + " aac001 " + dto.getAac001() + " jfnd 2016", true, 1);
/*    */     } 
/* 82 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 89 */     (new HZYLSingleFundCalcSpecialBS()).audit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\hzylsinglefundcalcspecial\HZYLSingleFundCalcSpecialVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

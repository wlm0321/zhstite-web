/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.jubaosinglefundcalc;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.JuBaoDeferredcontrApplyBS;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.JubaoBatchFundCalcBS;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.JubaoSingleFundCalcBS;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.jubaosinglefundcalc.JubaoSingleFundCalcDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JubaoSingleFundCalcVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData searchPersonInfo(Long aac001, int start, int limit) throws AppException {
/* 28 */     Boolean flag = Boolean.valueOf(true);
/* 29 */     StringBuffer sb = new StringBuffer();
/* 30 */     sb.append("select ac01.aac001,ac01.eac001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac006,ac02.aac033,ac20.aaz001,ab01.aab001,ae10.aab004,ac01.eac068,ac20.aac013,ac20.aaz157,ac20.aic020,ac20.aaz289,ac02.aaz159 from Ac01 ac01,Ac02 ac02,Ac20 ac20,Ab01 ab01,Ae10 ae10 where ac02.aaz159=ac20.aaz159 and ac20.aae140='12'");
/*    */ 
/*    */     
/* 33 */     sb.append(" and ac02.aac001=ac01.aac001 and ac02.eac070='0' and ac20.aac031='1' and ac20.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001");
/* 34 */     sb.append(" and not exists (select 1 from Ac43 ac43 where ac43.aac001=ac20.aac001 and ac43.aae140='12' and ac43.aae017='0' and ac43.eac002='0' and substr(ac43.aae003,0,4)>=to_char(sysdate,'yyyy') ) ");
/* 35 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 36 */       sb.append(" and ac20.aac001=" + aac001);
/* 37 */       flag = Boolean.valueOf(false);
/*    */     } 
/* 39 */     if (flag.booleanValue()) {
/* 40 */       throw new AppException("鏈€夋嫨鏌ヨ鏉′欢锛屼笉鍏佽杩涜鏃犳潯浠舵煡璇紒");
/*    */     }
/*    */     
/* 43 */     SearchDTO searchDTO = new SearchDTO();
/* 44 */     searchDTO.setSearchText(sb.toString());
/* 45 */     searchDTO.setStart(start);
/* 46 */     searchDTO.setLimit(limit);
/* 47 */     PageQueryData data = (new JubaoBatchFundCalcBS()).searchPersonInfo(searchDTO);
/* 48 */     return data;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String checkPersonCollect(Long aac001) throws AppException {
/* 57 */     JuBaoDeferredcontrApplyBS bs = new JuBaoDeferredcontrApplyBS();
/* 58 */     return bs.checkPersonNowCollect(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getdangci(Long aac001) {
/* 66 */     HBSession sess = HBUtil.getHBSession();
/* 67 */     List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + aac001).list();
/* 68 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aae140='12' and aac031='1' and aac001=" + aac001).list();
/* 69 */     return String.valueOf(((Ac01)li_ac01.get(0)).getEac068()) + "," + ((Ac20)li_ac20.get(0)).getAaz289();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(JubaoSingleFundCalcDTO dto) throws AppException {
/* 75 */     JubaoSingleFundCalcBS bs = new JubaoSingleFundCalcBS();
/* 76 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20091", "1");
/* 77 */     bs.save(dto.getAac001(), aaz002);
/* 78 */     AuditManager.addAudit(aaz002);
/* 79 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 86 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\jubaosinglefundcalc\JubaoSingleFundCalcVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

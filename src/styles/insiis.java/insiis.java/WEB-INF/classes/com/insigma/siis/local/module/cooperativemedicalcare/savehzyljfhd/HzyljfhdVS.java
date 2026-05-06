/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.savehzyljfhd;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLSingleFundCalcBS;
/*     */ import com.insigma.siis.local.business.savehzyljfhd.bs.HzyljfhdBS;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.savehzyljfhd.HzyljfhdDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HzyljfhdVS
/*     */   extends VSSupport
/*     */ {
/*     */   public PageQueryData searchPersonInfo(Long aac001, Long nd, int start, int limit) throws AppException {
/*  29 */     Long aae002 = (new SysCal()).getOpym();
/*  30 */     if (nd.longValue() == 2020L) {
/*  31 */       aae002 = Long.valueOf(202012L);
/*  32 */     } else if (nd.longValue() == 2022L) {
/*  33 */       aae002 = Long.valueOf(202212L);
/*     */     } else {
/*     */       
/*  36 */       aae002 = (new SysCal()).getOpym();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  41 */     Connection conn = HBUtil.getHBSession().connection();
/*  42 */     CallableStatement proc = null;
/*  43 */     String msg = "";
/*     */     try {
/*  45 */       proc = conn.prepareCall("{ call SBP_CHANGQIHULIXIAN.P_changqihulixian(?,?,?,?,?) }");
/*  46 */       proc.setLong(1, aac001.longValue());
/*  47 */       proc.setLong(2, aae002.longValue());
/*  48 */       proc.setString(3, "25");
/*  49 */       proc.registerOutParameter(4, 12);
/*  50 */       proc.registerOutParameter(5, 12);
/*  51 */       proc.execute();
/*  52 */       Integer ret = Integer.valueOf(proc.getInt(4));
/*  53 */       msg = proc.getString(5);
/*  54 */       if (ret.intValue() < 0) {
/*  55 */         throw new AppException("鏌ヨ闀挎姢闄╁け璐ワ紒" + msg);
/*     */       }
/*  57 */       if (proc != null) {
/*  58 */         proc.close();
/*     */       }
/*  60 */     } catch (Exception e) {
/*  61 */       throw new AppException(msg, e);
/*     */     } 
/*     */ 
/*     */     
/*  65 */     Boolean flag = Boolean.valueOf(true);
/*  66 */     StringBuffer sb = new StringBuffer();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  71 */     sb.append(" select aac001,eac001,aae135,aac003,aac004,aac006,aac033,aaz001,aab001,aab004,eac068,aac013,aaz157,aic020,aaz289,aaz159,decode(sign(bzje),-1,0,bzje) bzje,chje from (");
/*  72 */     sb.append(" select ac01.aac001,ac01.eac001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac006,ac02.aac033,ac20.aaz001,ab01.aab001,ae10.aab004,ac01.eac068,ac20.aac013,ac20.aaz157,ac20.aic020,ac20.aaz289,ac02.aaz159,");
/*  73 */     sb.append(" nvl((select eaa007 from aa05 where aae140=25 and aae100=1 and " + aae002 + " between aae041 and aae042 and aaz289=ac20.aaz289),0)-");
/*  74 */     sb.append(" nvl((select aae022 from ac43 where aac001=ac20.aac001 and substr(aae003, 0, 4) = substr(" + aae002 + ", 0, 4) and aae140 = '27' and aae017 = '0' and eac002 = '0'),0) bzje,");
/*  75 */     sb.append(" nvl((select aae022 from ac43 where aac001=ac20.aac001 and substr(aae003, 0, 4) = substr(" + aae002 + ", 0, 4) and aae140 = '27' and aae017 = '0' and eac002 = '0' and aae078=0 and aaz289 in (2702,2703)),0) chje");
/*  76 */     sb.append(" from Ac01 ac01, Ac02 ac02, Ac20 ac20, Ab01 ab01, Ae10 ae10");
/*  77 */     sb.append(" where ac02.aaz159 = ac20.aaz159 and ac20.aae140 = '25' and ac02.aac001 = ac01.aac001 and ac20.aac031 = '1' and ac20.aaz001 = ab01.aaz001 and ab01.aaz001 = ae10.aaz001 and ac20.aaz289 in ('2501','2503')");
/*  78 */     sb.append(" and not exists (select 1 from Ac43 ac43 where ac43.aac001 = ac20.aac001 and ac43.aae140 = '25' and ac43.aae017 = '0' and ac43.eac002 = '0' and substr(ac43.aae003, 0, 4) = substr(" + aae002 + ", 0, 4) and ac43.aae058 >= 0)");
/*     */ 
/*     */     
/*  81 */     if (aac001 != null && aac001.longValue() != 0L) {
/*  82 */       sb.append(" and ac20.aac001=" + aac001);
/*  83 */       flag = Boolean.valueOf(false);
/*     */     } 
/*  85 */     if (flag.booleanValue()) {
/*  86 */       throw new AppException("鏈€夋嫨鏌ヨ鏉′欢锛屼笉鍏佽杩涜鏃犳潯浠舵煡璇紒");
/*     */     }
/*  88 */     sb.append(" ) ");
/*  89 */     SearchDTO searchDTO = new SearchDTO();
/*  90 */     searchDTO.setSearchText(sb.toString());
/*  91 */     searchDTO.setStart(start);
/*  92 */     searchDTO.setLimit(limit);
/*  93 */     PageQueryData data = (new HZYLSingleFundCalcBS()).searchPersonInfo(searchDTO);
/*  94 */     return data;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(HzyljfhdDTO dto) throws AppException {
/* 102 */     Long aaz002 = BusinessLogBS.initializeBusLog("N20004", "1");
/* 103 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC45");
/*     */     
/* 105 */     HzyljfhdBS bs = new HzyljfhdBS();
/* 106 */     bs.save(aaz308, dto.getAac001(), dto.getBzje(), dto.getChje(), dto.getAaz289(), dto.getNd());
/* 107 */     AuditManager.addAudit(aaz002);
/* 108 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 115 */     (new HzyljfhdBS()).audit(aaz002);
/* 116 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\savehzyljfhd\HzyljfhdVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

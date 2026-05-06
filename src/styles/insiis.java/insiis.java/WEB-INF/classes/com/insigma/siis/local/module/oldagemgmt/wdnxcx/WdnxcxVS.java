/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.wdnxcx;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.AlertRetireEbentBS;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.wdnxcx.WdnxcxDTO;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class WdnxcxVS
/*    */   extends VSSupport
/*    */ {
/*    */   public WdnxcxDTO checkperson(Long aac001) throws AppException {
/* 19 */     WdnxcxDTO wddto = new WdnxcxDTO();
/* 20 */     HBSession sess = HBUtil.getHBSession();
/* 21 */     Ac02 ac02 = sess.createQuery("from Ac02 where aac001='" + aac001 + "' and aae140='10' and aac008='1'").list().get(0);
/*    */     
/* 23 */     if (ac02.getEac070().equals("0")) {
/* 24 */       throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗭紙鍦ㄨ亴杞€€浼戯級涓氬姟锛?);
/*    */     }
/*    */ 
/*    */     
/* 28 */     String ice003 = ac02.getAic001().toString();
/* 29 */     if (ice003 == null) {
/* 30 */       ice003 = "0";
/*    */     }
/*    */     
/* 33 */     Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/*    */     
/* 35 */     String ice001 = null;
/* 36 */     String ice002 = null;
/* 37 */     String ice004 = null;
/* 38 */     String ice005 = null;
/* 39 */     String ice006 = null;
/* 40 */     String ice007 = null;
/* 41 */     String ice001s = null;
/* 42 */     String ice002s = null;
/* 43 */     String ice003s = null;
/* 44 */     String ice004s = null;
/* 45 */     String ice005s = null;
/* 46 */     String ice006s = null;
/* 47 */     String ice007s = null;
/*    */     
/* 49 */     String sql = "select decode(nvl(count(*),0),0,'0','1') bzd from ac43 where aac001=" + aac001 + " and aae140='13' and aae017='0'";
/* 50 */     CommonQueryBS query1 = new CommonQueryBS();
/* 51 */     query1.setConnection(sess.connection());
/* 52 */     query1.setQuerySQL(sql);
/* 53 */     Vector<?> vector = query1.query();
/* 54 */     Iterator<?> iterator = vector.iterator();
/* 55 */     if (iterator.hasNext()) {
/* 56 */       HashMap tmp = (HashMap)iterator.next();
/* 57 */       if (Long.valueOf(tmp.get("bzd").toString()).longValue() == 0L) {
/* 58 */         ice001 = sess.createSQLQuery("select sbp_benefitpay.F_CalcRealMonthsBeforeUnify('" + aac001 + "','" + ac02.getAaz159() + "') from dual").list().get(0).toString();
/* 59 */         ice002 = sess.createSQLQuery("select sbp_benefitpay.F_CalcRealMonths('" + aac001 + "','" + ac02.getAaz159() + "') from dual").list().get(0).toString();
/* 60 */         ice004 = sess.createSQLQuery("select decode(sign(sbp_common.F_CalcMonthsMar(decode(sign(sbp_common.F_AddMonths(floor((select AAC007 from ac01 where aac001='" + aac001 + "')/100),'" + ice003 + "')-198801),1,sbp_common.F_AddMonths(floor((select AAC007 from ac01 where aac001='" + aac001 + "')/100),'" + ice003 + "'),198801),'" + aic162 + "')-'" + ice002 + "'),-1,0,sbp_common.F_CalcMonthsMar(decode(sign(sbp_common.F_AddMonths(floor((select AAC007 from ac01 where aac001='" + aac001 + "')/100),'" + ice003 + "')-198801),1,sbp_common.F_AddMonths(floor((select AAC007 from ac01 where aac001='" + aac001 + "')/100),'" + ice003 + "'),198801),'" + aic162 + "')-'" + ice002 + "') from dual").list().get(0).toString();
/* 61 */         ice007 = sess.createSQLQuery("select aac156 from Ac10 where aac155='EKC002' and aac001='" + aac001 + "'").list().get(0).toString();
/*    */       } else {
/* 63 */         ice001 = sess.createSQLQuery("select sbp_benefitpay.F_CalcRealMonthsLand('" + aac001 + "') from dual").list().get(0).toString();
/* 64 */         ice002 = sess.createSQLQuery("select sbp_benefitpay.F_CalcLandRealMonths('" + aac001 + "','" + ac02.getAaz159() + "','" + ice003 + "') from dual").list().get(0).toString();
/* 65 */         Long ljxn = Long.valueOf(Long.parseLong(ice003) + Long.parseLong(ice002));
/* 66 */         ice004 = sess.createSQLQuery("select decode(sign(sbp_common.F_CalcMonthsMar(floor((select AAC007 from ac01 where aac001='" + aac001 + "')/100),'" + aic162 + "')-'" + ljxn + "'),-1,0,sbp_common.F_CalcMonthsMar(floor((select AAC007 from ac01 where aac001='" + aac001 + "')/100),'" + aic162 + "')-'" + ljxn + "') from dual").list().get(0).toString();
/* 67 */         ice007 = sess.createSQLQuery("select aac156 from Ac10 where aac155='EKC002' and aac001='" + aac001 + "'").list().get(0).toString();
/*    */       } 
/*    */     } 
/* 70 */     ice005 = sess.createSQLQuery("select nvl(SUM(eac003),0) from ac43 WHERE aac001='" + aac001 + "' and aae140='13' and aae017='0'").list().get(0).toString();
/* 71 */     ice006 = (new StringBuilder(String.valueOf(Long.parseLong(ice002) + Long.parseLong(ice003)))).toString();
/* 72 */     Long.parseLong(ice001);
/*    */ 
/*    */     
/* 75 */     ice001s = sess.createSQLQuery("select case when floor(" + ice001 + " / 12) <= 0 then " + ice001 + " || '鏈? when (" + ice001 + " - floor(" + ice001 + " / 12) * 12) = 0 then floor(" + ice001 + " / 12) || '骞? else floor(" + ice001 + " / 12) || '骞? || (" + ice001 + " - floor(" + ice001 + " / 12) * 12) || '鏈? end from dual").list().get(0).toString();
/* 76 */     ice002s = sess.createSQLQuery("select case when floor(" + ice002 + " / 12) <= 0 then " + ice002 + " || '鏈? when (" + ice002 + " - floor(" + ice002 + " / 12) * 12) = 0 then floor(" + ice002 + " / 12) || '骞? else floor(" + ice002 + " / 12) || '骞? || (" + ice002 + " - floor(" + ice002 + " / 12) * 12) || '鏈? end from dual").list().get(0).toString();
/* 77 */     ice003s = sess.createSQLQuery("select case when floor(" + ice003 + " / 12) <= 0 then " + ice003 + " || '鏈? when (" + ice003 + " - floor(" + ice003 + " / 12) * 12) = 0 then floor(" + ice003 + " / 12) || '骞? else floor(" + ice003 + " / 12) || '骞? || (" + ice003 + " - floor(" + ice003 + " / 12) * 12) || '鏈? end from dual").list().get(0).toString();
/* 78 */     ice004s = sess.createSQLQuery("select case when floor(" + ice004 + " / 12) <= 0 then " + ice004 + " || '鏈? when (" + ice004 + " - floor(" + ice004 + " / 12) * 12) = 0 then floor(" + ice004 + " / 12) || '骞? else floor(" + ice004 + " / 12) || '骞? || (" + ice004 + " - floor(" + ice004 + " / 12) * 12) || '鏈? end from dual").list().get(0).toString();
/* 79 */     ice005s = sess.createSQLQuery("select case when floor(" + ice005 + " / 12) <= 0 then " + ice005 + " || '鏈? when (" + ice005 + " - floor(" + ice005 + " / 12) * 12) = 0 then floor(" + ice005 + " / 12) || '骞? else floor(" + ice005 + " / 12) || '骞? || (" + ice005 + " - floor(" + ice005 + " / 12) * 12) || '鏈? end from dual").list().get(0).toString();
/* 80 */     ice006s = sess.createSQLQuery("select case when floor(" + ice006 + " / 12) <= 0 then " + ice006 + " || '鏈? when (" + ice006 + " - floor(" + ice006 + " / 12) * 12) = 0 then floor(" + ice006 + " / 12) || '骞? else floor(" + ice006 + " / 12) || '骞? || (" + ice006 + " - floor(" + ice006 + " / 12) * 12) || '鏈? end from dual").list().get(0).toString();
/* 81 */     ice007s = sess.createSQLQuery("select case when floor(" + ice007 + " / 12) <= 0 then " + ice007 + " || '鏈? when (" + ice007 + " - floor(" + ice007 + " / 12) * 12) = 0 then floor(" + ice007 + " / 12) || '骞? else floor(" + ice007 + " / 12) || '骞? || (" + ice007 + " - floor(" + ice007 + " / 12) * 12) || '鏈? end from dual").list().get(0).toString();
/* 82 */     wddto.setIce001(ice001s);
/* 83 */     wddto.setIce002(ice002s);
/* 84 */     wddto.setIce003(ice003s);
/* 85 */     wddto.setIce004(ice004s);
/* 86 */     wddto.setIce005(ice005s);
/* 87 */     wddto.setIce006(ice006s);
/* 88 */     wddto.setIce007(ice007s);
/*    */     
/* 90 */     return wddto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\wdnxcx\WdnxcxVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

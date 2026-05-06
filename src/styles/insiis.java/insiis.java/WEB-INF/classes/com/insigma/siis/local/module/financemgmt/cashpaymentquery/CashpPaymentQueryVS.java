/*    */ package WEB.com.insigma.siis.local.module.financemgmt.cashpaymentquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*    */ import com.insigma.siis.local.module.financemgmt.cashpaymentquery.CashPaymentDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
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
/*    */ public class CashpPaymentQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<CashPaymentDTO> getCashPaymentInfo(Long aac001, Long aaz001, String aaa121, String aae117, String begin_date, String end_date) throws AppException {
/* 32 */     StringBuffer sql = new StringBuffer();
/* 33 */     sql.append("select  a.ead001,a.aaa121,a.aae002,a.aaz001,e.aae044,a.aac001,c.aac003,a.aae145,a.ead031,a.aae008,a.aae010,a.aae009,a.aae011,to_char(a.aae036,'yyyy-mm-dd hh24:mi:ss') as aae036,a.aae117,a.ead184,a.aae136,to_char(a.ead185,'yyyy-mm-dd hh24:mi:ss') ead185 from ad11 a,ae10 e,ac01 c where a.aaz001=e.aaz001(+) and a.aac001=c.aac001(+)  and Sbp_Public.f_Isbeingintersection('I10009,I10014,T10004,T10005,T20004,T20005,T40004,T40005',a.aaa121,',')=1 and a.aae145 ='0' and a.ead184 is not null and a.ead184 <>'0' and (a.aae008 is null or a.aae009 is null or a.aae010 is null)");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 39 */     if (aac001 != null && !aac001.toString().equalsIgnoreCase("")) {
/* 40 */       sql.append(" and a.aac001=" + aac001);
/*    */     }
/* 42 */     if (aaz001 != null && !aaz001.toString().equalsIgnoreCase("")) {
/* 43 */       sql.append(" and a.aaz001=" + aaz001);
/*    */     }
/* 45 */     if (aaa121 != null && !aaa121.equalsIgnoreCase("") && !aaa121.equalsIgnoreCase("T1") && 
/* 46 */       !aaa121.equalsIgnoreCase("T2") && !aaa121.equalsIgnoreCase("T4")) {
/* 47 */       sql.append(" and a.aaa121='" + aaa121 + "'");
/*    */     }
/* 49 */     if (aaa121 != null && !aaa121.equalsIgnoreCase("") && aaa121.equalsIgnoreCase("T1")) {
/* 50 */       sql.append(" and a.aaa121 in ('T10004','T10005')");
/*    */     }
/* 52 */     if (aaa121 != null && !aaa121.equalsIgnoreCase("") && aaa121.equalsIgnoreCase("T2")) {
/* 53 */       sql.append(" and a.aaa121 in ('T20004','T20005')");
/*    */     }
/* 55 */     if (aaa121 != null && !aaa121.equalsIgnoreCase("") && aaa121.equalsIgnoreCase("T4")) {
/* 56 */       sql.append(" and a.aaa121 in ('T40004','T40005')");
/*    */     }
/* 58 */     if (aae117 != null && !aae117.equalsIgnoreCase("")) {
/* 59 */       sql.append(" and a.aae117='" + aae117 + "'");
/*    */     }
/* 61 */     if (begin_date != null && !begin_date.equalsIgnoreCase("")) {
/* 62 */       sql.append(" and a.ead185>=to_date('" + begin_date + "','yyyy-mm-dd')");
/*    */     }
/* 64 */     if (end_date != null && !end_date.equalsIgnoreCase("")) {
/* 65 */       sql.append(" and a.ead185<to_date('" + end_date + "','yyyy-mm-dd')+1");
/*    */     }
/* 67 */     List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql.toString());
/* 68 */     List<CashPaymentDTO> dtoLst = new ArrayList<CashPaymentDTO>();
/* 69 */     for (int i = 0; i < hmLst.size(); i++) {
/* 70 */       HashMap hp = hmLst.get(i);
/* 71 */       CashPaymentDTO dto = new CashPaymentDTO();
/* 72 */       CopyIgnoreProperty.copyHashMap(hp, dto);
/* 73 */       dto.setAae036(DateUtil.parseDateTime((String)hp.get("aae036")));
/* 74 */       dto.setEad185(DateUtil.parseDateTime((String)hp.get("ead185")));
/* 75 */       dtoLst.add(dto);
/*    */     } 
/* 77 */     return dtoLst;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\cashpaymentquery\CashpPaymentQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

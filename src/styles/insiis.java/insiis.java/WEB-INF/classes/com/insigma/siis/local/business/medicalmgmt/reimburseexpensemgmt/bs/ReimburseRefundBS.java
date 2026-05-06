/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyEspecialItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc29;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc57;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ReimburseRefundBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<ExpenseMasterDTO> queryExpMaster(QueryExpMasterDTO qemDTO) throws AppException {
/*  38 */     StringBuffer sql = new StringBuffer();
/*  39 */     sql
/*  40 */       .append("select a.aaz216,a.aac001,b.aac003,b.eac001,a.aka130,c.aae044,a.aaz107,d.ekc005,a.aae030,a.aae031  ,a.akc264,a.eke060,a.akc253,a.akb081,a.elc007,a.eae020 ,a.aae283,a.aka077,a.akb067,a.ake029 from  Kc25 a,Ac01 b,Kb01 c  ,Kc29 d where a.aaz107 = c.aaz107 and a.aka030='1'  and a.aac001=b.aac001 and a.aaz217=d.aaz217 ");
/*     */ 
/*     */     
/*  43 */     if (qemDTO.getAac001() != null && !qemDTO.getAac001().equals("")) {
/*  44 */       sql.append(" and a.aac001 = '" + qemDTO.getAac001() + "'");
/*     */     }
/*     */     
/*  47 */     if (qemDTO.getAka130() != null && !qemDTO.getAka130().equals("")) {
/*  48 */       sql.append(" and a.aka130 = " + qemDTO.getAka130());
/*     */     }
/*  50 */     if (qemDTO.getAaz216() != null) {
/*  51 */       sql.append(" and a.aaz216 = " + qemDTO.getAaz216());
/*     */     }
/*  53 */     if (qemDTO.getAke010_str() != null && 
/*  54 */       !qemDTO.getAke010_str().equals("")) {
/*  55 */       Long ake010_str = DateUtil.strDateToNum1(qemDTO.getAke010_str());
/*  56 */       sql.append(" and a.ake010 >= '" + ake010_str + "'");
/*     */     } 
/*  58 */     if (qemDTO.getAke010_end() != null && 
/*  59 */       !qemDTO.getAke010_end().equals("")) {
/*  60 */       Long ake010_end = DateUtil.strDateToNum1(qemDTO.getAke010_end());
/*  61 */       sql.append(" and a.ake010 <= '" + ake010_end + "'");
/*     */     } 
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     Query query = sess.createQuery(sql.toString());
/*     */     
/*  66 */     List<ExpenseMasterDTO> queryList = query.list();
/*  67 */     return queryList;
/*     */   }
/*     */   
/*     */   public ApplyEspecialItemDTO queryItem(Long aaz216) throws AppException {
/*  71 */     StringBuffer sql_yp = new StringBuffer();
/*  72 */     StringBuffer sql_zl = new StringBuffer();
/*  73 */     sql_yp.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.eke022,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,b.eke039,a.ake005,a.ake006,a.ake007   from Kc22 a,Ka02 b where a.ake001 = b.ake001 and a.ake003 = '1'");
/*     */     
/*  75 */     sql_yp.append(" and a.aaz216 = " + aaz216);
/*  76 */     sql_zl.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.eke022,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210,b.eke039,a.ake005,a.ake006,a.ake007  from Kc22 a,Ka03 b where a.ake001 = b.ake001 and  a.ake003 = '2'  ");
/*  77 */     sql_zl.append(" and a.aaz216 = " + aaz216);
/*  78 */     HBSession sess = HBUtil.getHBSession();
/*  79 */     Query query_yp = sess.createQuery(sql_yp.toString());
/*  80 */     Query query_zl = sess.createQuery(sql_zl.toString());
/*  81 */     List<?> queryList_yp = query_yp.list();
/*  82 */     List<?> queryList_zl = query_zl.list();
/*  83 */     ApplyEspecialItemDTO mdldto = new ApplyEspecialItemDTO();
/*  84 */     mdldto.setQueryList_yp(queryList_yp);
/*  85 */     mdldto.setQueryList_zl(queryList_zl);
/*  86 */     return mdldto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long refund(QueryExpMasterDTO qemDTO) throws AppException, SQLException {
/*  97 */     HBSession sess = HBUtil.getHBSession();
/*  98 */     Long ezd001 = Long.valueOf(0L);
/*  99 */     HBSession sess1 = HBUtil.getHBSession();
/* 100 */     Long c_aaz216 = qemDTO.getAaz216();
/* 101 */     Query query = sess1.createQuery("from Kc25 where 1=1 and aaz216 = " + c_aaz216);
/* 102 */     List<Kc25> queryList = query.list();
/*     */     
/* 104 */     query = sess1.createQuery("from Kc29 a where a.aaz217=" + ((Kc25)queryList.get(0)).getAaz217());
/* 105 */     List<Kc29> queryList_kc29 = query.list();
/* 106 */     Ad11 ad11 = (Ad11)sess1.load(Ad11.class, ((Kc29)queryList_kc29.get(0)).getEad001());
/* 107 */     ad11.setAae117("4");
/* 108 */     sess1.update(ad11);
/* 109 */     sess1.flush();
/*     */ 
/*     */ 
/*     */     
/* 113 */     String msgError = null;
/*     */ 
/*     */     
/* 116 */     CallableStatement proc = sess.connection().prepareCall(
/* 117 */         "{ call SIM_MEDICARE.P_FundReturn(?,?,?,?,?)}");
/* 118 */     proc.setLong(1, qemDTO.getAaz216().longValue());
/* 119 */     proc.setLong(2, qemDTO.getAae283().longValue());
/* 120 */     proc.setString(3, 
/* 121 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 122 */     proc.registerOutParameter(4, 4);
/* 123 */     proc.registerOutParameter(5, 12);
/* 124 */     proc.execute();
/* 125 */     Integer iRet = Integer.valueOf(proc.getInt(4));
/* 126 */     if (iRet.intValue() < 0) {
/* 127 */       throw new AppException(proc.getString(5));
/*     */     }
/*     */ 
/*     */     
/* 131 */     List<Kc57> list_kc57 = sess1.createQuery("from Kc57 where 1=1 and aaz216='" + c_aaz216 + "'").list();
/* 132 */     for (int i = 0; i < list_kc57.size(); i++) {
/* 133 */       Kc57 kc57 = new Kc57();
/* 134 */       kc57 = list_kc57.get(i);
/* 135 */       Ad11 ad11new = (Ad11)sess1.load(Ad11.class, kc57.getEad001());
/* 136 */       ad11new.setAae117("4");
/* 137 */       sess1.update(ad11new);
/* 138 */       sess1.flush();
/*     */       
/* 140 */       query = sess1.createQuery("from Ad11 a where a.aac001=" + ad11new.getAac001() + " and a.ead031=-" + ad11new.getEad031() + " and a.aae117='0' ");
/* 141 */       Ad11 ad11_back = query.list().get(0);
/*     */       
/* 143 */       FinanceTradeInterface bs = new FinanceTradeInterface();
/* 144 */       List<FinanceTradeInterfaceDTO> list = new ArrayList<FinanceTradeInterfaceDTO>();
/* 145 */       FinanceTradeInterfaceDTO dto = new FinanceTradeInterfaceDTO();
/* 146 */       dto.setEad001(ad11_back.getEad001());
/* 147 */       dto.setFlag("1");
/* 148 */       list.add(dto);
/* 149 */       ezd001 = bs.FinanceCZ615Trade(ad11_back.getAac001(), Long.valueOf(0L), list, null);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 174 */     return ezd001;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\ReimburseRefundBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

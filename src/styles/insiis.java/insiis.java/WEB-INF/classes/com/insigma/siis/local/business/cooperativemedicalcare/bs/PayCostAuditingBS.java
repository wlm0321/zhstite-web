/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CommQueryBS;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CooperativeMedFundCalcDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.paycostauditing.PayCostAuditingDto;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PayCostAuditingBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<CooperativeMedFundCalcDTO> loadInsureInfo(Long aaz001, String eac132, String aae135) throws AppException {
/*  30 */     HBSession sess = HBUtil.getHBSession();
/*  31 */     StringBuffer sql = new StringBuffer(" select f.eaz088,e.eac001,e.aac003,e.aae135,d.aac001, d.aaz159,d.aaz157,d.aaz289,f.eac132  from ac45 a, aa50 b, ae02 c,ac20 d,ac01 e,acn2 f  where a.aaz308 = b.aaz308  and b.aaz002 = c.aaz002  And a.aac001 = e.aac001  And e.aac001 = f.aac001  And f.aac001 = d.aac001  And d.aae140='25'  and c.aae016 = '0'  and c.aaa121 = 'N20008' ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  41 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/*  42 */       sql.append(" and a.aaz001=");
/*  43 */       sql.append(aaz001);
/*     */     } 
/*  45 */     if (eac132 != null && !"".equals(eac132.trim())) {
/*  46 */       sql.append(" and trim(c.eac132)='");
/*  47 */       sql.append(eac132.trim());
/*  48 */       sql.append("' ");
/*     */     } 
/*  50 */     if (aae135 != null && !"".equals(aae135.trim())) {
/*  51 */       sql.append(" and b.aae135='");
/*  52 */       sql.append(aae135.trim());
/*  53 */       sql.append("' ");
/*     */     } 
/*  55 */     sql.append(" order by f.eaz088, e.aae006");
/*     */ 
/*     */     
/*  58 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  59 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/*  60 */     List<CooperativeMedFundCalcDTO> list = new ArrayList<CooperativeMedFundCalcDTO>();
/*  61 */     while (ite.hasNext()) {
/*  62 */       CooperativeMedFundCalcDTO dto = new CooperativeMedFundCalcDTO();
/*  63 */       Object[] obj = ite.next();
/*  64 */       if (obj[0] != null)
/*  65 */         dto.setEaz088(obj[0].toString()); 
/*  66 */       if (obj[1] != null)
/*  67 */         dto.setEac001(obj[1].toString()); 
/*  68 */       if (obj[2] != null)
/*  69 */         dto.setAac003(obj[2].toString()); 
/*  70 */       if (obj[3] != null)
/*  71 */         dto.setAae135(obj[3].toString()); 
/*  72 */       if (obj[4] != null)
/*  73 */         dto.setAac001(Long.valueOf(obj[4].toString())); 
/*  74 */       if (obj[5] != null)
/*  75 */         dto.setAaz159(Long.valueOf(obj[5].toString())); 
/*  76 */       if (obj[6] != null)
/*  77 */         dto.setAaz157(Long.valueOf(obj[6].toString())); 
/*  78 */       if (obj[7] != null)
/*  79 */         dto.setAaz289(Long.valueOf(obj[7].toString())); 
/*  80 */       if (obj[8] != null)
/*  81 */         dto.setEac132(obj[8].toString()); 
/*  82 */       dto.setAaz001(aaz001);
/*  83 */       list.add(dto);
/*     */     } 
/*  85 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageQueryData getPersonInfoByAaz001(SearchDTO searchDTO, Long aaz001, String eac132, String aae135) throws AppException {
/*  93 */     StringBuffer sql = new StringBuffer(" select f.eaz088,e.eac001,e.aac003,e.aae135,d.aac001, d.aaz159,d.aaz157,d.aaz289,f.eac132  from ac45 a, aa50 b, ae02 c,ac20 d,ac01 e,acn2 f  where a.aaz308 = b.aaz308  and b.aaz002 = c.aaz002  And a.aac001 = e.aac001  And e.aac001 = f.aac001  And f.aac001 = d.aac001  And d.aae140='25'  and c.aae016 = '0'  and c.aaa121 = 'N20008' ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 103 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/* 104 */       sql.append(" and a.aaz001=");
/* 105 */       sql.append(aaz001);
/*     */     } 
/* 107 */     if (eac132 != null && !"".equals(eac132.trim())) {
/* 108 */       sql.append(" and trim(c.eac132)='");
/* 109 */       sql.append(eac132.trim());
/* 110 */       sql.append("' ");
/*     */     } 
/* 112 */     if (aae135 != null && !"".equals(aae135.trim())) {
/* 113 */       sql.append(" and b.aae135='");
/* 114 */       sql.append(aae135.trim());
/* 115 */       sql.append("' ");
/*     */     } 
/* 117 */     sql.append(" order by f.eaz088, e.aae006");
/*     */     
/* 119 */     CommQueryBS bs = new CommQueryBS();
/* 120 */     return bs.query(sql.toString(), "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(PayCostAuditingDto dto) throws AppException {
/* 126 */     HBSession session = HBUtil.getHBSession();
/* 127 */     CallableStatement proc = null;
/* 128 */     Long opseno = new Long(OpLogManager.getOpseno());
/*     */     try {
/* 130 */       proc = session
/* 131 */         .connection()
/* 132 */         .prepareCall(
/* 133 */           "{ call Sbp_Denizenmedicaremgmt.p_HZYLfundbatchAudit(?,?,?,?,?,?) }");
/*     */       
/* 135 */       proc.setLong(1, dto.getAaz002().longValue());
/* 136 */       proc.setLong(2, dto.getAaz001().longValue());
/* 137 */       proc.setLong(3, opseno.longValue());
/* 138 */       proc.setString(4, 
/* 139 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 140 */       proc.registerOutParameter(5, 4);
/* 141 */       proc.registerOutParameter(6, 12);
/* 142 */       proc.execute();
/* 143 */       Integer ret = Integer.valueOf(proc.getInt(5));
/* 144 */       String msg = proc.getString(6);
/*     */ 
/*     */       
/* 147 */       if (ret.intValue() == -1) {
/* 148 */         throw new AppException(msg);
/*     */       }
/* 150 */       session.flush();
/* 151 */       Adf2 adf2 = (Adf2)session.createQuery("from Adf2 a where a.opseno=:opseno").setLong("opseno", opseno.longValue()).uniqueResult();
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
/*     */     }
/* 166 */     catch (SQLException e) {
/* 167 */       throw new AppException("缂磋垂鏍稿畾澶辫触", e);
/*     */     } finally {
/*     */       try {
/* 170 */         if (proc != null)
/* 171 */           proc.close(); 
/* 172 */       } catch (SQLException ex) {
/* 173 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\PayCostAuditingBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

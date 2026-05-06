/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldAgeAccountDetailDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageAccountBS;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic53;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearCal;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class AccountBS
/*     */   extends OldageAccountBS
/*     */ {
/*     */   public ArchiveQueryDTO findOldageAccount(Long aaz159, Long aae001, Long aac001) throws AppException {
/*     */     try {
/*  42 */       HBSession sess = HBUtil.getHBSession();
/*  43 */       sess.flush();
/*  44 */       ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/*  45 */       CommonQueryBS query_ic02 = new CommonQueryBS();
/*  46 */       query_ic02.setConnection(sess.connection());
/*  47 */       query_ic02.setQuerySQL("select t.aaa119,t.aae001,t.aae253+t.aae256+t.aae254+t.aae257 as lastYearMoney,t.aae254+t.aae257 as lastYearPersonMoney,t.aae259+t.aae260 as lastYearAccrual,t.aae260 as lastYearPersonAccrual,t.aic080+t.eac012 as payBase,t.aic079+t.eac013+t.eac020 as payMonths,t.aae262+t.aae264+t.eac033+t.eac017+t.eac021+t.eac022 as thisYearMoney,t.aae264+t.eac017+t.eac022 as thisYearPersonMoney,t.aae263+t.aae265+t.eac034+t.eac018+t.eac023+t.eac024 as thisYearAccrual,t.aae265+t.eac018+t.eac024 as thisYearPersonAccrual,t.eac027+t.eac029+t.eac028+t.eac030 as laterYearMoney,t.eac028+t.eac030 as laterYearPersonMoney,t.eia001 as eia001,t.eac038 as eac038,t.eic209,t.eic208,t.eac058,(t.aic079+t.eac013) as aic079,t.aic042,t.eac020 from Ic02 t where t.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  54 */           aac001 + " and t.aae001=" + aae001 + " and t.aaz159=" + aaz159 + " order by aae001 desc ");
/*     */       
/*  56 */       Vector<?> vector_ic02 = query_ic02.query();
/*  57 */       Iterator<?> iterator_ic02 = vector_ic02.iterator();
/*     */       
/*  59 */       archiveQueryDTO.getClass(); ArchiveQueryDTO.ArchiveQueryOrgAccountPara p = new ArchiveQueryDTO.ArchiveQueryOrgAccountPara(archiveQueryDTO);
/*  60 */       archiveQueryDTO.getClass(); ArchiveQueryDTO.ArchiveQueryOrgAccountPara2 p2 = new ArchiveQueryDTO.ArchiveQueryOrgAccountPara2(archiveQueryDTO);
/*  61 */       AccoutPublicBS bs = new AccoutPublicBS();
/*  62 */       Long aae200 = bs.getLikePayForMonths(aaz159);
/*  63 */       if (iterator_ic02.hasNext()) {
/*  64 */         HashMap obj = (HashMap)iterator_ic02.next();
/*  65 */         CopyIgnoreProperty.copyHashMap(obj, p2);
/*  66 */         p2.setAae200(aae200);
/*     */       } 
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
/*  89 */       String sql3 = "select nvl(sum(eac003),0) eac003 from ic53 t where t.aac001=" + aac001 + " and substr(aae003,1,4) <= 1997 and t.aaa097='001'";
/*  90 */       List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql3);
/*  91 */       if (hpLst.size() > 0) {
/*  92 */         HashMap hp = hpLst.get(0);
/*  93 */         if (hp.get("eac003") != null) {
/*  94 */           p2.setTzqzhys(Long.valueOf(hp.get("eac003").toString()));
/*     */         } else {
/*  96 */           p2.setTzqzhys(Long.valueOf(0L));
/*     */         } 
/*     */       } else {
/*  99 */         p2.setTzqzhys(Long.valueOf(0L));
/*     */       } 
/* 101 */       archiveQueryDTO.setArchiveQueryOrgAccountPara(p);
/* 102 */       archiveQueryDTO.setArchiveQueryOrgAccountPara2(p2);
/* 103 */       return archiveQueryDTO;
/* 104 */     } catch (Exception e) {
/* 105 */       if (e instanceof AppException) {
/* 106 */         throw (AppException)e;
/*     */       }
/* 108 */       throw new AppException("鍏昏€佸勾搴﹁处鎴风粨鎭け璐?", e);
/*     */     } 
/*     */   }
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
/*     */   public static void createAccount(Ac02 ac02) throws AppException {
/* 130 */     long aae140 = Long.valueOf(ac02.getAae140()).longValue();
/* 131 */     if (aae140 >= 10L && aae140 < 20L) {
/* 132 */       initOldageAccount(ac02.getAac001(), ac02.getAaz159(), ac02.getAae140(), null);
/* 133 */     } else if (aae140 == 20L) {
/* 134 */       YearCal year = new YearCal();
/* 135 */       Long aae001 = year.getYear("20", (new SysCal()).getOpym());
/* 136 */       MedicalAccountBS.initMedicalAccount(aae001, ac02.getAac001(), ac02.getAaz159(), ac02.getAae140());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void likeEnterOldAgeAccount(Long aaz159, Long aae228) throws AppException {
/* 149 */     HBSession session = HBUtil.getHBSession();
/* 150 */     CallableStatement proc = null;
/*     */     try {
/* 152 */       proc = session
/* 153 */         .connection()
/* 154 */         .prepareCall(
/* 155 */           "{ call SBP_Account.p_Likeenteraccount(?,?,?,?) }");
/*     */       
/* 157 */       proc.setLong(1, aaz159.longValue());
/* 158 */       proc.setLong(2, aae228.longValue());
/* 159 */       proc.registerOutParameter(3, 4);
/* 160 */       proc.registerOutParameter(4, 12);
/* 161 */       proc.execute();
/* 162 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 163 */       String msg = proc.getString(4);
/* 164 */       if (ret.intValue() == -1) {
/* 165 */         throw new AppException(msg);
/*     */       }
/* 167 */     } catch (SQLException e) {
/* 168 */       throw new AppException(e);
/*     */     } finally {
/*     */       try {
/* 171 */         if (proc != null)
/* 172 */           proc.close(); 
/* 173 */       } catch (SQLException ex) {
/* 174 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void accountBalanceacCrual(Long aaz159, Long eac038, String eac040) throws AppException {
/*     */     try {
/* 189 */       HBSession sess = HBUtil.getHBSession();
/* 190 */       sess.flush();
/* 191 */       CallableStatement proc = sess.connection().prepareCall("{ call SBP_ACCOUNT.p_Calculatepsaccountpri(?,?,?,?,?) }");
/* 192 */       proc.setLong(1, aaz159.longValue());
/* 193 */       proc.setLong(2, eac038.longValue());
/* 194 */       proc.setString(3, eac040);
/* 195 */       proc.registerOutParameter(4, 4);
/* 196 */       proc.registerOutParameter(5, 12);
/* 197 */       proc.execute();
/* 198 */       if (proc.getInt(4) < 0) {
/* 199 */         throw new AppException("鍏昏€佸勾搴﹁处鎴风粨鎭け璐?" + proc.getString(5));
/*     */       }
/* 201 */       if (proc != null) {
/* 202 */         proc.close();
/*     */       }
/* 204 */     } catch (Exception e) {
/* 205 */       if (e instanceof AppException) {
/* 206 */         throw (AppException)e;
/*     */       }
/* 208 */       throw new AppException("鍏昏€佸勾搴﹁处鎴风粨鎭け璐?", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OldAgeAccountDetailDTO> getOldAgeAccountDetail(Long aaz159) throws AppException {
/* 220 */     HBSession sess = HBUtil.getHBSession();
/* 221 */     Query query = sess.createQuery("from Ic53 a where a.aaz159 = :aaz159 and a.eac074 = '0'");
/* 222 */     query.setLong("aaz159", aaz159.longValue());
/* 223 */     List<Ic53> lst = query.list();
/* 224 */     List<OldAgeAccountDetailDTO> list = null;
/* 225 */     if (!lst.isEmpty()) {
/* 226 */       list = new LinkedList<OldAgeAccountDetailDTO>();
/* 227 */       for (Ic53 ic53 : lst) {
/* 228 */         OldAgeAccountDetailDTO dto = new OldAgeAccountDetailDTO();
/* 229 */         CopyIgnoreProperty.copy(ic53, dto);
/* 230 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 233 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa100, String aaa102) throws AppException {
/* 245 */     List<KeyAndValueDTO<String, String>> list = null;
/* 246 */     aaa100 = aaa100.replaceAll("'", "'");
/* 247 */     aaa100 = aaa100.toUpperCase();
/* 248 */     aaa102 = aaa102.replaceAll("'", "'");
/* 249 */     HBSession session = HBUtil.getHBSession();
/* 250 */     CommonQueryBS query = new CommonQueryBS();
/* 251 */     query.setConnection(session.connection());
/* 252 */     String sql = "select a.aaa102,a.aaa103 from aa10 a where a.aaa100 = '" + aaa100 + "' and  a.aaa102 in (" + aaa102 + ")";
/* 253 */     query.setQuerySQL(sql);
/* 254 */     Vector<?> vector = query.query();
/* 255 */     Iterator<?> iterator = vector.iterator();
/* 256 */     if (iterator.hasNext()) {
/* 257 */       list = new LinkedList<KeyAndValueDTO<String, String>>();
/* 258 */       while (iterator.hasNext()) {
/* 259 */         KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 260 */         HashMap tmp = (HashMap)iterator.next();
/* 261 */         dto.setKey(tmp.get("aaa102").toString());
/* 262 */         dto.setValue(tmp.get("aaa103").toString());
/* 263 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 266 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\AccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

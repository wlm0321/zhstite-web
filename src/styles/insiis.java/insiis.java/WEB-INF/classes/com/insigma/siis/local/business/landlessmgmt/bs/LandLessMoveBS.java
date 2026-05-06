/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandLessMoveDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Hibernate;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ import org.hibernate.type.Type;
/*     */ 
/*     */ public class LandLessMoveBS
/*     */   extends BSSupport
/*     */ {
/*     */   public LandLessMoveDTO getPersonInfo(Long aac001) throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     LandLessMoveDTO dto = new LandLessMoveDTO();
/*  34 */     Query query_ac01 = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/*  35 */     query_ac01.setLong("aac001", aac001.longValue());
/*  36 */     List<Ac01> ac01Lst = query_ac01.list();
/*  37 */     Ac01 ac01 = new Ac01();
/*  38 */     if (ac01Lst.size() > 0) {
/*  39 */       ac01 = ac01Lst.get(0);
/*     */     } else {
/*  41 */       throw new AppException("娌¤浜哄憳淇℃伅锛?);
/*     */     } 
/*  43 */     CopyIgnoreProperty.copy(ac01, dto);
/*     */     
/*  45 */     SQLQuery sQLQuery1 = sess.createSQLQuery("select opseno from Sbds_userlog where aac001 = '" + aac001.toString() + "' and eae024 = '0' and functionid = '384eac78691f38635f7a2e476bc97e06' ");
/*  46 */     if (sQLQuery1.list().size() > 0) {
/*  47 */       throw new AppException("娌¤浜哄憳宸茬粡鍋氳繃鑱屼繚骞崇Щ涓嶅厑璁稿啀娆℃搷浣滐紒");
/*     */     }
/*     */ 
/*     */     
/*  51 */     SQLQuery sQLQuery2 = sess.createSQLQuery("select a.aaz159,a.aaz001,a.aaz289,a.aaz157,a.aac001 from ac20 a, ac02 b  where a.aae140 = '12' and a.aaz159 = b.aaz159 and   a.aac001 = b.aac001 and b.eac070 ='0' and b.aac008 = '1'  and a.aac001 =:aac001 ");
/*     */ 
/*     */ 
/*     */     
/*  55 */     sQLQuery2.setLong("aac001", aac001.longValue());
/*  56 */     List<Ac20> ac20Lst = sQLQuery2.list();
/*  57 */     if (ac20Lst.size() > 0) {
/*  58 */       Iterator<Object[]> ite = sQLQuery2.list().iterator();
/*  59 */       while (ite.hasNext()) {
/*  60 */         Object[] obj = ite.next();
/*  61 */         if (obj[0] != null)
/*  62 */           dto.setAaz159(Long.valueOf(obj[0].toString())); 
/*  63 */         if (obj[1] != null)
/*  64 */           dto.setAaz001(Long.valueOf(obj[1].toString())); 
/*  65 */         if (obj[2] != null)
/*  66 */           dto.setAaz289(Long.valueOf(obj[2].toString())); 
/*  67 */         if (obj[3] != null) {
/*  68 */           dto.setAaz157(Long.valueOf(obj[3].toString()));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  73 */     SQLQuery sQLQuery3 = sess.createSQLQuery("select a.bac150 from Bc15 a where a.aac147=:aac147");
/*  74 */     sQLQuery3.setString("aac147", ac01.getAae135());
/*  75 */     if (sQLQuery3.list().get(0) != null && !sQLQuery3.list().get(0).equals("")) {
/*  76 */       String lx = sQLQuery3.list().get(0).toString();
/*  77 */       dto.setBac150(lx);
/*  78 */       ShuXingAlterBS bs = new ShuXingAlterBS();
/*  79 */       PeopertyDTO dto1 = bs.getPeopertyDTO1(aac001);
/*  80 */       dto.setEaa082(dto1.getEaa082());
/*  81 */       dto.setEaa083(dto1.getEaa083());
/*     */     } else {
/*  83 */       throw new AppException("璇ヤ汉鍛樻病鏈夎繘琛岃寰佸湴鍒嗙被锛?);
/*     */     } 
/*     */ 
/*     */     
/*  87 */     sess.flush();
/*  88 */     SQLQuery sQLQuery4 = sess.createSQLQuery("select a.aaz159 from ac20 a, ac02 b  where a.aae140 = '10' and a.aaz159 = b.aaz159 and   a.aac001 = b.aac001 and b.aac008 = '1'  and a.aac001 =:aac001 ");
/*     */ 
/*     */ 
/*     */     
/*  92 */     sQLQuery4.setLong("aac001", aac001.longValue());
/*     */     
/*  94 */     if (sQLQuery4.list().size() == 0) {
/*  95 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鑱屼繚璐︽埛锛?);
/*     */     }
/*     */ 
/*     */     
/*  99 */     if (sQLQuery4.list().get(0) != null && !sQLQuery4.list().get(0).equals("")) {
/* 100 */       accountBalanceacCrual(Long.valueOf(sQLQuery4.list().get(0).toString()), "1");
/*     */       
/* 102 */       sess.flush();
/* 103 */       String sql = "select nvl(sbp_benefitpay.F_CalcLowMonthsFromIaa4((select  floor((sbp_common.F_CalcMonthsMar(floor((select aac006 from ac01  where aac001 = a.aac001) / 100), to_char(a.aic162, 'yyyymm')) - 1) / 12)  from IC10 a WHERE AAC001 = :aac001 AND AAE140 = 10)),0) from dual";
/*     */ 
/*     */ 
/*     */       
/* 107 */       SQLQuery sQLQuery5 = sess.createSQLQuery(sql);
/* 108 */       sQLQuery5.setLong("aac001", ac01.getAac001().longValue());
/* 109 */       if (sQLQuery5.list().get(0) != null && !sQLQuery5.list().get(0).equals("")) {
/* 110 */         String lx = sQLQuery5.list().get(0).toString();
/* 111 */         dto.setJfys(Double.valueOf(lx));
/*     */       } else {
/* 113 */         dto.setJfys(Double.valueOf(0.0D));
/*     */       } 
/* 115 */       Long opym = (new SysCal()).getOpym();
/* 116 */       Double totalMoney = getPersonAccountMoney(aac001, Long.valueOf(sQLQuery4.list().get(0).toString()), Long.valueOf(opym.toString().substring(0, 4)));
/* 117 */       dto.setGrzhye(totalMoney);
/* 118 */       sess.flush();
/* 119 */       SQLQuery sQLQuery6 = sess.createSQLQuery("select months_between(to_date(to_char(sysdate,'yyyyMM'),'yyyyMM'),to_date(eae007,'yyyyMM'))+1 from ac60 where eae003 = '10' and aac001 = :aac001 ");
/* 120 */       sQLQuery6.setLong("aac001", ac01.getAac001().longValue());
/* 121 */       if (sQLQuery6.list().get(0) != null && !sQLQuery6.list().get(0).equals("")) {
/* 122 */         dto.setZbys(Double.valueOf(sQLQuery6.list().get(0).toString()));
/*     */       }
/*     */     } 
/* 125 */     return dto;
/*     */   }
/*     */   
/*     */   private Double getPersonAccountMoney(Long aac001, Long aaz159, Long aae001) throws AppException {
/* 129 */     HBSession session = HBUtil.getHBSession();
/* 130 */     String sql = "select sum(eac027 + eac029 + eac028 + eac030) as totalMoney from ic02 where aac001 = :aac001 and aaa119 in ('10') and aaz159 =:aaz159 and aae001 = :aae001";
/* 131 */     SQLQuery sQLQuery = session.createSQLQuery(sql).addScalar("totalMoney", (Type)Hibernate.DOUBLE);
/* 132 */     sQLQuery.setLong("aac001", aac001.longValue());
/* 133 */     sQLQuery.setLong("aae001", aae001.longValue());
/* 134 */     sQLQuery.setLong("aaz159", aaz159.longValue());
/* 135 */     return (Double)sQLQuery.uniqueResult();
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
/*     */   private void accountBalanceacCrual(Long aaz159, String eac040) throws AppException {
/* 147 */     Long opym = (new SysCal()).getOpym();
/*     */     
/* 149 */     Connection conn = HBUtil.getHBSession().connection();
/* 150 */     CallableStatement proc = null;
/*     */     try {
/* 152 */       proc = conn.prepareCall("{ call SBP_ACCOUNT.p_Calculatepsaccountpri(?,?,?,?,?) }");
/* 153 */       proc.setLong(1, aaz159.longValue());
/* 154 */       proc.setLong(2, opym.longValue());
/* 155 */       proc.setString(3, eac040);
/* 156 */       proc.registerOutParameter(4, 4);
/* 157 */       proc.registerOutParameter(5, 12);
/* 158 */       proc.execute();
/* 159 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/* 160 */       if (retcode.intValue() < 0) {
/* 161 */         throw new AppException(proc.getString(5));
/*     */       }
/* 163 */       conn.commit();
/* 164 */       if (proc != null) {
/* 165 */         proc.close();
/*     */       }
/* 167 */     } catch (Exception e) {
/* 168 */       if (e instanceof AppException) {
/* 169 */         throw (AppException)e;
/*     */       }
/* 171 */       throw new AppException("鍏昏€佸勾搴﹁处鎴风粨鎭け璐?", e);
/*     */     } finally {
/* 173 */       if (conn != null) {
/*     */         try {
/* 175 */           conn.close();
/* 176 */         } catch (SQLException e) {
/*     */           
/* 178 */           e.printStackTrace();
/*     */         } 
/*     */       }
/* 181 */       if (proc != null) {
/*     */         try {
/* 183 */           proc.close();
/* 184 */         } catch (SQLException e) {
/*     */           
/* 186 */           e.printStackTrace();
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(LandLessMoveDTO savedto) throws AppException {
/* 197 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 199 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 200 */     eventDto.setAaz002(savedto.getAaz002());
/* 201 */     eventDto.setAaz309("AC43");
/* 202 */     Long aaz308 = null;
/*     */     try {
/* 204 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 205 */     } catch (Exception e) {
/* 206 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     try {
/* 209 */       Ac43 ac43 = new Ac43();
/* 210 */       ac43.setAaz001(savedto.getAaz001());
/* 211 */       ac43.setAac001(savedto.getAac001());
/* 212 */       ac43.setAaz308(aaz308);
/* 213 */       ac43.setAaz159(savedto.getAaz159());
/* 214 */       ac43.setAae002((new SysCal()).getOpym());
/* 215 */       ac43.setAae003((new SysCal()).getOpym());
/* 216 */       ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 217 */       ac43.setEaz058(Long.valueOf(0L));
/* 218 */       ac43.setEaz035(Long.valueOf(0L));
/* 219 */       ac43.setAaa115("4");
/* 220 */       ac43.setAab033("9");
/* 221 */       ac43.setAae140("12");
/* 222 */       ac43.setEac002("0");
/* 223 */       ac43.setEac003(Long.valueOf(0L));
/* 224 */       ac43.setAic020(Double.valueOf(0.0D));
/*     */       
/* 226 */       ac43.setAae020(Double.valueOf(0.0D));
/* 227 */       ac43.setAae021(Double.valueOf(0.0D));
/* 228 */       ac43.setAae022(savedto.getZbje());
/* 229 */       ac43.setAae023(savedto.getZbje());
/* 230 */       ac43.setAae024(Double.valueOf(0.0D));
/* 231 */       ac43.setAae025(Double.valueOf(0.0D));
/* 232 */       ac43.setAae026(Double.valueOf(0.0D));
/* 233 */       ac43.setAae027(Double.valueOf(0.0D));
/* 234 */       ac43.setAae028(Double.valueOf(0.0D));
/* 235 */       ac43.setAae029(Double.valueOf(0.0D));
/* 236 */       ac43.setAae058(savedto.getZbje());
/* 237 */       ac43.setAaz157(savedto.getAaz157());
/* 238 */       ac43.setAaz289(savedto.getAaz289());
/* 239 */       ac43.setAae017("0");
/* 240 */       ac43.setAae078("1");
/* 241 */       ac43.setEzd001("00");
/* 242 */       ac43.setAaa121("A20992");
/* 243 */       ac43.setAae079(DateUtil.stringToDate(savedto.getAae079(), "yyyyMMdd"));
/*     */       
/* 245 */       sess.save(ac43);
/* 246 */     } catch (Exception e) {
/* 247 */       throw new AppException("淇濆瓨澶辫触!", e);
/*     */     } 
/* 249 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\LandLessMoveBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

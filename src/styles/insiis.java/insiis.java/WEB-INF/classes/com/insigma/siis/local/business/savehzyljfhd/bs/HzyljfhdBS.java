/*     */ package WEB.com.insigma.siis.local.business.savehzyljfhd.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.entity.Aa05;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BalanceBillBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HzyljfhdBS
/*     */ {
/*     */   public void save(Long aaz308, Long aac001, Double bzje, Double chje, String aaz289, String nd) throws AppException {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     Query query = sess.createQuery("from Ac20 where aac001=:aac001 and aae140='25' and aac031='1'");
/*  31 */     query.setLong("aac001", aac001.longValue());
/*  32 */     Ac20 ac20 = (Ac20)query.uniqueResult();
/*  33 */     if (!"2020".equals(nd) && !"2022".equals(nd))
/*     */     {
/*     */       
/*  36 */       nd = (new SysCal()).getOpym().toString().substring(0, 4);
/*     */     }
/*  38 */     Query query1 = sess
/*  39 */       .createQuery("from Aa05 a where a.aaz289=:aaz289  and :begin between a.aae041 and a.aae042");
/*  40 */     query1.setLong("aaz289", Long.parseLong(aaz289));
/*  41 */     query1.setLong("begin", Long.parseLong(String.valueOf(nd) + "01"));
/*  42 */     Aa05 aa05 = (Aa05)query1.uniqueResult();
/*     */     
/*  44 */     Long aae002 = (new SysCal()).getOpym();
/*  45 */     Ac45 ac45 = new Ac45();
/*  46 */     ac45.setAaz308(aaz308);
/*  47 */     ac45.setAaa121("N20004");
/*  48 */     ac45.setAaz157(ac20.getAaz157());
/*  49 */     ac45.setAaz159(ac20.getAaz159());
/*  50 */     ac45.setAaz001(ac20.getAaz001());
/*  51 */     ac45.setAac001(aac001);
/*  52 */     ac45.setAae140("25");
/*  53 */     ac45.setAab033("3");
/*  54 */     ac45.setEaa035("2");
/*  55 */     ac45.setEaz133("1");
/*  56 */     ac45.setAaa115("1");
/*  57 */     ac45.setEaz036(Long.valueOf(Long.parseLong(String.valueOf(nd) + "01")));
/*  58 */     ac45.setEaz037(Long.valueOf(Long.parseLong(String.valueOf(nd) + "12")));
/*  59 */     ac45.setEac003(Long.valueOf(12L));
/*  60 */     ac45.setAic020(Double.valueOf(0.0D));
/*  61 */     ac45.setEaa048(Double.valueOf(0.0D));
/*  62 */     ac45.setAae020(aa05.getEaa010());
/*  63 */     ac45.setAae021(Double.valueOf(0.0D));
/*  64 */     ac45.setAae022(bzje);
/*  65 */     ac45.setAae023(Double.valueOf(0.0D));
/*  66 */     ac45.setAae024(aa05.getEaa013());
/*  67 */     ac45.setAae025(Double.valueOf(0.0D));
/*  68 */     ac45.setAae026(Double.valueOf(0.0D));
/*  69 */     ac45.setAae027(Double.valueOf(0.0D));
/*  70 */     ac45.setAae028(Double.valueOf(0.0D));
/*  71 */     ac45.setAae029(Double.valueOf(0.0D));
/*  72 */     sess.save(ac45);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*  78 */     Query query = sess.createQuery("from Aa50 where aaz002=:aaz002 and aaz309=:aaz309");
/*  79 */     query.setLong("aaz002", aaz002.longValue());
/*  80 */     query.setString("aaz309", "AC45");
/*  81 */     Aa50 aa50 = (Aa50)query.uniqueResult();
/*     */     
/*  83 */     Query query1 = sess.createQuery("from Ac45 where aaz308=:aaz308");
/*  84 */     query1.setLong("aaz308", aa50.getAaz308().longValue());
/*  85 */     Ac45 ac45 = (Ac45)query1.uniqueResult();
/*     */     
/*  87 */     Query query2 = sess.createQuery("from Ac20 where aac001=:aac001 and aae140='25' and aac031='1'");
/*  88 */     query2.setLong("aac001", ac45.getAac001().longValue());
/*  89 */     Ac20 ac20 = (Ac20)query2.uniqueResult();
/*     */     
/*  91 */     Long eaz035 = Long.valueOf(HBUtil.getSequence("SQ_EAZ035").toString());
/*     */     
/*  93 */     Ac43 ac43 = new Ac43();
/*  94 */     CopyIgnoreProperty.copy(ac45, ac43);
/*  95 */     ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223").toString()));
/*  96 */     ac43.setEaz058(Long.valueOf(0L));
/*  97 */     ac43.setEaz035(eaz035);
/*  98 */     ac43.setAaa027(ac20.getAaa027());
/*  99 */     SysCal syscal = new SysCal();
/* 100 */     ac43.setAae002(syscal.getOpym());
/* 101 */     ac43.setAae003(ac45.getEaz036());
/* 102 */     ac43.setAaa115("1");
/* 103 */     ac43.setAab033("3");
/* 104 */     ac43.setEac002("0");
/* 105 */     ac43.setAae058(Double.valueOf(ac45.getAae020().doubleValue() + ac45.getAae022().doubleValue()));
/* 106 */     ac43.setAae017("0");
/* 107 */     if (ac20.getEzd001() == null || ac20.getEzd001().equals("")) {
/* 108 */       ac43.setEzd001(ac20.getEzd001());
/*     */     } else {
/* 110 */       ac43.setEzd001("");
/*     */     } 
/* 112 */     ac43.setAae078("0");
/* 113 */     ac43.setAae079(null);
/* 114 */     ac43.setAae300("0");
/* 115 */     ac43.setAaa121("N20008");
/* 116 */     ac43.setEaz137(null);
/* 117 */     ac43.setAaz289(ac20.getAaz289());
/* 118 */     ac43.setEzd001("00");
/* 119 */     sess.save(ac43);
/*     */     
/* 121 */     String username = "";
/*     */     try {
/* 123 */       username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 124 */     } catch (Exception e) {
/* 125 */       username = "hzzdsh";
/*     */     } 
/*     */     
/* 128 */     BalanceBillBS bs = new BalanceBillBS();
/* 129 */     bs.creatBalanceBill(eaz035, ac43.getAaa121(), syscal.getOpym(), username, "1");
/*     */     
/* 131 */     String nd = ac45.getEaz036().toString().substring(0, 4);
/*     */ 
/*     */     
/* 134 */     Query query3 = sess.createQuery("from Ac43 where aac001=:aac001 and aae140='27' and aaz289 in ('2702','2703') and aae017='0' and aae078='0' and eac002='0' and substr(aae003,0,4)=:nd");
/* 135 */     query3.setLong("aac001", ac45.getAac001().longValue());
/* 136 */     query3.setString("nd", nd);
/* 137 */     Ac43 changhuac43 = (Ac43)query3.uniqueResult();
/* 138 */     if (changhuac43 != null) {
/* 139 */       changhuac43.setEaz035(eaz035);
/* 140 */       changhuac43.setEaz058(Long.valueOf(0L));
/* 141 */       sess.update(changhuac43);
/* 142 */       bs.creatBalanceBill(eaz035, changhuac43.getAaa121(), syscal.getOpym(), username, "1");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 147 */     if (ac20.getAaz289().longValue() != 2504L) {
/* 148 */       sendtax6205(eaz035);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save_ac43jf(Long aaz002) throws AppException {
/* 157 */     if (aaz002.longValue() > 0L) {
/* 158 */       HBSession session = HBUtil.getHBSession();
/* 159 */       session.flush();
/* 160 */       CallableStatement proc = null;
/* 161 */       String msg = "";
/*     */       try {
/* 163 */         proc = session.connection().prepareCall("{ call sbp_lfjkbdh_interface_jx.insertac43cb(?,?,?) }");
/* 164 */         proc.setLong(1, aaz002.longValue());
/* 165 */         proc.registerOutParameter(2, 12);
/* 166 */         proc.registerOutParameter(3, 12);
/* 167 */         proc.execute();
/* 168 */         Integer ret = Integer.valueOf(proc.getInt(2));
/* 169 */         msg = proc.getString(3);
/* 170 */         if (ret.intValue() < 0) {
/* 171 */           throw new AppException(msg);
/*     */         }
/* 173 */         if (proc != null) {
/* 174 */           proc.close();
/*     */         }
/* 176 */       } catch (Exception e) {
/* 177 */         throw new AppException(msg, e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void sendtax6205(Long eaz035) throws AppException {
/* 184 */     HBSession session = HBUtil.getHBSession();
/* 185 */     session.flush();
/* 186 */     CallableStatement proc = null;
/* 187 */     String msg = "";
/*     */     try {
/* 189 */       proc = session
/* 190 */         .connection()
/* 191 */         .prepareCall(
/* 192 */           "{ call sbp_lfjkbdh_interface_jx.p_savetax6205(?,?,?)}");
/* 193 */       proc.setLong(1, eaz035.longValue());
/* 194 */       proc.registerOutParameter(2, 4);
/* 195 */       proc.registerOutParameter(3, 12);
/* 196 */       proc.execute();
/* 197 */       Integer ret = Integer.valueOf(proc.getInt(2));
/* 198 */       msg = proc.getString(3);
/* 199 */       if (ret.intValue() == -1) {
/* 200 */         throw new AppException(msg);
/*     */       }
/* 202 */       session.flush();
/* 203 */     } catch (Exception e) {
/* 204 */       throw new AppException(msg, e);
/*     */     } finally {
/*     */       try {
/* 207 */         if (proc != null)
/* 208 */           proc.close(); 
/* 209 */       } catch (SQLException ex) {
/* 210 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\savehzyljfhd\bs\HzyljfhdBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

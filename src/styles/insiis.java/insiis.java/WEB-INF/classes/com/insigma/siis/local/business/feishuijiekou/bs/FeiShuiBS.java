/*     */ package WEB.com.insigma.siis.local.business.feishuijiekou.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.feishuijiekou.entity.Cz22;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Vector;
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
/*     */ public class FeiShuiBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save_shouru_cz22(String ead001, Date ezd004, Long ezd001, String flag) throws AppException {
/*  32 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  34 */     String FeiShuiopen = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='FEISHUIXITONG_OPSEN'");
/*  35 */     String aaz223 = "";
/*  36 */     Long aac001 = Long.valueOf(0L);
/*  37 */     Long aaz001 = Long.valueOf(0L);
/*  38 */     Long aae002 = Long.valueOf(0L);
/*  39 */     String aaa121 = "";
/*  40 */     String aae140 = "";
/*     */     
/*  42 */     if (FeiShuiopen.equals("1")) {
/*  43 */       if (flag.equals("0")) {
/*  44 */         CommonQueryBS query = new CommonQueryBS();
/*  45 */         StringBuffer buffer = new StringBuffer();
/*  46 */         buffer.append("SELECT aaz223,aaa121,null eaz047,aae002,aae003,aac001,aaz001,aae140,aae020,aae022,aae058,aae017 FROM AC43 WHERE (EAZ058,EAZ035) IN (SELECT EAZ058,EAZ035 FROM AB10 WHERE EAD001='");
/*  47 */         buffer.append(ead001);
/*  48 */         buffer.append("')");
/*  49 */         query.setConnection(session.connection());
/*  50 */         query.setQuerySQL(buffer.toString());
/*     */         
/*  52 */         Vector<?> vector = query.query();
/*  53 */         Iterator<?> iterator = vector.iterator();
/*  54 */         if (iterator.hasNext()) {
/*  55 */           while (iterator.hasNext())
/*     */           {
/*  57 */             HashMap tmp = (HashMap)iterator.next();
/*  58 */             Cz22 cz22 = new Cz22();
/*  59 */             cz22.setAaz223(Long.valueOf(Long.parseLong(tmp.get("aaz223").toString())));
/*  60 */             cz22.setAaa121(tmp.get("aaa121").toString());
/*  61 */             aaa121 = tmp.get("aaa121").toString();
/*  62 */             cz22.setEaz047(null);
/*  63 */             cz22.setAae002(Long.valueOf(Long.parseLong(tmp.get("aae002").toString())));
/*  64 */             aae002 = Long.valueOf(Long.parseLong(tmp.get("aae002").toString()));
/*  65 */             cz22.setAae003(Long.valueOf(Long.parseLong(tmp.get("aae003").toString())));
/*  66 */             cz22.setAac001(Long.valueOf(Long.parseLong(tmp.get("aac001").toString())));
/*  67 */             aac001 = Long.valueOf(Long.parseLong(tmp.get("aac001").toString()));
/*  68 */             cz22.setAaz001(Long.valueOf(Long.parseLong(tmp.get("aaz001").toString())));
/*  69 */             aaz001 = Long.valueOf(Long.parseLong(tmp.get("aaz001").toString()));
/*  70 */             cz22.setAae140(tmp.get("aae140").toString());
/*  71 */             aae140 = tmp.get("aae140").toString();
/*  72 */             cz22.setAae020(Double.valueOf(Double.parseDouble(tmp.get("aae020").toString())));
/*  73 */             cz22.setAae022(Double.valueOf(Double.parseDouble(tmp.get("aae022").toString())));
/*  74 */             cz22.setAae058(Double.valueOf(Double.parseDouble(tmp.get("aae058").toString())));
/*  75 */             cz22.setAae017(tmp.get("aae017").toString());
/*  76 */             cz22.setAae078("0");
/*  77 */             cz22.setAae079(null);
/*  78 */             cz22.setEzd004(ezd004);
/*  79 */             cz22.setEzd001(ezd001);
/*  80 */             session.save(cz22);
/*     */           }
/*     */         
/*     */         }
/*     */       } else {
/*     */         
/*  86 */         CommonQueryBS query = new CommonQueryBS();
/*  87 */         StringBuffer buffer = new StringBuffer();
/*  88 */         buffer.append("select a.aaa121,a.aae002,a.aac001,a.aaz001,b.aae140,b.ead168 aae022,ezd001 from ad11 a, adf3 b where a.ead001 = b.ead001 and a.ead001 = '");
/*  89 */         buffer.append(ead001);
/*  90 */         buffer.append("'");
/*  91 */         query.setConnection(session.connection());
/*  92 */         query.setQuerySQL(buffer.toString());
/*     */         
/*  94 */         Vector<?> vector = query.query();
/*  95 */         Iterator<?> iterator = vector.iterator();
/*  96 */         if (iterator.hasNext()) {
/*  97 */           while (iterator.hasNext()) {
/*     */             
/*  99 */             HashMap tmp = (HashMap)iterator.next();
/* 100 */             Cz22 cz22 = new Cz22();
/* 101 */             cz22.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 102 */             cz22.setAaa121(tmp.get("aaa121").toString());
/* 103 */             cz22.setEaz047(Long.valueOf(1L));
/* 104 */             cz22.setAae002(Long.valueOf(Long.parseLong(tmp.get("aae002").toString())));
/* 105 */             cz22.setAae003(Long.valueOf(Long.parseLong(tmp.get("aae002").toString())));
/* 106 */             cz22.setAac001(Long.valueOf(Long.parseLong(tmp.get("aac001").toString())));
/* 107 */             cz22.setAaz001(Long.valueOf(Long.parseLong(tmp.get("aaz001").toString())));
/* 108 */             cz22.setAae140(tmp.get("aae140").toString());
/* 109 */             cz22.setAae020(Double.valueOf(0.0D));
/* 110 */             cz22.setAae022(Double.valueOf(Double.parseDouble(tmp.get("aae022").toString())));
/* 111 */             cz22.setAae058(Double.valueOf(Double.parseDouble(tmp.get("aae022").toString())));
/* 112 */             cz22.setAae017("0");
/* 113 */             cz22.setAae078("0");
/* 114 */             cz22.setAae079(null);
/* 115 */             cz22.setEzd004(ezd004);
/* 116 */             cz22.setEzd001(ezd001);
/* 117 */             session.save(cz22);
/*     */           } 
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save_shouru_dikou(String aaa121, Long aae002, Long aac001, Long aaz001, String aae140, Double aae020, String ead001, Date ezd004, Long ezd001) throws AppException {
/* 128 */     Cz22 cz22 = new Cz22();
/* 129 */     HBSession session = HBUtil.getHBSession();
/* 130 */     cz22.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 131 */     cz22.setAaa121(aaa121);
/* 132 */     cz22.setEaz047(null);
/* 133 */     cz22.setAae002(aae002);
/* 134 */     cz22.setAae003(aae002);
/* 135 */     cz22.setAac001(aac001);
/* 136 */     cz22.setAaz001(aaz001);
/* 137 */     cz22.setAae140(aae140);
/* 138 */     cz22.setAae020(Double.valueOf(0.0D));
/* 139 */     cz22.setAae022(aae020);
/* 140 */     cz22.setAae058(aae020);
/* 141 */     cz22.setAae017("0");
/* 142 */     cz22.setAae078("0");
/* 143 */     cz22.setAae079(null);
/* 144 */     cz22.setEzd004(ezd004);
/* 145 */     cz22.setEzd001(ezd001);
/*     */     
/* 147 */     session.save(cz22);
/*     */   }
/*     */   
/*     */   public void update_cz22_aaa121(Long ezd001) throws AppException {
/* 151 */     HBSession session = HBUtil.getHBSession();
/* 152 */     CallableStatement proc = null;
/*     */     try {
/* 154 */       proc = session.connection().prepareCall("{ call Sbp_Czjf_Interface_Sty_jx.p_updateaaa121(?,?,?) }");
/* 155 */       proc.setLong(1, ezd001.longValue());
/* 156 */       proc.registerOutParameter(2, 4);
/* 157 */       proc.registerOutParameter(3, 12);
/* 158 */       proc.execute();
/* 159 */       Integer ret = Integer.valueOf(proc.getInt(2));
/* 160 */       String msg = proc.getString(3);
/* 161 */       if (ret.intValue() == -1) {
/* 162 */         throw new AppException(msg);
/*     */       }
/* 164 */     } catch (SQLException e) {
/*     */       
/* 166 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getAaa121(String Aaa121) throws AppException {
/* 172 */     Long aaa121list = Long.valueOf(Long.parseLong(HBUtil.getHBSession().createSQLQuery("select count(1) ts from Cz02 a where SBP_PUBLIC.F_IS_IN(TRIM('" + Aaa121 + "'), A.AAA121) = 1").list().get(0).toString()));
/* 173 */     if (aaa121list.longValue() > 0L) {
/* 174 */       return true;
/*     */     }
/* 176 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\feishuijiekou\bs\FeiShuiBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.qmcbInfoSelect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.qmcbInfoSelect.bs.QmcbInfoSelectDTO;
/*     */ import com.insigma.siis.local.business.qmcbInfoSelect.entity.Qmcb_Trade;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class QmcbInfoSelectBS
/*     */ {
/*     */   public List<QmcbInfoSelectDTO> infoCheck1(String aae135) throws AppException {
/*  17 */     HBSession sess = HBUtil.getHBSession();
/*  18 */     String hql = "from Qmcb_Trade where";
/*  19 */     List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aae135=" + aae135).list();
/*  20 */     List<QmcbInfoSelectDTO> liqis = new ArrayList<QmcbInfoSelectDTO>();
/*  21 */     if (li_ac01.size() > 0) {
/*  22 */       hql = String.valueOf(hql) + "aac001 like _________" + ((Ac01)li_ac01.get(0)).getAac001();
/*  23 */       List<Qmcb_Trade> li = sess.createQuery(hql).list();
/*  24 */       if (li.size() > 0)
/*  25 */         for (int i = 0; i < li.size(); i++) {
/*  26 */           QmcbInfoSelectDTO qid = new QmcbInfoSelectDTO();
/*  27 */           CopyIgnoreProperty.copy(li.get(i), qid);
/*  28 */           qid.setAac003(((Ac01)li_ac01.get(0)).getAac003());
/*  29 */           liqis.add(qid);
/*     */         }  
/*  31 */       return liqis;
/*     */     } 
/*  33 */     return null;
/*     */   }
/*     */   public List<QmcbInfoSelectDTO> infoCheck2(String aae144) throws AppException {
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     Query query = sess.createQuery("from Qmcb_Trade where aae144=:aae144");
/*  38 */     query.setString("aae144", aae144);
/*  39 */     List<Qmcb_Trade> li = query.list();
/*  40 */     List<QmcbInfoSelectDTO> liqis = new ArrayList<QmcbInfoSelectDTO>();
/*  41 */     if (li.size() > 0) {
/*  42 */       for (int i = 0; i < li.size(); i++) {
/*  43 */         QmcbInfoSelectDTO qid = new QmcbInfoSelectDTO();
/*  44 */         String aac001 = ((Qmcb_Trade)li.get(i)).getAac001().substring(9);
/*  45 */         CopyIgnoreProperty.copy(li.get(i), qid);
/*  46 */         List<String> aac003 = sess.createSQLQuery("select aac003 from Ac01 where aac001=" + aac001).list();
/*  47 */         if (aac003.size() > 0) {
/*  48 */           qid.setAac003(aac003.get(0));
/*     */         }
/*  50 */         liqis.add(qid);
/*     */       } 
/*  52 */       return liqis;
/*     */     } 
/*  54 */     return null;
/*     */   }
/*     */   public String dateTrade(String date) {
/*  57 */     return date.replace("-", "");
/*     */   }
/*     */   public List<QmcbInfoSelectDTO> infoCheck3(String aae147b, String aae147e) throws AppException {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     Query query = sess.createQuery("from Qmcb_Trade where aae147 between to_date('" + aae147b + " 00:00:00','yyyy-mm-dd hh24:mi:ss') and to_date('" + aae147e + " 00:00:00','yyyy-mm-dd hh24:mi:ss')");
/*  62 */     List<Qmcb_Trade> li = query.list();
/*  63 */     List<QmcbInfoSelectDTO> liqis = new ArrayList<QmcbInfoSelectDTO>();
/*  64 */     if (li.size() > 0) {
/*  65 */       String[] str = { "6010", "6011", "6111", "6310", "6311", "6312" };
/*  66 */       for (int i = 0; i < li.size(); i++) {
/*  67 */         boolean flag = false;
/*  68 */         for (int j = 0; j < str.length; j++) {
/*  69 */           flag = ((Qmcb_Trade)li.get(i)).getAae145().equals(str[j]);
/*  70 */           if (flag)
/*     */             break; 
/*  72 */         }  QmcbInfoSelectDTO qid = new QmcbInfoSelectDTO();
/*     */         
/*  74 */         CopyIgnoreProperty.copy(li.get(i), qid);
/*  75 */         List<String> aac003 = null;
/*  76 */         if (flag) { String aac001 = ((Qmcb_Trade)li.get(i)).getAac001().substring(9);
/*  77 */           aac003 = sess.createSQLQuery("select aab004 from Ae10 where aaz001=" + aac001).list(); }
/*     */         else
/*  79 */         { String aac001 = "";
/*  80 */           if (((Qmcb_Trade)li.get(i)).getAac001().substring(0, 9).equals("330499101"))
/*  81 */           { aac001 = ((Qmcb_Trade)li.get(i)).getAac001().substring(9);
/*  82 */             aac003 = sess.createSQLQuery("select aac003 from Ac01 where aac001=" + aac001).list(); }
/*  83 */           else { aac001 = ((Qmcb_Trade)li.get(i)).getAac001();
/*  84 */             aac003 = sess.createSQLQuery("select aac003 from Ac01 where aae135='" + aac001 + "'").list(); }
/*     */            }
/*  86 */          if (aac003.size() > 0) {
/*  87 */           qid.setAac003(aac003.get(0));
/*     */         }
/*  89 */         liqis.add(qid);
/*     */       } 
/*  91 */       return liqis;
/*     */     } 
/*  93 */     return null;
/*     */   }
/*     */   public List<QmcbInfoSelectDTO> infoCheck4(String aae150b, String aae150e) throws AppException {
/*  96 */     HBSession sess = HBUtil.getHBSession();
/*  97 */     Query query = sess.createQuery("from Qmcb_Trade where aae147 between :aae150b and :aae150e");
/*  98 */     query.setString("aae150b", dateTrade(aae150b));
/*  99 */     query.setString("aae150e", dateTrade(aae150e));
/* 100 */     List<Qmcb_Trade> li = query.list();
/* 101 */     List<QmcbInfoSelectDTO> liqis = new ArrayList<QmcbInfoSelectDTO>();
/* 102 */     if (li.size() > 0) {
/* 103 */       String[] str = { "6010", "6011", "6111", "6310", "6311", "6312" };
/* 104 */       for (int i = 0; i < li.size(); i++) {
/* 105 */         boolean flag = false;
/* 106 */         for (int j = 0; j < str.length; j++) {
/* 107 */           flag = ((Qmcb_Trade)li.get(i)).getAae145().equals(str[j]);
/* 108 */           if (flag)
/*     */             break; 
/* 110 */         }  QmcbInfoSelectDTO qid = new QmcbInfoSelectDTO();
/*     */         
/* 112 */         CopyIgnoreProperty.copy(li.get(i), qid);
/* 113 */         List<String> aac003 = null;
/* 114 */         if (flag) { String aac001 = ((Qmcb_Trade)li.get(i)).getAac001().substring(9);
/* 115 */           aac003 = sess.createSQLQuery("select aab004 from Ae10 where aaz001=" + aac001).list(); }
/*     */         else
/* 117 */         { String aac001 = "";
/* 118 */           if (((Qmcb_Trade)li.get(i)).getAac001().substring(0, 9).equals("330499101"))
/* 119 */           { aac001 = ((Qmcb_Trade)li.get(i)).getAac001().substring(9);
/* 120 */             aac003 = sess.createSQLQuery("select aac003 from Ac01 where aac001=" + aac001).list(); }
/* 121 */           else { aac001 = ((Qmcb_Trade)li.get(i)).getAac001();
/* 122 */             aac003 = sess.createSQLQuery("select aac003 from Ac01 where aae135='" + aac001 + "'").list(); }
/*     */            }
/* 124 */          if (aac003.size() > 0) {
/* 125 */           qid.setAac003(aac003.get(0));
/*     */         }
/* 127 */         liqis.add(qid);
/*     */       } 
/* 129 */       return liqis;
/*     */     } 
/* 131 */     return null;
/*     */   }
/*     */   public List<QmcbInfoSelectDTO> infoCheck5(String aae145) throws AppException {
/* 134 */     HBSession sess = HBUtil.getHBSession();
/* 135 */     Query query = sess.createQuery("from Qmcb_Trade where aae145=:aae145");
/* 136 */     query.setString("aae145", aae145);
/* 137 */     List<Qmcb_Trade> li = query.list();
/* 138 */     List<QmcbInfoSelectDTO> liqis = new ArrayList<QmcbInfoSelectDTO>();
/* 139 */     if (li.size() > 0) {
/* 140 */       String[] str = { "6010", "6011", "6111", "6310", "6311", "6312" };
/* 141 */       boolean flag = false; int i;
/* 142 */       for (i = 0; i < str.length; i++) {
/* 143 */         flag = aae145.equals(str[i]);
/* 144 */         if (flag)
/*     */           break; 
/* 146 */       }  if (flag) {
/* 147 */         for (i = 0; i < li.size(); i++) {
/* 148 */           QmcbInfoSelectDTO qid = new QmcbInfoSelectDTO();
/* 149 */           String aac001 = ((Qmcb_Trade)li.get(i)).getAac001().substring(9);
/* 150 */           CopyIgnoreProperty.copy(li.get(i), qid);
/* 151 */           List<String> aac003 = sess.createSQLQuery("select aab004 from Ae10 where aaz001=" + aac001).list();
/* 152 */           if (aac003.size() > 0) {
/* 153 */             qid.setAac003(aac003.get(0));
/*     */           }
/* 155 */           liqis.add(qid);
/*     */         } 
/*     */       }
/* 158 */       for (i = 0; i < li.size(); i++) {
/* 159 */         QmcbInfoSelectDTO qid = new QmcbInfoSelectDTO();
/* 160 */         String aac001 = "";
/* 161 */         CopyIgnoreProperty.copy(li.get(i), qid);
/* 162 */         List<String> aac003 = null;
/* 163 */         if (((Qmcb_Trade)li.get(i)).getAac001().substring(0, 9).equals("330499101"))
/* 164 */         { aac001 = ((Qmcb_Trade)li.get(i)).getAac001().substring(9);
/* 165 */           aac003 = sess.createSQLQuery("select aac003 from Ac01 where aac001=" + aac001).list(); }
/* 166 */         else { aac001 = ((Qmcb_Trade)li.get(i)).getAac001();
/* 167 */           aac003 = sess.createSQLQuery("select aac003 from Ac01 where aae135='" + aac001 + "'").list(); }
/* 168 */          if (aac003.size() > 0) {
/* 169 */           qid.setAac003(aac003.get(0));
/*     */         }
/* 171 */         liqis.add(qid);
/*     */       } 
/* 173 */       return liqis;
/*     */     } 
/* 175 */     return null;
/*     */   }
/*     */   public List<QmcbInfoSelectDTO> infoCheck6(String aae145, String aae147b, String aae147e) throws AppException {
/* 178 */     HBSession sess = HBUtil.getHBSession();
/* 179 */     Query query = sess.createQuery("from Qmcb_Trade where aae145=" + aae145 + " and aae147 between to_date('" + aae147b + " 00:00:00','yyyy-mm-dd hh24:mi:ss') and to_date('" + aae147e + " 00:00:00','yyyy-mm-dd hh24:mi:ss')");
/* 180 */     List<Qmcb_Trade> li = query.list();
/* 181 */     List<QmcbInfoSelectDTO> liqis = new ArrayList<QmcbInfoSelectDTO>();
/* 182 */     if (li.size() > 0) {
/* 183 */       String[] str = { "6010", "6011", "6111", "6310", "6311", "6312" };
/* 184 */       boolean flag = false; int i;
/* 185 */       for (i = 0; i < str.length; i++) {
/* 186 */         flag = aae145.equals(str[i]);
/* 187 */         if (flag)
/*     */           break; 
/* 189 */       }  if (flag) {
/* 190 */         for (i = 0; i < li.size(); i++) {
/* 191 */           QmcbInfoSelectDTO qid = new QmcbInfoSelectDTO();
/* 192 */           String aac001 = ((Qmcb_Trade)li.get(i)).getAac001().substring(9);
/* 193 */           CopyIgnoreProperty.copy(li.get(i), qid);
/* 194 */           List<String> aac003 = sess.createSQLQuery("select aab004 from Ae10 where aaz001=" + aac001).list();
/* 195 */           if (aac003.size() > 0) {
/* 196 */             qid.setAac003(aac003.get(0));
/*     */           }
/* 198 */           liqis.add(qid);
/*     */         } 
/*     */       } else {
/* 201 */         for (i = 0; i < li.size(); i++) {
/* 202 */           QmcbInfoSelectDTO qid = new QmcbInfoSelectDTO();
/* 203 */           String aac001 = "";
/* 204 */           CopyIgnoreProperty.copy(li.get(i), qid);
/* 205 */           List<String> aac003 = null;
/* 206 */           if (((Qmcb_Trade)li.get(i)).getAac001().substring(0, 9).equals("330499101"))
/* 207 */           { aac001 = ((Qmcb_Trade)li.get(i)).getAac001().substring(9);
/* 208 */             aac003 = sess.createSQLQuery("select aac003 from Ac01 where aac001=" + aac001).list(); }
/* 209 */           else { aac001 = ((Qmcb_Trade)li.get(i)).getAac001();
/* 210 */             aac003 = sess.createSQLQuery("select aac003 from Ac01 where aae135='" + aac001 + "'").list(); }
/* 211 */            if (aac003.size() > 0) {
/* 212 */             qid.setAac003(aac003.get(0));
/*     */           }
/* 214 */           liqis.add(qid);
/*     */         } 
/* 216 */       }  return liqis;
/*     */     } 
/* 218 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\qmcbInfoSelect\bs\QmcbInfoSelectBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

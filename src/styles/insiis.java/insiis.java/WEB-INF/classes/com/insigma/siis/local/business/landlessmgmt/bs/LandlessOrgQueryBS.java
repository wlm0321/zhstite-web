/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.OrgInfoDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class LandlessOrgQueryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(String eab009) throws AppException {
/*  29 */     HBSession session = HBUtil.getHBSession();
/*  30 */     CommonQueryBS query = new CommonQueryBS();
/*  31 */     query.setConnection(session.connection());
/*  32 */     String sql = "select b.aaz001,b.aae044 from ab01 a, ae10 b, ab03 c where a.aaz001=b.aaz001 and a.aab019 in ('98','99')  and c.aaz001=b.aaz001 and c.aaz312='EAB009' and c.aaz313='" + 
/*  33 */       eab009 + "'";
/*  34 */     query.setQuerySQL(sql);
/*  35 */     Vector<?> vector = query.query();
/*  36 */     Iterator<?> iterator = vector.iterator();
/*  37 */     List<KeyAndValueDTO<Long, String>> companylst = new LinkedList<KeyAndValueDTO<Long, String>>();
/*  38 */     if (iterator.hasNext()) {
/*  39 */       while (iterator.hasNext()) {
/*  40 */         KeyAndValueDTO<Long, String> companydto = new KeyAndValueDTO();
/*  41 */         HashMap tmp = (HashMap)iterator.next();
/*  42 */         companydto.setKey(Long.valueOf(tmp.get("aaz001").toString()));
/*  43 */         companydto.setValue(tmp.get("aae044").toString());
/*  44 */         companylst.add(companydto);
/*     */       } 
/*     */     }
/*  47 */     return companylst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgInfoDTO getOrgBasic(Long aaz001) throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  60 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, aaz001);
/*  61 */     if (ab01 == null) {
/*  62 */       throw new AppException("鏈壘鍒拌鍗曚綅淇℃伅");
/*     */     }
/*  64 */     OrgInfoDTO orgDTO = new OrgInfoDTO();
/*  65 */     orgDTO.setAaz001(aaz001);
/*     */     
/*  67 */     Ae10 ae10 = (Ae10)sess.load(Ae10.class, aaz001);
/*  68 */     if (ae10 == null) {
/*  69 */       throw new AppException("鏈壘鍒拌鍗曚綅淇℃伅");
/*     */     }
/*  71 */     orgDTO.setAae004(ae10.getAae004());
/*  72 */     orgDTO.setAae005(ae10.getAae005());
/*     */     
/*  74 */     orgDTO.setAae045(ae10.getAae045());
/*     */     
/*  76 */     Query query = sess.createQuery("select a.aae041 from Ab02 a where a.aaz001=:aaz001 and a.aae140 in ('13','15')");
/*  77 */     query.setLong("aaz001", aaz001.longValue());
/*  78 */     List<Long> list = query.list();
/*  79 */     if (list.size() > 0) {
/*  80 */       orgDTO.setAae041(Long.valueOf(((Long)list.get(0)).toString()));
/*     */     }
/*     */     
/*  83 */     return orgDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgInfoDTO getNum(Long aaz001, String aae140) throws AppException {
/*  94 */     HBSession sess = HBUtil.getHBSession();
/*  95 */     Query query1 = sess.createQuery("select count(a.aac001) from Ac02 a, Ac20 b where a.aae140=:aae140 and a.aaz159=b.aaz159 and b.aaz001=:aaz001 and a.eac070='0' and a.aac008='1'");
/*     */     
/*  97 */     query1.setString("aae140", aae140);
/*  98 */     query1.setLong("aaz001", aaz001.longValue());
/*  99 */     OrgInfoDTO orgDTO = new OrgInfoDTO();
/* 100 */     orgDTO.setNum1(Long.valueOf(query1.list().get(0).toString()));
/*     */     
/* 102 */     Query query2 = sess.createQuery("select count(a.id.aac001) from Ac60 a where a.id.eae003=:eae003 and a.aaz001=:aaz001 and a.aae116='0'");
/*     */     
/* 104 */     query2.setString("eae003", aae140);
/* 105 */     query2.setLong("aaz001", aaz001.longValue());
/* 106 */     orgDTO.setNum2(Long.valueOf(query2.list().get(0).toString()));
/*     */     
/* 108 */     Query query3 = sess.createQuery("select count(a.aac001) from Ac02 a, Ac20 b where a.aae140=:aae140 and a.aaz159=b.aaz159 and b.aaz001=:aaz001");
/*     */     
/* 110 */     query3.setString("aae140", aae140);
/* 111 */     query3.setLong("aaz001", aaz001.longValue());
/* 112 */     orgDTO.setNum3(Long.valueOf(query3.list().get(0).toString()));
/*     */     
/* 114 */     Query query4 = sess.createQuery("select count(a.aac001) from Ac02 a, Ac20 b where a.aae140=:aae140 and a.aaz159=b.aaz159 and b.aaz001=:aaz001 and a.eac070='0' and a.aac008='4'");
/*     */     
/* 116 */     query4.setString("aae140", aae140);
/* 117 */     query4.setLong("aaz001", aaz001.longValue());
/* 118 */     orgDTO.setNum4(Long.valueOf(query4.list().get(0).toString()));
/*     */     
/* 120 */     Query query5 = sess.createQuery("select count(a.id.aac001) from Ac60 a where a.id.eae003=:eae003 and a.aaz001=:aaz001 and a.aae116='1'");
/*     */     
/* 122 */     query5.setString("eae003", aae140);
/* 123 */     query5.setLong("aaz001", aaz001.longValue());
/* 124 */     orgDTO.setNum5(Long.valueOf(query5.list().get(0).toString()));
/*     */     
/* 126 */     Query query6 = sess.createQuery("select count(a.id.aac001) from Ac60 a where a.id.eae003=:eae003 and a.aaz001=:aaz001 and a.aae116='2'");
/*     */     
/* 128 */     query6.setString("eae003", aae140);
/* 129 */     query6.setLong("aaz001", aaz001.longValue());
/* 130 */     orgDTO.setNum6(Long.valueOf(query6.list().get(0).toString()));
/* 131 */     return orgDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\LandlessOrgQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

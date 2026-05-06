/*     */ package WEB.com.insigma.siis.local.common.BankAccount;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab52;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class BankAccountPublic
/*     */ {
/*     */   public static BankAccountDTO takeBindingBankCard(Long aac001) throws AppException {
/*  34 */     BankAccountDTO dto = new BankAccountDTO();
/*  35 */     String sql_kc54 = "select aae008 ,aae010,eaz049,aae009  from kc54 where aac001='" + aac001 + "'" + 
/*  36 */       " and (aae145='11' or aae145 ='51')and eaz050='1' and aae100='1'";
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     SQLQuery sQLQuery = sess.createSQLQuery(sql_kc54);
/*  39 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/*  40 */     if (ite.hasNext()) {
/*     */       
/*  42 */       Object[] obj = ite.next();
/*  43 */       if (obj[0] != null && !obj[0].equals("")) {
/*     */         
/*  45 */         dto.setAae008(obj[0].toString());
/*  46 */         dto.setAae010(obj[1].toString());
/*  47 */         if (obj[2] != null)
/*     */         {
/*  49 */           dto.setEaz049(obj[2].toString());
/*     */         }
/*  51 */         dto.setAae009(obj[3].toString());
/*     */       } 
/*  53 */       return dto;
/*     */     } 
/*     */ 
/*     */     
/*  57 */     return null;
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
/*     */   public static BankAccountDTO getReciAcc(String aae136) {
/*  69 */     BankAccountDTO dto = new BankAccountDTO();
/*  70 */     HBSession sess = HBUtil.getHBSession();
/*  71 */     List<Kc54> list_kc54 = sess.createQuery("select a from Kc54 a,Ac01 b where a.aac001=b.aac001 and a.eaz050='1' and a.aae100='1' and b.aae135=:aae136 order by a.eke100 desc")
/*  72 */       .setString("aae136", aae136).list();
/*  73 */     if (list_kc54.size() > 0) {
/*     */       
/*  75 */       dto.setAae008(((Kc54)list_kc54.get(0)).getAae008());
/*  76 */       dto.setAae009(((Kc54)list_kc54.get(0)).getAae009());
/*  77 */       dto.setAae010(((Kc54)list_kc54.get(0)).getAae010());
/*  78 */       dto.setEaz049(((Kc54)list_kc54.get(0)).getEaz049());
/*     */     } else {
/*  80 */       List<Ac60> list_ac60 = sess.createQuery("select a from Ac60 a,Ac01 b where a.id.aac001=b.aac001 and a.id.eae003='10' and b.aae135=:aae136 ")
/*  81 */         .setString("aae136", aae136).list();
/*  82 */       if (list_ac60.size() > 0) {
/*     */         
/*  84 */         dto.setAae008(((Ac60)list_ac60.get(0)).getAae008());
/*  85 */         dto.setAae009(((Ac60)list_ac60.get(0)).getAae009());
/*  86 */         dto.setAae010(((Ac60)list_ac60.get(0)).getAae010());
/*     */       } 
/*     */     } 
/*  89 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  98 */     HBSession sess = HBUtil.getHBSession();
/*  99 */     BankAccountDTO dto = new BankAccountDTO();
/* 100 */     List<Ac01> list_ac01 = sess.createQuery("from Ac01 a where a.aae135=:aae135").setString("aae135", aae136).list();
/*     */     
/* 102 */     Long aac001 = Long.valueOf(0L);
/* 103 */     if (list_ac01.size() > 0)
/*     */     {
/* 105 */       aac001 = ((Ac01)list_ac01.get(0)).getAac001();
/*     */     }
/* 107 */     List<Kc54> list_ac11 = sess.createQuery("from Kc54 a where a.aac001=:aac001 and a.eaz050='1' and a.aae100='1' order by eke100 desc").setLong("aac001", aac001.longValue()).list();
/* 108 */     if (list_ac11.size() > 0) {
/*     */       
/* 110 */       dto.setAae008(((Kc54)list_ac11.get(0)).getAae008());
/* 111 */       dto.setAae009(((Kc54)list_ac11.get(0)).getAae009());
/* 112 */       dto.setAae010(((Kc54)list_ac11.get(0)).getAae010());
/* 113 */       if (((Kc54)list_ac11.get(0)).getEaz049() == "" || ((Kc54)list_ac11.get(0)).getEaz049() == null) {
/*     */         
/* 115 */         List<Ab52> list_aa10 = sess.createQuery("from Ab52 a where a.aaa100='1' and a.aae008=:aae008")
/* 116 */           .setString("aae008", ((Kc54)list_ac11.get(0)).getAae008()).list();
/* 117 */         if (list_aa10.size() > 0)
/*     */         {
/* 119 */           dto.setEaz049(((Ab52)list_aa10.get(0)).getEaz073());
/*     */         }
/*     */       }
/*     */       else {
/*     */         
/* 124 */         dto.setEaz049(((Kc54)list_ac11.get(0)).getEaz049());
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 129 */     String sql = " select mobile_no  from sb_qzsr_card_mobile a where  a.clbz = '1' and a.cert_no ='" + aae136 + "' ";
/* 130 */     CommonQueryBS query = new CommonQueryBS();
/* 131 */     query.setConnection(sess.connection());
/* 132 */     query.setQuerySQL(sql.toString());
/* 133 */     Vector<?> vector = query.query();
/* 134 */     Iterator<?> iterator = vector.iterator();
/* 135 */     if (iterator.hasNext()) {
/* 136 */       while (iterator.hasNext()) {
/* 137 */         HashMap tmp = (HashMap)iterator.next();
/* 138 */         dto.setAae005(tmp.get("mobile_no").toString());
/*     */       } 
/*     */     }
/* 141 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\BankAccount\BankAccountPublic.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

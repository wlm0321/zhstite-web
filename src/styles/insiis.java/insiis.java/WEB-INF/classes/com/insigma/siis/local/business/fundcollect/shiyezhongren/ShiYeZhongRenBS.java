/*     */ package WEB.com.insigma.siis.local.business.fundcollect.shiyezhongren;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic02_syzr;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43_Temp_Test;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ica5;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ica5_syzr;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.fundcollection.shiyezhongren.ShiYeZhongRenFrom;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ShiYeZhongRenBS
/*     */ {
/*     */   public List<Ac20> getAc20(Long aac001, String aae140) {
/*  30 */     HBSession sess = HBUtil.getHBSession();
/*  31 */     String hql = "from Ac20 where  aac001=" + aac001;
/*  32 */     if (aae140 != null && !aae140.equals("") && !aae140.equals("null")) {
/*  33 */       hql = String.valueOf(hql) + " and aae140='" + aae140 + "'";
/*     */     }
/*  35 */     List<Ac20> li_ac20 = sess.createQuery(hql).list();
/*  36 */     return li_ac20;
/*     */   }
/*     */   public void save(ShiYeZhongRenFrom from) throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  47 */     List<Ac43_Temp_Test> li_ac43 = DateFactory.JsonOne(Ac43_Temp_Test.class, from.getGridData(), null);
/*  48 */     String aab001 = "";
/*  49 */     Long aaz001 = null;
/*  50 */     for (int i = 0; i < li_ac43.size(); i++) {
/*  51 */       if (aab001 != null && ((Ac43_Temp_Test)li_ac43.get(i)).getAab001() != null && (
/*  52 */         !((Ac43_Temp_Test)li_ac43.get(i)).getAab001().equals(aab001) || (
/*  53 */         (Ac43_Temp_Test)li_ac43.get(i)).getAaz001() == null || ((Ac43_Temp_Test)li_ac43.get(i)).getAaz001().longValue() - 0L == 0L)) {
/*  54 */         List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aab001='" + ((Ac43_Temp_Test)li_ac43.get(i)).getAab001() + "'").list();
/*  55 */         if (li_ab01.size() != 1) {
/*  56 */           throw new AppException("濉啓鐨勫崟浣嶇紪鐮佹湁闂");
/*     */         }
/*  58 */         ((Ac43_Temp_Test)li_ac43.get(i)).setAaz001(((Ab01)li_ab01.get(0)).getAaz001());
/*  59 */         aab001 = ((Ac43_Temp_Test)li_ac43.get(i)).getAab001();
/*  60 */         aaz001 = ((Ab01)li_ab01.get(0)).getAaz001();
/*  61 */       } else if (aab001 != null && ((Ac43_Temp_Test)li_ac43.get(i)).getAab001() != null && ((
/*  62 */         (Ac43_Temp_Test)li_ac43.get(i)).getAab001().equals(aab001) || (
/*  63 */         (Ac43_Temp_Test)li_ac43.get(i)).getAaz001() == null || ((Ac43_Temp_Test)li_ac43.get(i)).getAaz001().longValue() - 0L == 0L)) {
/*  64 */         ((Ac43_Temp_Test)li_ac43.get(i)).setAaz001(aaz001);
/*  65 */         aab001 = ((Ac43_Temp_Test)li_ac43.get(i)).getAab001();
/*     */       }
/*  67 */       else if (aab001 == null && ((Ac43_Temp_Test)li_ac43.get(i)).getAab001() != null) {
/*  68 */         List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aab001='" + ((Ac43_Temp_Test)li_ac43.get(i)).getAab001() + "'").list();
/*  69 */         if (li_ab01.size() == 1) {
/*  70 */           ((Ac43_Temp_Test)li_ac43.get(i)).setAaz001(((Ab01)li_ab01.get(0)).getAaz001());
/*  71 */           aab001 = ((Ac43_Temp_Test)li_ac43.get(i)).getAab001();
/*  72 */           aaz001 = ((Ab01)li_ab01.get(0)).getAaz001();
/*     */         }
/*  74 */         else if (((Ac43_Temp_Test)li_ac43.get(i)).getAaz001() == null || ((Ac43_Temp_Test)li_ac43.get(i)).getAaz001().longValue() - 0L == 0L) {
/*  75 */           throw new AppException("濉啓鐨勫崟浣嶇紪鐮佹湁闂");
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/*  80 */         ((Ac43_Temp_Test)li_ac43.get(i)).setAaz001(((Ab01)li_ab01.get(0)).getAaz001());
/*  81 */         aab001 = ((Ac43_Temp_Test)li_ac43.get(i)).getAab001();
/*  82 */         aaz001 = ((Ab01)li_ab01.get(0)).getAaz001();
/*     */       } 
/*  84 */       if (((Ac43_Temp_Test)li_ac43.get(i)).getAaz001() == null || ((Ac43_Temp_Test)li_ac43.get(i)).getAaz001().longValue() - 0L == 0L) {
/*  85 */         throw new AppException("璇峰～鍐欑殑鍗曚綅缂栫爜");
/*     */       }
/*  87 */       ((Ac43_Temp_Test)li_ac43.get(i)).setAaz308(BusinessLogBS.initializeBusEvent(from.getAaz002(), "ac43sy"));
/*  88 */       ((Ac43_Temp_Test)li_ac43.get(i)).setAaz002(from.getAaz002());
/*  89 */       ((Ac43_Temp_Test)li_ac43.get(i)).setFlag(Long.valueOf(1L));
/*  90 */       sess.save(li_ac43.get(i));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  96 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  98 */     List<Ac43_Temp_Test> li_ac43 = sess.createQuery("from Ac43_Temp_Test where flag='1' and aaz002=" + aaz002).list();
/*  99 */     List<Ac43> li = sess.createQuery("from Ac43 where aae140 in('10','11') and aae017='0' and aac001=" + ((Ac43_Temp_Test)li_ac43.get(0)).getAac001()).list();
/* 100 */     for (int i = 0; i < li.size(); i++) {
/* 101 */       Ac43_Temp_Test ac43_syzr = new Ac43_Temp_Test();
/* 102 */       CopyIgnoreProperty.copy(li.get(i), ac43_syzr);
/* 103 */       ac43_syzr.setAaz308(BusinessLogBS.initializeBusEvent(aaz002, "ac43sy"));
/* 104 */       ac43_syzr.setAaz002(aaz002);
/* 105 */       ac43_syzr.setFlag(Long.valueOf(0L));
/* 106 */       sess.save(ac43_syzr);
/* 107 */       sess.delete(li.get(i));
/*     */     } 
/* 109 */     Long eaz058 = Long.valueOf(Long.parseLong((new StringBuilder(String.valueOf(HBUtil.getSequence("SQ_EAZ058")))).toString()));
/* 110 */     for (int j = 0; j < li_ac43.size(); j++) {
/* 111 */       ((Ac43_Temp_Test)li_ac43.get(j)).setAaz223(Long.valueOf(Long.parseLong((new StringBuilder(String.valueOf(HBUtil.getSequence("SQ_AAZ223")))).toString())));
/* 112 */       ((Ac43_Temp_Test)li_ac43.get(j)).setEaz058(eaz058);
/* 113 */       Ac43 ac43 = new Ac43();
/* 114 */       CopyIgnoreProperty.copy(li_ac43.get(j), ac43);
/* 115 */       sess.save(ac43);
/*     */     } 
/* 117 */     List<Ica5> li_ica5 = sess.createQuery("from Ica5 where aac001=" + ((Ac43_Temp_Test)li_ac43.get(0)).getAac001()).list();
/* 118 */     for (int k = 0; k < li_ica5.size(); k++) {
/* 119 */       Ica5_syzr ica5_syzr = new Ica5_syzr();
/* 120 */       CopyIgnoreProperty.copy(li_ica5.get(k), ica5_syzr);
/* 121 */       sess.save(ica5_syzr);
/* 122 */       sess.delete(li_ica5.get(k));
/*     */     } 
/* 124 */     List<Ic02> li_ic02 = sess.createQuery("from Ic02 where aaa119 in('10','11') and aac001=" + ((Ac43_Temp_Test)li_ac43.get(0)).getAac001()).list();
/* 125 */     for (int m = 0; m < li_ic02.size(); m++) {
/* 126 */       Ic02_syzr ic02_syzr = new Ic02_syzr();
/* 127 */       CopyIgnoreProperty.copy(li_ic02.get(m), ic02_syzr);
/* 128 */       ic02_syzr.setAaz308(BusinessLogBS.initializeBusEvent(aaz002, "ic02sy"));
/* 129 */       sess.save(ic02_syzr);
/* 130 */       ((Ic02)li_ic02.get(m)).setEac040("1");
/* 131 */       sess.update(li_ic02.get(m));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\shiyezhongren\ShiYeZhongRenBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.comm.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInsurancesDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InterFaceInsuranceRelation;
/*     */ import com.insigma.siis.local.business.common.entity.Ea32;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InsuranceRelations
/*     */   implements InterFaceInsuranceRelation
/*     */ {
/*     */   public void Relation(Long aaz001, Long aac001, List<PersonInsurancesDTO> list, String eac066) throws AppException {
/*  24 */     HBSession session = HBUtil.getHBSession();
/*  25 */     Set<String> set = new HashSet<String>();
/*  26 */     Query query = session.createQuery("from Ac20 where aac001 = :aac001 and aac031 in ('1','2')");
/*  27 */     query.setLong("aac001", aac001.longValue());
/*  28 */     List<Ac20> list_ac20 = query.list();
/*  29 */     query = session.createQuery("from Ac25 where aac001 = :aac001 and aae140 like '2%' and aac031 in ('1','2') ");
/*  30 */     query.setLong("aac001", aac001.longValue());
/*  31 */     List<Ac25> list_ac25 = query.list();
/*  32 */     if (list != null && !list.isEmpty()) {
/*  33 */       int i; for (i = 0; i < list.size(); i++) {
/*  34 */         if (set.contains(((PersonInsurancesDTO)list.get(i)).getAae140()))
/*  35 */           throw new AppException(String.valueOf(CodeManager.getValueByCode("AAE140", ((PersonInsurancesDTO)list.get(i)).getAae140())) + "宸插嬀閫夊涓?"); 
/*  36 */         set.add(((PersonInsurancesDTO)list.get(i)).getAae140());
/*     */       } 
/*  38 */       for (i = 0; i < list.size(); i++) {
/*  39 */         checkAc20(aaz001, ((PersonInsurancesDTO)list.get(i)).getAae140(), list_ac20, set);
/*  40 */         if (((PersonInsurancesDTO)list.get(i)).getAae140().startsWith("2"))
/*  41 */           checkAc25(aaz001, ((PersonInsurancesDTO)list.get(i)).getAae140(), list_ac25, set); 
/*     */       } 
/*  43 */       Relation(set, getEa32(eac066));
/*     */     } 
/*     */   }
/*     */   
/*     */   private void checkAc20(Long aaz001, String aae140, List<Ac20> list, Set<String> set) throws AppException {
/*  48 */     if (list == null || list.isEmpty())
/*     */       return; 
/*  50 */     for (int i = 0; i < list.size(); i++) {
/*  51 */       if (((Ac20)list.get(i)).getAae140().equals(aae140) && !"30".equals(aae140))
/*  52 */         throw new AppException(String.valueOf(CodeManager.getValueByCode("AAE140", aae140)) + "宸插弬淇濈即璐?"); 
/*  53 */       if ("30".equals(aae140) && ((Ac20)list.get(i)).getAae140().equals(aae140) && aaz001.intValue() == ((Ac20)list.get(i)).getAaz001().intValue())
/*  54 */         throw new AppException(String.valueOf(CodeManager.getValueByCode("AAE140", aae140)) + "宸插湪鏈崟浣嶅弬淇濈即璐?"); 
/*  55 */       if (!set.contains(((Ac20)list.get(i)).getAae140()))
/*  56 */         set.add(((Ac20)list.get(i)).getAae140()); 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void checkAc25(Long aaz001, String aae140, List<Ac25> list, Set<String> set) throws AppException {
/*  61 */     if (list == null || list.isEmpty())
/*     */       return; 
/*  63 */     for (int i = 0; i < list.size(); i++) {
/*  64 */       if (!set.contains(((Ac25)list.get(i)).getAae140()))
/*  65 */         set.add(((Ac25)list.get(i)).getAae140()); 
/*  66 */       if (((Ac25)list.get(i)).getAae140().equals(aae140))
/*  67 */         throw new AppException("璇ヤ汉鍛樺凡鍙備繚鐩寸" + CodeManager.getValueByCode("AAE140", aae140)); 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void Relation(Set<String> set, List<? extends Ea32> list) throws AppException {
/*  72 */     if (list == null || list.size() <= 0)
/*     */       return; 
/*  74 */     for (int i = 0; i < list.size(); i++) {
/*  75 */       Ea32 ea32 = list.get(i);
/*  76 */       if (set.contains(ea32.getEaz126()))
/*     */       {
/*  78 */         switch (Integer.valueOf(ea32.getEaz128()).intValue()) {
/*     */           case 1:
/*     */           case 3:
/*  81 */             if (!set.contains(ea32.getEaz127()))
/*  82 */               throw new AppException("鍙備繚浜? + CodeManager.getValueByCode("AAE140", ea32.getEaz126()) + 
/*  83 */                   "闄╃锛屽繀椤诲弬淇? + CodeManager.getValueByCode("AAE140", ea32.getEaz127()) + "闄╃锛?); 
/*     */             break;
/*     */           case 2:
/*  86 */             if (set.contains(ea32.getEaz127()))
/*  87 */               throw new AppException("鍙備繚浜? + CodeManager.getValueByCode("AAE140", ea32.getEaz126()) + 
/*  88 */                   "闄╃锛屼笉鑳藉悓鏃跺弬淇? + CodeManager.getValueByCode("AAE140", ea32.getEaz127()) + "闄╃锛?); 
/*     */             break;
/*     */           default:
/*  91 */             throw new AppException("鏃犳闄╃鍏崇郴绫诲瀷锛? + ea32.getEaz128());
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private final List<Ea32> getEa32(String eac066) throws AppException {
/*  98 */     HBSession session = HBUtil.getHBSession();
/*  99 */     Query query = session.createQuery("from Ea32 where eac066 =:eac066");
/* 100 */     query.setString("eac066", eac066);
/* 101 */     List<Ea32> list_ea32 = query.list();
/* 102 */     return list_ea32;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\comm\bs\InsuranceRelations.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

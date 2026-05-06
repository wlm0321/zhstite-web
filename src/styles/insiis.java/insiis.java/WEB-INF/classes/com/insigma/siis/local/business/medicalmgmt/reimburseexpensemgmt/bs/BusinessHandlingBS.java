/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kc55;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc01;
/*     */ import com.insigma.siis.local.module.medicalmgmt.businesshandling.BusinessHandlingDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BusinessHandlingBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void delInfo(Long ekc001) throws AppException {
/*  21 */     HBSession sess = HBUtil.getHBSession();
/*  22 */     Kc01 kc01 = (Kc01)sess.get(Kc01.class, ekc001);
/*  23 */     sess.delete(kc01);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(BusinessHandlingDTO dto) throws Exception {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     Kc01 kc01 = new Kc01();
/*  33 */     CopyEventBeanExtends.copy(dto, kc01);
/*  34 */     Long ekc001 = kc01.getEkc001();
/*     */     
/*  36 */     if (ekc001 != null && ekc001.longValue() != 0L) {
/*  37 */       Kc01 kc01pd = (Kc01)sess.get(Kc01.class, Long.valueOf(Math.abs(ekc001.longValue())));
/*  38 */       List<?> list = sess.createQuery("from Kci2 where aac001=" + kc01.getAac001() + " and ekc001=" + kc01pd.getEkc001()).list();
/*  39 */       String hql = "from Kc25 a,Kc29 b where b.aaz217=a.aaz217 and a.aka077='0'  and a.aac001=" + 
/*  40 */         kc01.getAac001() + " and b.ekc001=" + kc01pd.getEkc001() + " and a.aaz107=" + kc01pd.getAaz107() + 
/*  41 */         " and a.ake010>=" + DateUtil.dateToCompactString(kc01pd.getAae036());
/*     */       
/*  43 */       List<?> list1 = sess.createQuery(hql).list();
/*  44 */       if (list.size() > 0 || list1.size() > 0) {
/*  45 */         throw new AppException("鍙楃悊鍗曞凡琚娇鐢紝涓嶅厑璁歌皟鏁存垨鍒犻櫎锛?);
/*     */       }
/*     */     } 
/*  48 */     if (ekc001.longValue() >= 0L) {
/*  49 */       if (ekc001.longValue() == 0L) {
/*  50 */         ekc001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC001")));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  56 */         String sql = "From Kc51 Where Aac001 = " + kc01.getAac001() + " And Aae030 <= " + DateUtil.sysDateToNum().toString() + " And " + DateUtil.sysDateToNum().toString() + " <= nvl(Aae031, '99999999') and aae100 = 1 order by aae140";
/*  57 */         Query queryKc51 = sess.createQuery(sql);
/*  58 */         List<Kc51> kc51List = queryKc51.list();
/*  59 */         if (kc51List.size() > 0) {
/*  60 */           kc01.setAae140(((Kc51)kc51List.get(0)).getAae140());
/*  61 */           kc01.setEae020(((Kc51)kc51List.get(0)).getEae020());
/*     */         } else {
/*  63 */           kc01.setAae140("25");
/*  64 */           kc01.setEae020("25");
/*     */         } 
/*     */         
/*  67 */         String aae001 = DateUtil.sysDateToNum().toString().substring(0, 4);
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */         
/*  74 */         delInfo(ekc001);
/*     */       } 
/*  76 */       kc01.setEkc001(ekc001);
/*  77 */       kc01.setAae100("1");
/*  78 */       kc01.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  79 */       kc01.setAae036(HBUtil.getSysdate());
/*  80 */       kc01.setAae016("1");
/*  81 */       kc01.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  82 */       kc01.setAae015(HBUtil.getSysdate());
/*  83 */       kc01.setEae007(Long.valueOf(Long.parseLong(dto.getEae007())));
/*  84 */       kc01.setEae008(Long.valueOf(Long.parseLong(dto.getEae008())));
/*  85 */       kc01.setEae009(dto.getEae009());
/*  86 */       sess.save(kc01);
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
/*     */     }
/* 213 */     else if (ekc001.longValue() < 0L) {
/* 214 */       ekc001 = Long.valueOf(ekc001.longValue() * -1L);
/* 215 */       kc01 = (Kc01)sess.get(Kc01.class, ekc001);
/* 216 */       kc01.setAae100("0");
/* 217 */       kc01.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 218 */       kc01.setAae015(HBUtil.getSysdate());
/* 219 */       sess.update(kc01);
/*     */     } 
/* 221 */     return ekc001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveKc55(BusinessHandlingDTO dto) throws AppException {
/* 228 */     HBSession sess = HBUtil.getHBSession();
/* 229 */     Query query = sess.createQuery("from Kc55 where aac001=:aac001");
/* 230 */     query.setLong("aac001", dto.getAac001().longValue());
/* 231 */     List<Kc55> listKc55 = query.list();
/* 232 */     if (listKc55.size() > 0) {
/* 233 */       if (dto.getEac101() != null && !"".equals(dto.getEac101())) {
/* 234 */         if (((Kc55)listKc55.get(0)).getEac101() == null || "".equals(((Kc55)listKc55.get(0)).getEac101())) {
/* 235 */           ((Kc55)listKc55.get(0)).setEac101(dto.getEac101());
/* 236 */         } else if (!((Kc55)listKc55.get(0)).getEac101().equals(dto.getEac101())) {
/* 237 */           ((Kc55)listKc55.get(0)).setEac101(dto.getEac101());
/*     */         } 
/*     */       }
/* 240 */       if (dto.getAae0142() != null && !"".equals(dto.getAae0142())) {
/* 241 */         if (((Kc55)listKc55.get(0)).getAae014() == null || "".equals(((Kc55)listKc55.get(0)).getAae014())) {
/* 242 */           ((Kc55)listKc55.get(0)).setAae014(dto.getAae0142());
/* 243 */         } else if (!((Kc55)listKc55.get(0)).getAae014().equals(dto.getAae0142())) {
/* 244 */           ((Kc55)listKc55.get(0)).setAae014(dto.getAae0142());
/*     */         } 
/*     */       }
/* 247 */       sess.update(listKc55.get(0));
/*     */     } else {
/* 249 */       Kc55 kc55 = new Kc55();
/* 250 */       kc55.setEkz041(Long.valueOf(HBUtil.getSequence("SQ_EKZ041")));
/* 251 */       if (dto.getEac101() != null && !"".equals(dto.getEac101())) {
/* 252 */         kc55.setEac101(dto.getEac101());
/*     */       }
/* 254 */       if (dto.getAae0142() != null && !"".equals(dto.getAae0142())) {
/* 255 */         kc55.setAae014(dto.getAae0142());
/*     */       }
/* 257 */       if ((dto.getEac101() != null && !"".equals(dto.getEac101())) || (dto.getAae0142() != null && !"".equals(dto.getAae0142()))) {
/* 258 */         kc55.setAac001(dto.getAac001());
/* 259 */         sess.save(kc55);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\BusinessHandlingBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

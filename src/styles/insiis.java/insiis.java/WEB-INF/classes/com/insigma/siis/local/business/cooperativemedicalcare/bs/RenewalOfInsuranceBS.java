/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLSaveDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn3;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RenewalOfInsuranceBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(HZYLSaveDTO dto) throws AppException {
/*  33 */     HBSession sess = HBUtil.getHBSession();
/*  34 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  35 */     Long aaz308 = null;
/*     */     try {
/*  37 */       aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "AC22");
/*  38 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  43 */     Long aaz289 = null;
/*  44 */     Query queryAb01 = sess.createQuery("from Ab01 a where a.aaz001=:aaz001 and a.eab014='9'");
/*  45 */     queryAb01.setLong("aaz001", dto.getAaz001().longValue());
/*  46 */     if (queryAb01.list().size() > 0) {
/*  47 */       Query queryAb02 = sess.createQuery("from Ab02 a where a.aaz001=:aaz001");
/*  48 */       queryAb02.setLong("aaz001", dto.getAaz001().longValue());
/*  49 */       List<Ab02> ab02List = queryAb02.list();
/*  50 */       if (ab02List.size() > 0) {
/*  51 */         aaz289 = ((Ab02)ab02List.get(0)).getAaz289();
/*     */       } else {
/*  53 */         throw new AppException("鏃犳硶鑾峰彇璇ュ崟浣嶇殑鍙備繚淇℃伅");
/*     */       } 
/*     */     } else {
/*  56 */       throw new AppException("璇ュ崟浣嶄笉鏄悎淇濆崟浣?);
/*     */     } 
/*     */ 
/*     */     
/*  60 */     Query queryAc20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='25' and a.aac031='1' ");
/*  61 */     queryAc20.setLong("aac001", dto.getAac001().longValue());
/*  62 */     List<Ac20> ac20List = queryAc20.list();
/*  63 */     if (ac20List.size() > 0) {
/*  64 */       Ea31 ea31 = new Ea31();
/*  65 */       CopyIgnoreProperty.copy(ac20List.get(0), ea31);
/*  66 */       ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/*  67 */       SysCal syscal = new SysCal();
/*  68 */       ea31.setAae031(syscal.getOpym());
/*  69 */       sess.save(ea31);
/*     */       
/*  71 */       Ac22 ac22 = new Ac22();
/*  72 */       CopyIgnoreProperty.copy(ac20List.get(0), ac22);
/*  73 */       ac22.setAaz308(aaz308);
/*  74 */       ac22.setAaz001(dto.getAaz001());
/*  75 */       ac22.setAaz289(aaz289);
/*  76 */       ac22.setAae011(name);
/*  77 */       ac22.setAae036(HBUtil.getSysdate());
/*  78 */       ac22.setAac050("02");
/*  79 */       sess.save(ac22);
/*     */       
/*  81 */       sess.delete(ac20List.get(0));
/*     */       
/*  83 */       Query queryAcn2 = sess.createQuery("from Acn2 a where a.aac001=:aac001");
/*  84 */       queryAcn2.setLong("aac001", dto.getAac001().longValue());
/*  85 */       List<Acn2> acn2List = queryAcn2.list();
/*  86 */       if (acn2List.size() > 0) {
/*  87 */         Acn3 acn3 = new Acn3();
/*  88 */         CopyIgnoreProperty.copy(acn2List.get(0), acn3);
/*  89 */         acn3.setAaz308(aaz308);
/*  90 */         sess.save(acn3);
/*     */         
/*  92 */         if (dto.getEac130() != null && !"".equals(dto.getEac130())) {
/*  93 */           ((Acn2)acn2List.get(0)).setEac130(dto.getEac130());
/*     */         }
/*  95 */         if (dto.getEac131() != null && !"".equals(dto.getEac131())) {
/*  96 */           ((Acn2)acn2List.get(0)).setEac131(dto.getEac131());
/*     */         }
/*  98 */         if (dto.getEaz088() != null && !"".equals(dto.getEaz088())) {
/*  99 */           ((Acn2)acn2List.get(0)).setEaz088(dto.getEaz088());
/*     */         }
/* 101 */         if (dto.getEac138() != null && !"".equals(dto.getEac138())) {
/* 102 */           ((Acn2)acn2List.get(0)).setEac138(dto.getEac138());
/*     */         }
/* 104 */         if (dto.getEac137() != null && !"".equals(dto.getEac137())) {
/* 105 */           ((Acn2)acn2List.get(0)).setEac137(dto.getEac137());
/*     */         }
/* 107 */         if (dto.getAaa156() != null && !"".equals(dto.getAaa156())) {
/* 108 */           ((Acn2)acn2List.get(0)).setAaa156(dto.getAaa156());
/*     */         }
/* 110 */         if (dto.getEac132() != null && !"".equals(dto.getEac132())) {
/* 111 */           ((Acn2)acn2List.get(0)).setEac132(dto.getEac132());
/*     */         }
/* 113 */         if (dto.getEaz079() != null && !"".equals(dto.getEaz079())) {
/* 114 */           ((Acn2)acn2List.get(0)).setEaz079(dto.getEaz079());
/*     */         }
/* 116 */         if (dto.getAae005() != null && !"".equals(dto.getAae005())) {
/* 117 */           ((Acn2)acn2List.get(0)).setAae005(dto.getAae005());
/*     */         }
/* 119 */         if (dto.getAae006() != null && !"".equals(dto.getAae006())) {
/* 120 */           ((Acn2)acn2List.get(0)).setAae006(dto.getAae006());
/*     */         }
/* 122 */         if (dto.getAae013() != null && !"".equals(dto.getAae013())) {
/* 123 */           ((Acn2)acn2List.get(0)).setAae013(dto.getAae013());
/*     */         }
/*     */         
/* 126 */         sess.update(acn2List.get(0));
/*     */       } else {
/*     */         
/* 129 */         throw new AppException("鏃犳硶鑾峰彇璇ヤ汉鍛樼殑鍚堜綔鍖荤枟淇℃伅");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 136 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 138 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 139 */     query.setLong("aaz002", aaz002.longValue());
/* 140 */     List<Aa50> listAa50 = query.list();
/*     */     
/* 142 */     if (listAa50.size() <= 0) {
/* 143 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/*     */     
/* 146 */     for (int i = 0; i < listAa50.size(); i++) {
/* 147 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 149 */       if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 150 */         Query queryAc22 = session.createQuery("from Ac22 a where a.aaz308=:aaz308 and a.aae140='25'");
/* 151 */         queryAc22.setLong("aaz308", aa50.getAaz308().longValue());
/* 152 */         List<Ac22> ac22List = queryAc22.list();
/* 153 */         if (ac22List.size() > 0) {
/* 154 */           Ac20 ac20 = new Ac20();
/* 155 */           CopyIgnoreProperty.copy(ac22List.get(0), ac20);
/* 156 */           ac20.setAac031("1");
/* 157 */           session.save(ac20);
/*     */         } else {
/*     */           
/* 160 */           throw new AppException("鏃犳硶鑾峰彇璇ヤ汉鍛樼殑鍙備繚浜嬩欢淇℃伅");
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\RenewalOfInsuranceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
